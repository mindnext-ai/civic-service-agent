package com.zzys.config;

import com.zzys.utils.JwtUtils;
import com.zzys.repository.UserMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * JWT认证过滤器
 */
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;
    private final UserMapper userMapper;

    public JwtAuthenticationFilter( JwtUtils jwtUtils, UserMapper userMapper) {
        this.jwtUtils = jwtUtils;
        this.userMapper = userMapper;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        try {
            String authHeader = request.getHeader("Authorization");
            
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7);
                
                if (jwtUtils.validateTokenFormat(token)) {
                    String username = jwtUtils.getUsernameFromToken(token);
                    
                    if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                        // 从数据库获取用户信息
                        com.zzys.entity.User user = userMapper.selectByUsername(username);
                        
                        if (user != null && jwtUtils.validateToken(token, username)) {
                            // 获取用户角色并转换为Spring Security的权限
                            List<SimpleGrantedAuthority> authorities = new ArrayList<>();
                            if (user.getRole() != null) {
                                // Spring Security的hasAnyRole会自动添加ROLE_前缀
                                // 所以我们需要添加ROLE_前缀
                                String roleName = "ROLE_" + user.getRole().name();
                                authorities.add(new SimpleGrantedAuthority(roleName));
                            }
                            
                            // 创建认证对象
                            UsernamePasswordAuthenticationToken authentication = 
                                new UsernamePasswordAuthenticationToken(
                                    user, 
                                    null, 
                                    authorities
                                );
                            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                            
                            // 设置到安全上下文
                            SecurityContextHolder.getContext().setAuthentication(authentication);
                        }
                    }
                }
            }
        } catch (Exception e) {
            logger.error("JWT认证过滤器处理异常: " + e.getMessage(), e);
            // 继续执行过滤器链，不中断请求
        }
        
        filterChain.doFilter(request, response);
    }
}