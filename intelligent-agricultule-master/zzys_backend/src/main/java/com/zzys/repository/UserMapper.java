package com.zzys.repository;

import com.zzys.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Optional;

/**
 * 用户数据访问层（MyBatis）
 */
@Mapper
public interface UserMapper {
    
    /**
     * 根据ID查询用户
     */
    @Select("SELECT * FROM sys_users WHERE id = #{id} AND is_deleted = 0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "username", column = "username"),
        @Result(property = "password", column = "password"),
        @Result(property = "email", column = "email"),
        @Result(property = "realName", column = "real_name"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "role", column = "role"),
        @Result(property = "departmentId", column = "department_id"),
        @Result(property = "villageId", column = "village_id"),
        @Result(property = "status", column = "status"),
        @Result(property = "authoritys", column = "authoritys"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time")
    })
    Optional<User> findById(@Param("id") Long id);
    
    /**
     * 根据用户名查询用户
     */
    @Select("SELECT * FROM sys_users WHERE username = #{username} AND is_deleted = 0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "username", column = "username"),
        @Result(property = "password", column = "password"),
        @Result(property = "email", column = "email"),
        @Result(property = "realName", column = "real_name"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "role", column = "role"),
        @Result(property = "departmentId", column = "department_id"),
        @Result(property = "villageId", column = "village_id"),
        @Result(property = "status", column = "status"),
        @Result(property = "authoritys", column = "authoritys"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time")
    })
    Optional<User> findByUsername(@Param("username") String username);
    
    /**
     * 根据邮箱查询用户
     */
    @Select("SELECT * FROM sys_users WHERE email = #{email} AND is_deleted = 0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "username", column = "username"),
        @Result(property = "password", column = "password"),
        @Result(property = "email", column = "email"),
        @Result(property = "realName", column = "real_name"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "role", column = "role"),
        @Result(property = "departmentId", column = "department_id"),
        @Result(property = "villageId", column = "village_id"),
        @Result(property = "status", column = "status"),
        @Result(property = "authoritys", column = "authoritys"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time")
    })
    Optional<User> findByEmail(@Param("email") String email);
    
    /**
     * 插入用户
     */
    @Insert("INSERT INTO sys_users (username, password, email, real_name, phone, role, department_id, village_id, status, created_time, updated_time) " +
            "VALUES (#{username}, #{password}, #{email}, #{realName}, #{phone}, #{role}, #{departmentId}, #{villageId}, #{status}, #{createdTime}, #{updatedTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);
    
    /**
     * 更新用户
     */
    @Update("UPDATE sys_users SET username = #{username}, email = #{email}, real_name = #{realName}, " +
            "phone = #{phone}, role = #{role}, department_id = #{departmentId}, village_id = #{villageId}, " +
            "status = #{status}, updated_time = #{updatedTime} WHERE id = #{id}")
    int update(User user);
    
    /**
     * 更新密码
     */
    @Update("UPDATE sys_users SET password = #{password}, updated_time = #{updatedTime} WHERE id = #{id}")
    int updatePassword(@Param("id") Long id, @Param("password") String password, @Param("updateTime") java.time.LocalDateTime updateTime);
    
    /**
     * 删除用户（逻辑删除）
     */
    @Update("UPDATE sys_users SET is_deleted = 1, updated_time = #{updatedTime} WHERE id = #{id}")
    int deleteById(@Param("id") Long id, @Param("updateTime") java.time.LocalDateTime updateTime);
    
    /**
     * 查询所有用户
     */
    @Select("SELECT * FROM sys_users WHERE is_deleted = 0 ORDER BY create_time DESC")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "username", column = "username"),
        @Result(property = "password", column = "password"),
        @Result(property = "email", column = "email"),
        @Result(property = "realName", column = "real_name"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "role", column = "role"),
        @Result(property = "departmentId", column = "department_id"),
        @Result(property = "villageId", column = "village_id"),
        @Result(property = "status", column = "status"),
        @Result(property = "authoritys", column = "authoritys"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time")
    })
    List<User> findAll();
    
    /**
     * 根据部门ID查询用户
     */
    @Select("SELECT * FROM sys_users WHERE department_id = #{departmentId} AND is_deleted = 0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "username", column = "username"),
        @Result(property = "password", column = "password"),
        @Result(property = "email", column = "email"),
        @Result(property = "realName", column = "real_name"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "role", column = "role"),
        @Result(property = "departmentId", column = "department_id"),
        @Result(property = "villageId", column = "village_id"),
        @Result(property = "status", column = "status"),
        @Result(property = "authoritys", column = "authoritys"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time")
    })
    List<User> findByDepartmentId(@Param("departmentId") Long departmentId);
    
    /**
     * 根据村庄ID查询用户
     */
    @Select("SELECT * FROM sys_users WHERE village_id = #{villageId} AND is_deleted = 0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "username", column = "username"),
        @Result(property = "password", column = "password"),
        @Result(property = "email", column = "email"),
        @Result(property = "realName", column = "real_name"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "role", column = "role"),
        @Result(property = "departmentId", column = "department_id"),
        @Result(property = "villageId", column = "village_id"),
        @Result(property = "status", column = "status"),
        @Result(property = "authoritys", column = "authoritys"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time")
    })
    List<User> findByVillageId(@Param("villageId") Long villageId);
    
    /**
     * 统计用户总数
     */
    @Select("SELECT COUNT(*) FROM sys_users WHERE is_deleted = 0")
    long count();
    
    /**
     * 根据角色统计用户数量
     */
    @Select("SELECT COUNT(*) FROM sys_users WHERE role = #{role} AND is_deleted = 0")
    long countByRole(@Param("role") String role);
    
    /**
     * 根据用户名查询用户（MyBatis方法）
     */
    @Select("SELECT * FROM sys_users WHERE username = #{username} AND is_deleted = 0")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "username", column = "username"),
        @Result(property = "password", column = "password"),
        @Result(property = "email", column = "email"),
        @Result(property = "realName", column = "real_name"),
        @Result(property = "phone", column = "phone"),
        @Result(property = "role", column = "role"),
        @Result(property = "departmentId", column = "department_id"),
        @Result(property = "villageId", column = "village_id"),
        @Result(property = "status", column = "status"),
        @Result(property = "authoritys", column = "authoritys"),
        @Result(property = "createdTime", column = "created_time"),
        @Result(property = "updatedTime", column = "updated_time")
    })
    User selectByUsername(@Param("username") String username);
    
    /**
     * 根据ID更新用户
     */
    @Update("UPDATE sys_users SET username = #{username}, email = #{email}, real_name = #{realName}, " +
            "phone = #{phone}, role = #{role}, department_id = #{departmentId}, village_id = #{villageId}, " +
            "status = #{status}, authoritys = #{authoritys}, updated_time = #{updatedTime} WHERE id = #{id}")
    int updateById(User user);
}