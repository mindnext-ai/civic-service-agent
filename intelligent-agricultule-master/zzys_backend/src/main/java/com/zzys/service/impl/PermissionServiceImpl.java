package com.zzys.service.impl;

import com.zzys.dto.PermissionRequest;
import com.zzys.dto.PermissionResponse;
import com.zzys.entity.SysDepartment;
import com.zzys.entity.SysUserPermission;
import com.zzys.entity.User;
import com.zzys.entity.VillageInfo;
import com.zzys.repository.SysDepartmentRepository;
import com.zzys.repository.SysUserPermissionRepository;
import com.zzys.repository.SysUserRepository;
import com.zzys.repository.VillageInfoRepository;
import com.zzys.service.PermissionService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 权限服务实现类
 */
@Service
@Transactional
public class PermissionServiceImpl implements PermissionService {

    @Autowired
    private SysUserPermissionRepository permissionRepository;

    @Autowired
    private SysUserRepository userRepository;

    @Autowired
    private SysDepartmentRepository departmentRepository;

    @Autowired
    private VillageInfoRepository villageRepository;

    @Override
    public PermissionResponse grantPermission(PermissionRequest request) {
        // 验证用户存在
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        // 创建权限对象
        SysUserPermission permission = new SysUserPermission();
        permission.setUserId(request.getUserId());
        permission.setPermissionType(request.getPermissionType());
        permission.setDepartmentId(request.getDepartmentId());
        permission.setVillageId(request.getVillageId());
        permission.setPermissionStatus(SysUserPermission.PermissionStatus.ACTIVE);
        permission.setGrantedBy("admin"); // 简化处理
        permission.setGrantedTime(LocalDateTime.now());
        permission.setExpireTime(request.getExpireTime());
        permission.setRemark(request.getRemark());

        SysUserPermission savedPermission = permissionRepository.save(permission);
        return convertToResponse(savedPermission);
    }

    @Override
    public void revokePermission(Long permissionId) {
        SysUserPermission permission = permissionRepository.findById(permissionId)
                .orElseThrow(() -> new RuntimeException("权限不存在"));
        permission.setIsDeleted(true);
        permission.setUpdatedTime(LocalDateTime.now());
        permissionRepository.save(permission);
    }

    @Override
    public PermissionResponse updatePermissionStatus(Long permissionId, SysUserPermission.PermissionStatus status) {
        SysUserPermission permission = permissionRepository.findById(permissionId)
                .orElseThrow(() -> new RuntimeException("权限不存在"));
        permission.setPermissionStatus(status);
        permission.setUpdatedTime(LocalDateTime.now());
        SysUserPermission updatedPermission = permissionRepository.save(permission);
        return convertToResponse(updatedPermission);
    }

    @Override
    @Transactional(readOnly = true)
    public PermissionResponse getPermissionById(Long id) {
        SysUserPermission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("权限不存在"));
        return convertToResponse(permission);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PermissionResponse> getUserPermissions(Long userId) {
        List<SysUserPermission> permissions = permissionRepository.findByUserIdAndIsDeletedFalse(userId);
        return permissions.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PermissionResponse> getPermissions(Pageable pageable) {
        Page<SysUserPermission> permissions = permissionRepository.findAll(pageable);
        return permissions.map(this::convertToResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean hasDepartmentPermission(Long userId, Long departmentId) {
        return permissionRepository.hasDepartmentPermission(userId, departmentId, LocalDateTime.now());
    }

    @Override
    @Transactional(readOnly = true)
    public boolean hasVillagePermission(Long userId, Long villageId) {
        return permissionRepository.hasVillagePermission(userId, villageId, LocalDateTime.now());
    }

    @Override
    @Transactional(readOnly = true)
    public boolean hasFileViewPermission(Long userId) {
        return permissionRepository.hasPermissionType(userId, SysUserPermission.PermissionType.FILE_VIEW, LocalDateTime.now());
    }

    @Override
    @Transactional(readOnly = true)
    public boolean hasUserEditPermission(Long userId) {
        return permissionRepository.hasPermissionType(userId, SysUserPermission.PermissionType.USER_EDIT, LocalDateTime.now());
    }

    private PermissionResponse convertToResponse(SysUserPermission permission) {
        PermissionResponse response = new PermissionResponse();
        BeanUtils.copyProperties(permission, response);

        // 填充用户信息
        Optional<User> userOpt = userRepository.findById(permission.getUserId());
        if (userOpt.isPresent()) {
            response.setUsername(userOpt.get().getUsername());
        }

        // 填充部门信息
        if (permission.getDepartmentId() != null) {
            Optional<SysDepartment> deptOpt = departmentRepository.findById(permission.getDepartmentId());
            if (deptOpt.isPresent()) {
                response.setDepartmentName(deptOpt.get().getDepartmentName());
            }
        }

        // 填充村庄信息
        if (permission.getVillageId() != null) {
            Optional<VillageInfo> villageOpt = villageRepository.findById(permission.getVillageId());
            if (villageOpt.isPresent()) {
                response.setVillageName(villageOpt.get().getVillageName());
            }
        }

        return response;
    }
}
