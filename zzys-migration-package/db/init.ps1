# ---------------------------------------------------------------------------
# ZZYS openGauss one-shot initializer (Windows / PowerShell)
# Creates role + PG-compat database, imports schema/data/seed/view, grants
# privileges, then prints key row counts.
#
# Prerequisite on the openGauss server: password_encryption_type=0 and a
# md5 rule in pg_hba.conf (so psycopg2 can connect).
#
# Usage A (recommended, via docker exec; no local gsql needed):
#   .\db\init.ps1 -AppPassword 'StrongPassw0rd' -Container zzys-opengauss
#
# Usage B (local gsql client):
#   .\db\init.ps1 -AppPassword 'StrongPassw0rd' -Local -AdminUser gaussdb -AdminPassword 'AdminPwd'
# ---------------------------------------------------------------------------
[CmdletBinding()]
param(
  [string]$DbName = 'zzys_db',
  [string]$AppUser = 'zzys_app',
  [Parameter(Mandatory = $true)][string]$AppPassword,
  [string]$AdminUser = 'gaussdb',
  [string]$AdminPassword = '',
  [string]$HostName = '127.0.0.1',
  [int]$Port = 5432,
  [string]$Container = 'zzys-opengauss',
  [string]$GsqlBin = 'gsql',
  [switch]$Local
)
$ErrorActionPreference = 'Stop'
$Here = Split-Path -Parent $MyInvocation.MyCommand.Path

function Write-Log([string]$m) { Write-Host "`n[init] $m" }

function Run-Native([string]$exe, [object[]]$rest) { & $exe @rest }

function Get-AdminArgs {
  $a = @()
  if ($AdminPassword) { $a += @('-W', $AdminPassword) }
  return $a
}

function Invoke-Sql([string]$Db, [string]$Sql) {
  if ($Local) {
    $a = @($GsqlBin, '-h', $HostName, '-p', "$Port", '-U', $AdminUser) + (Get-AdminArgs) + @('-d', $Db, '-v', 'ON_ERROR_STOP=1', '-c', $Sql)
    Run-Native $a[0] $a[1..($a.Count - 1)]
  } else {
    $a = @('exec', '-i', '-e', 'GAUSSHOME=/usr/local/opengauss', '-e', 'LD_LIBRARY_PATH=/usr/local/opengauss/lib', '-e', 'PATH=/usr/local/opengauss/bin:/usr/bin:/bin', $Container, $GsqlBin, '-U', $AdminUser, '-p', "$Port") + (Get-AdminArgs) + @('-d', $Db, '-v', 'ON_ERROR_STOP=1', '-c', $Sql)
    Run-Native 'docker' $a
  }
}

function Invoke-Query([string]$Db, [string]$Sql) {
  if ($Local) {
    $a = @($GsqlBin, '-h', $HostName, '-p', "$Port", '-U', $AdminUser) + (Get-AdminArgs) + @('-d', $Db, '-t', '-A', '-v', 'ON_ERROR_STOP=1', '-c', $Sql)
    return ((Run-Native $a[0] $a[1..($a.Count - 1)]) -join '').Trim()
  } else {
    $a = @('exec', '-i', '-e', 'GAUSSHOME=/usr/local/opengauss', '-e', 'LD_LIBRARY_PATH=/usr/local/opengauss/lib', '-e', 'PATH=/usr/local/opengauss/bin:/usr/bin:/bin', $Container, $GsqlBin, '-U', $AdminUser, '-p', "$Port") + (Get-AdminArgs) + @('-d', $Db, '-t', '-A', '-v', 'ON_ERROR_STOP=1', '-c', $Sql)
    return ((Run-Native 'docker' $a) -join '').Trim()
  }
}

function Invoke-SqlFile([string]$Db, [string]$File) {
  if ($Local) {
    $a = @($GsqlBin, '-h', $HostName, '-p', "$Port", '-U', $AdminUser) + (Get-AdminArgs) + @('-d', $Db, '-v', 'ON_ERROR_STOP=1', '-f', $File)
    Run-Native $a[0] $a[1..($a.Count - 1)]
  } else {
    $a = @('exec', '-i', '-e', 'GAUSSHOME=/usr/local/opengauss', '-e', 'LD_LIBRARY_PATH=/usr/local/opengauss/lib', '-e', 'PATH=/usr/local/opengauss/bin:/usr/bin:/bin', $Container, $GsqlBin, '-U', $AdminUser, '-p', "$Port") + (Get-AdminArgs) + @('-d', $Db, '-v', 'ON_ERROR_STOP=1')
    Get-Content -Raw -LiteralPath $File | & docker @a
  }
}

Write-Log 'waiting for openGauss ...'
$ready = $false
for ($i = 0; $i -lt 60; $i++) {
  try { Invoke-Query 'postgres' 'SELECT 1' | Out-Null; $ready = $true; break } catch { Start-Sleep -Seconds 2 }
}
if (-not $ready) { throw 'openGauss not ready (60x2s timeout)' }

Write-Log "ensure app role $AppUser"
$role = Invoke-Query 'postgres' "SELECT 1 FROM pg_roles WHERE rolname='$AppUser'"
if ($role -ne '1') {
  Invoke-Sql 'postgres' "CREATE ROLE $AppUser LOGIN PASSWORD '$AppPassword';"
} else {
  Invoke-Sql 'postgres' "ALTER ROLE $AppUser WITH PASSWORD '$AppPassword';"
}

Write-Log "ensure database $DbName (DBCOMPATIBILITY 'PG', owner=$AppUser)"
$db = Invoke-Query 'postgres' "SELECT 1 FROM pg_database WHERE datname='$DbName'"
if ($db -ne '1') {
  Invoke-Sql 'postgres' "CREATE DATABASE $DbName WITH DBCOMPATIBILITY 'PG' OWNER $AppUser;"
}

$schema = Join-Path $Here 'gauss-schema.sql'
$dataFixed = Join-Path $Here 'gauss-data.fixed.sql'
$dataRaw = Join-Path $Here 'gauss-data.sql'
$seed = Join-Path $Here 'seed-minimal.sql'
$view = Join-Path $Here 'gauss-view.sql'
$fk = Join-Path $Here 'gauss-fk.sql'

$needFix = $false
$reinit = ($env:REINIT -eq '1')
$exists = Invoke-Query $DbName "SELECT count(*) FROM information_schema.tables WHERE table_schema='public' AND table_name='sys_users'"
if ((-not $reinit) -and ($exists -eq '1')) {
  Write-Log 'already initialized (sys_users exists), skip import; set REINIT=1 to force'
} else {
  Write-Log 'import schema gauss-schema.sql'
  Invoke-SqlFile $DbName $schema

  Write-Log 'drop FKs for load'
  Invoke-Sql $DbName "ALTER TABLE heating_fee_bill DROP CONSTRAINT IF EXISTS heating_fee_bill_ibfk_1; ALTER TABLE job_application DROP CONSTRAINT IF EXISTS fk_application_job_post; ALTER TABLE land_contract_fee_bill DROP CONSTRAINT IF EXISTS land_contract_fee_bill_ibfk_1; ALTER TABLE land_irrigation_fee_bill DROP CONSTRAINT IF EXISTS land_irrigation_fee_bill_ibfk_1; ALTER TABLE medical_fee_bill DROP CONSTRAINT IF EXISTS medical_fee_bill_ibfk_1; ALTER TABLE party_activity_attendance DROP CONSTRAINT IF EXISTS party_activity_attendance_ibfk_1; ALTER TABLE party_dues_payment DROP CONSTRAINT IF EXISTS party_dues_payment_ibfk_1; ALTER TABLE sanitary_fee_bill DROP CONSTRAINT IF EXISTS sanitary_fee_bill_ibfk_1; ALTER TABLE water_fee_bill DROP CONSTRAINT IF EXISTS water_fee_bill_ibfk_1;"

  if (Test-Path -LiteralPath $dataFixed) {
    Write-Log 'import seed data gauss-data.fixed.sql (UTF-8 fixed)'
    Invoke-SqlFile $DbName $dataFixed
  } else {
    Write-Log 'WARN: gauss-data.fixed.sql missing, fallback to gauss-data.sql (mojibake)'
    Invoke-SqlFile $DbName $dataRaw
    $needFix = $true
  }

  Write-Log 'import minimal master data seed-minimal.sql'
  Invoke-SqlFile $DbName $seed

  Write-Log 'create view gauss-view.sql'
  Invoke-SqlFile $DbName $view

  if (Test-Path -LiteralPath $fk) {
    Write-Log 're-add FKs gauss-fk.sql'
    Invoke-SqlFile $DbName $fk
  }
}

Write-Log "grant privileges to $AppUser"
Invoke-Sql $DbName "GRANT ALL ON SCHEMA public TO $AppUser;"
Invoke-Sql $DbName "GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO $AppUser;"
Invoke-Sql $DbName "GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO $AppUser;"
Invoke-Sql $DbName "ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON TABLES TO $AppUser;"
Invoke-Sql $DbName "ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON SEQUENCES TO $AppUser;"

Write-Log 'verify row counts'
Invoke-Sql $DbName "SELECT 'sys_users' AS t, count(*) AS c FROM sys_users UNION ALL SELECT 'village_info', count(*) FROM village_info UNION ALL SELECT 'sys_departments', count(*) FROM sys_departments UNION ALL SELECT 'household_registration', count(*) FROM household_registration UNION ALL SELECT 'family', count(*) FROM family UNION ALL SELECT 'farmer', count(*) FROM farmer UNION ALL SELECT 'field', count(*) FROM field UNION ALL SELECT 'disabled_person', count(*) FROM disabled_person UNION ALL SELECT 'party_member', count(*) FROM party_member UNION ALL SELECT 'veteran', count(*) FROM veteran;"
Invoke-Sql $DbName 'SELECT count(*) AS v_person_search_rows FROM v_person_search;'

if ($needFix) { Write-Log 'NOTE: raw data used; run tools/fix_encoding.py to repair Chinese' }
Write-Log "done. db=$DbName app_user=$AppUser"
Write-Log 'default admin: admin / <ADMIN_PASSWORD> (admin2 password unknown; reset via GET /api/auth/hash?password=... + UPDATE sys_users if needed)'
