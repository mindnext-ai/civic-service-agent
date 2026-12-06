package com.zzys.controller;

import com.zzys.common.dto.ApiResponse;
import com.zzys.dto.request.LoginRequest;
import com.zzys.dto.request.UserCreateRequest;
import com.zzys.dto.response.LoginResponse;
import com.zzys.entity.User;
import com.zzys.service.SysUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import com.zzys.utils.JwtUtils;
import com.zzys.repository.UserMapper;

import static com.zzys.entity.User.UserRole.DEPARTMENT_MEMBER;

/**
 * 认证控制器
 */
@RestController
@RequestMapping("/auth")
@Tag(name = "认证管理", description = "用户认证相关接口")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final SysUserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final UserMapper userMapper;

    public AuthController(SysUserService userService, PasswordEncoder passwordEncoder, JwtUtils jwtUtils, UserMapper userMapper) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
        this.userMapper = userMapper;
    }

    /**
     * 用户登录
     */
    @PostMapping("/login")
    @Operation(summary = "用户登录", description = "用户登录接口")
    public ApiResponse<LoginResponse> login(@Validated @RequestBody LoginRequest request, HttpServletRequest httpRequest) {
        try {
            log.info("用户登录请求: {}", request.getUsername());
            
            // 获取客户端信息
            String ipAddress = getClientIpAddress(httpRequest);
            String userAgent = httpRequest.getHeader("User-Agent");
            
            LoginResponse response = userService.login(request, ipAddress, userAgent);
            
            log.info("用户登录成功: {}", request.getUsername());
            return ApiResponse.success(response, "登录成功");
        } catch (Exception e) {
            log.error("用户登录失败: {}", e.getMessage(), e);
            return ApiResponse.error("登录失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取客户端IP地址
     */
    private String getClientIpAddress(HttpServletRequest request) {
        try {
            String xForwardedFor = request.getHeader("X-Forwarded-For");
            if (xForwardedFor != null && !xForwardedFor.isEmpty() && !"unknown".equalsIgnoreCase(xForwardedFor)) {
                return xForwardedFor.split(",")[0].trim();
            }
            String xRealIp = request.getHeader("X-Real-IP");
            if (xRealIp != null && !xRealIp.isEmpty() && !"unknown".equalsIgnoreCase(xRealIp)) {
                return xRealIp;
            }
            return request.getRemoteAddr();
        } catch (Exception e) {
            log.error("获取客户端IP地址失败: {}", e.getMessage());
            return "unknown";
        }
    }

    /**
     * 用户注册
     */
    @PostMapping("/register")
    @Operation(summary = "用户注册", description = "创建新用户账号")
    public ApiResponse<User> register(@Validated @RequestBody UserCreateRequest request) {
        try {
            log.info("用户注册请求: {}", request.getUsername());

            // 将UserCreateRequest转换为User对象
            User user = new User();
            user.setUsername(request.getUsername());
            user.setPassword(request.getPassword());
            user.setRealName(request.getRealName());
            user.setEmail(request.getEmail());
            user.setPhone(request.getPhone());
            user.setRole(DEPARTMENT_MEMBER);
            user.setDepartmentId(request.getDepartmentId());
            user.setVillageId(request.getVillageId());
            
            User createdUser = userService.createUser(user);

            log.info("用户注册成功: {}", user.getUsername());
            return ApiResponse.success(user, "注册成功");
        } catch (Exception e) {
            log.error("用户注册失败: {}", e.getMessage(), e);
            return ApiResponse.error("注册失败: " + e.getMessage());
        }
    }

    /**
     * 生成BCrypt哈希（开发辅助）
     */
    @GetMapping("/hash")
    @Operation(summary = "生成BCrypt哈希(开发辅助)", description = "传入明文密码，返回BCrypt哈希。仅用于开发环境。")
    public ApiResponse<String> hash(@RequestParam("password") String password) {
        try {
            String hashed = passwordEncoder.encode(password);
            return ApiResponse.<String>success(hashed, "生成成功");
        } catch (Exception e) {
            log.error("生成BCrypt哈希失败: {}", e.getMessage(), e);
            return ApiResponse.error("生成失败: " + e.getMessage());
        }
    }

    /**
     * 用户登出
     */
    @PostMapping("/logout")
    @Operation(summary = "用户登出", description = "用户登出接口")
    public ApiResponse<Void> logout(HttpServletRequest request) {
        try {
            // 这里可以添加登出逻辑，比如清除token等
            log.info("用户登出请求");
            return ApiResponse.<Void>success(null, "登出成功");
        } catch (Exception e) {
            log.error("用户登出失败: {}", e.getMessage(), e);
            return ApiResponse.error("登出失败: " + e.getMessage());
        }
    }

    /**
     * 获取当前用户信息
     */
    @GetMapping("/user")
    @Operation(summary = "获取当前用户信息", description = "获取当前登录用户信息")
    public ApiResponse<Object> getCurrentUser(HttpServletRequest request) {
        try {
            String auth = request.getHeader("Authorization");
            if (auth == null || !auth.startsWith("Bearer ")) {
                return ApiResponse.error("未提供有效的授权信息");
            }
            String token = auth.substring(7);
            String username = jwtUtils.getUsernameFromToken(token);
            com.zzys.entity.User user = userMapper.selectByUsername(username);
            if (user == null) {
                return ApiResponse.error("用户不存在");
            }
            java.util.Map<String, Object> data = new java.util.HashMap<>();
            data.put("id", user.getId());
            data.put("username", user.getUsername());
            data.put("realName", user.getRealName());
            data.put("role", user.getRole() != null ? user.getRole().name() : null);
            data.put("departmentId", user.getDepartmentId());
            data.put("villageId", user.getVillageId());
            data.put("authoritys", user.getAuthoritys()); // 添加文件权限信息
            return ApiResponse.success(data, "获取用户信息成功");
        } catch (Exception e) {
            log.error("获取当前用户信息失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取用户信息失败: " + e.getMessage());
        }
    }
}