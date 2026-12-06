package com.zzys.config;

import com.zzys.entity.User;
import com.zzys.repository.SysUserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.regex.Pattern;

@Component
public class DataInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final SysUserRepository sysUserRepository;
    private final PasswordEncoder passwordEncoder;

    // A strict BCrypt 60-char regex: $2a$,$2b$ or $2y$, cost 04-31, 53 body chars
    private static final Pattern BCRYPT_REGEX = Pattern.compile("^\\$2[aby]\\$\\d{2}\\$[./A-Za-z0-9]{53}$");

    public DataInitializer(SysUserRepository sysUserRepository, PasswordEncoder passwordEncoder) {
        this.sysUserRepository = sysUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        try {
            // Ensure an initial super admin can log in
            User admin = sysUserRepository.findByUsernameAndIsDeletedFalse("admin").orElse(null);
            if (admin == null) {
                // Create a bootstrap admin if not exists
                admin = new User();
                admin.setUsername("admin");
                admin.setRealName("系统管理员");
                admin.setEmail("admin@example.com");
                admin.setStatus(User.UserStatus.ACTIVE);
                admin.setRole(User.UserRole.SUPER_ADMIN);
                admin.setDepartmentId(1L);
                admin.setVillageId(1L);
                admin.setAuthoritys("");
                admin.setIsDeleted(false);
                admin.setLoginCount(0);
                admin.setCreatedTime(LocalDateTime.now());
                admin.setUpdatedTime(LocalDateTime.now());
                admin.setPassword(passwordEncoder.encode("Admin@123"));
                sysUserRepository.save(admin);
                log.warn("Initialized default admin account. username=admin, password=Admin@123. Please change immediately.");
                // continue to ensure secondary admin as well
            }

            // If password is malformed (like `$2a$2a$...`) or empty, reset to a safe default
            String stored = admin.getPassword();
            boolean malformed = stored == null || stored.isBlank() || !BCRYPT_REGEX.matcher(stored).matches();
            boolean firstLogin = admin.getLoginCount() == null || admin.getLoginCount() == 0;
            if (malformed || firstLogin) {
                admin.setPassword(passwordEncoder.encode("Admin@123"));
                admin.setUpdatedTime(LocalDateTime.now());
                sysUserRepository.save(admin);
                if (malformed) {
                    log.warn("Admin password hash malformed or empty. Reset to default. username=admin, password=Admin@123");
                } else {
                    log.info("Admin first-login bootstrap. Temporary password set. username=admin, password=Admin@123");
                }
            }

            // Ensure a secondary admin exists
            User admin2 = sysUserRepository.findByUsernameAndIsDeletedFalse("admin2").orElse(null);
            if (admin2 == null) {
                admin2 = new User();
                admin2.setUsername("admin2");
                admin2.setRealName("次级管理员");
                admin2.setEmail("admin2@example.com");
                admin2.setStatus(User.UserStatus.ACTIVE);
                admin2.setRole(User.UserRole.ADMIN);
                admin2.setDepartmentId(1L);
                admin2.setVillageId(1L);
                admin2.setAuthoritys("");
                admin2.setIsDeleted(false);
                admin2.setLoginCount(0);
                admin2.setCreatedTime(LocalDateTime.now());
                admin2.setUpdatedTime(LocalDateTime.now());
                admin2.setPassword(passwordEncoder.encode("Admin2@123"));
                sysUserRepository.save(admin2);
                log.warn("Initialized secondary admin account. username=admin2, password=Admin2@123. Please change immediately.");
            }

            // 提示：如果数据库中有旧的USER角色用户，需要执行SQL迁移脚本
            // 脚本位置：src/main/resources/sql/migrate_user_role.sql
            // 该脚本会将所有USER角色的用户更新为DEPARTMENT_MEMBER角色
            log.info("Note: If you have users with old USER role in database, please run the migration script: migrate_user_role.sql");
        } catch (Exception e) {
            log.error("DataInitializer error while ensuring admin account", e);
        }
    }
}


