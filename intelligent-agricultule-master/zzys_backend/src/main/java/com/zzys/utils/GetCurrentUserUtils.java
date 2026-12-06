package com.zzys.utils;

import com.zzys.entity.User;
import com.zzys.repository.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class GetCurrentUserUtils {
    @Autowired
    private UserMapper userMapper;
    /**
     * 快捷获取当前登录用户
     *
     * @return 当前登录用户对象
     */
    public User getCurrentUser() {
        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        // 使用正则表达式提取 username 字段
        Pattern pattern = Pattern.compile("username='([^']+)'");
        Matcher matcher = pattern.matcher(username);

        if (matcher.find()) {
            username = matcher.group(1);
        }

        return userMapper.selectByUsername(username);
    }

    /**
     * 获取当前登录用户ID
     */
    public Long getCurrentUserId() {
        User user = getCurrentUser();
        return user != null ? user.getId() : null;
    }

    /**
     * 获取当前登录用户名
     */
    public String getCurrentUsername() {
        User user = getCurrentUser();
        return user != null ? user.getUsername() : null;
    }
}
