package com.zzys.service.impl;

import com.zzys.entity.ResidentInfo;
import com.zzys.repository.ResidentInfoRepository;
import com.zzys.service.ResidentInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 居民信息服务实现类
 */
@Service
@Transactional
public class ResidentInfoServiceImpl implements ResidentInfoService {
    
    @Autowired
    private ResidentInfoRepository residentInfoRepository;
    
    @Override
    public ResidentInfo createResident(ResidentInfo residentInfo) {
        return residentInfoRepository.save(residentInfo);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<ResidentInfo> getResidentById(Long id) {
        return residentInfoRepository.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ResidentInfo> getAllResidents() {
        return residentInfoRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<ResidentInfo> getResidents(Pageable pageable) {
        return residentInfoRepository.findAll(pageable);
    }
    
    @Override
    public ResidentInfo updateResident(Long id, ResidentInfo residentInfo) {
        if (!residentInfoRepository.existsById(id)) {
            throw new RuntimeException("居民信息不存在");
        }
        residentInfo.setId(id);
        return residentInfoRepository.save(residentInfo);
    }
    
    @Override
    public void deleteResident(Long id) {
        if (!residentInfoRepository.existsById(id)) {
            throw new RuntimeException("居民信息不存在");
        }
        residentInfoRepository.deleteById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ResidentInfo> searchResidentsByName(String name) {
        return residentInfoRepository.findByNameContaining(name);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<ResidentInfo> getResidentByIdCard(String idCard) {
        return residentInfoRepository.findByIdCard(idCard);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ResidentInfo> getResidentsByVillageId(Long villageId) {
        return residentInfoRepository.findByVillageId(villageId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countResidents() {
        return residentInfoRepository.count();
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countResidentsByGender(String gender) {
        return residentInfoRepository.countByGender(gender);
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countResidentsByAgeRange(int minAge, int maxAge) {
        return residentInfoRepository.countByAgeBetween(minAge, maxAge);
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countResidentsByOccupation(ResidentInfo.Occupation occupation) {
        return residentInfoRepository.countByOccupation(occupation);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Object getResidentStatisticsOverview() {
        // TODO: 实现居民统计概览功能
        return "居民统计概览功能待实现";
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ResidentInfo> getResidentsByVillage(Long villageId) {
        return getResidentsByVillageId(villageId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ResidentInfo> getResidentsByGender(ResidentInfo.Gender gender) {
        return residentInfoRepository.findByGender(gender.toString());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ResidentInfo> getResidentsByEducation(ResidentInfo.Education education) {
        return residentInfoRepository.findByEducation(education.toString());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ResidentInfo> getResidentsByMaritalStatus(ResidentInfo.MaritalStatus maritalStatus) {
        return residentInfoRepository.findByMaritalStatus(maritalStatus.toString());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ResidentInfo> getResidentsByOccupation(ResidentInfo.Occupation occupation) {
        return residentInfoRepository.findByOccupation(occupation.toString());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ResidentInfo> searchResidentsByPhone(String phone) {
        return residentInfoRepository.findByPhoneContaining(phone);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ResidentInfo> searchResidentsByAddress(String address) {
        return residentInfoRepository.findByAddressContaining(address);
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countResidentsByVillage(Long villageId) {
        return residentInfoRepository.countByVillageId(villageId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public long countResidentsByEducation(ResidentInfo.Education education) {
        return residentInfoRepository.countByEducation(education.toString());
    }
    
    @Override
    public void deleteResidents(List<Long> ids) {
        for (Long id : ids) {
            deleteResident(id);
        }
    }
}
