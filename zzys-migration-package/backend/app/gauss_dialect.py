"""openGauss dialect for SQLAlchemy, kept in its own module so the dialect
registry can import it lazily without circular-importing app.db."""
from sqlalchemy.dialects.postgresql.psycopg2 import PGDialect_psycopg2


class OpenGaussDialect(PGDialect_psycopg2):
    """openGauss reports version() as '(openGauss 5.0.0 build ...)', which
    SQLAlchemy's PG dialect cannot parse. Pin a sane server version; all
    other PG protocol behavior (psycopg2) works as-is once the server is
    in md5 password mode (password_encryption_type = 0)."""
    name = "opengauss"
    # insertmanyvalues rendering would send every column (NULLs included)
    # and defeat table DEFAULTs; use classic one-row INSERTs that omit
    # unset attributes.
    use_insertmanyvalues = False

    def _get_server_version_info(self, connection):
        return (9, 6, 24)
