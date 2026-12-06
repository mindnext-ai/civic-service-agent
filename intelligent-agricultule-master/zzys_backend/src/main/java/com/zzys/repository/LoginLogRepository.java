package com.zzys.repository;

import com.zzys.entity.LoginLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 登录日志Repository接口
 */
@Repository
public interface LoginLogRepository extends JpaRepository<LoginLog, Long> {

    /**
     * 根据用户ID查找登录日志
     */
    List<LoginLog> findByUserIdOrderByLoginTimeDesc(Long userId);

    /**
     * 根据用户名查找登录日志
     */
    List<LoginLog> findByUsernameOrderByLoginTimeDesc(String username);

    /**
     * 根据登录状态查找登录日志
     */
    List<LoginLog> findByLoginStatusOrderByLoginTimeDesc(LoginLog.LoginStatus loginStatus);

    /**
     * 根据IP地址查找登录日志
     */
    List<LoginLog> findByIpAddressOrderByLoginTimeDesc(String ipAddress);

    /**
     * 根据时间范围查找登录日志
     */
    List<LoginLog> findByLoginTimeBetweenOrderByLoginTimeDesc(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 分页查询用户登录日志
     */
    Page<LoginLog> findByUserIdOrderByLoginTimeDesc(Long userId, Pageable pageable);

    /**
     * 分页查询所有登录日志
     */
    Page<LoginLog> findAllByOrderByLoginTimeDesc(Pageable pageable);

    /**
     * 统计用户登录次数
     */
    @Query("SELECT COUNT(l) FROM LoginLog l WHERE l.userId = :userId AND l.loginStatus = 'SUCCESS'")
    long countSuccessfulLoginsByUserId(@Param("userId") Long userId);

    /**
     * 统计用户失败登录次数
     */
    @Query("SELECT COUNT(l) FROM LoginLog l WHERE l.userId = :userId AND l.loginStatus = 'FAILED'")
    long countFailedLoginsByUserId(@Param("userId") Long userId);

    /**
     * 统计指定时间范围内的登录次数
     */
    @Query("SELECT COUNT(l) FROM LoginLog l WHERE l.loginTime BETWEEN :startTime AND :endTime AND l.loginStatus = 'SUCCESS'")
    long countSuccessfulLoginsByTimeRange(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 查找用户最近一次登录记录
     */
    @Query("SELECT l FROM LoginLog l WHERE l.userId = :userId ORDER BY l.loginTime DESC")
    List<LoginLog> findLatestLoginByUserId(@Param("userId") Long userId);

    /**
     * 查找异常登录记录（同一IP短时间内多次失败）
     */
    @Query("SELECT l FROM LoginLog l WHERE l.ipAddress = :ipAddress AND l.loginStatus = 'FAILED' AND l.loginTime > :sinceTime ORDER BY l.loginTime DESC")
    List<LoginLog> findSuspiciousLogins(@Param("ipAddress") String ipAddress, @Param("sinceTime") LocalDateTime sinceTime);

    /**
     * 删除指定时间之前的日志记录
     */
    void deleteByLoginTimeBefore(LocalDateTime cutoffTime);
}
