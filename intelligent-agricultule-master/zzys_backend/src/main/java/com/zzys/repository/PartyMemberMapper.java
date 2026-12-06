package com.zzys.repository;

import com.zzys.entity.PartyMember;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface PartyMemberMapper {

    @Select("<script>" +
            "SELECT id, name, gender, birth_date, age, id_card, ethnicity, education, political_status, " +
            "join_date, party_age, formal_date, join_type, branch, position, party_group, " +
            "phone, address, registered_address, emergency_contact, emergency_phone, " +
            "work_unit, work_position, work_status, status, transfer_date, transfer_reason, remarks, " +
            "create_time, update_time, create_by, update_by, deleted, village_id " +
            "FROM party_member " +
            "WHERE deleted = 0 " +
            "<if test='params.villageId != null'>" +
            "AND village_id = #{params.villageId} " +
            "</if>" +
            "<if test='params.keyword != null and params.keyword != \"\"'>" +
            "AND (name LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR id_card LIKE CONCAT('%', #{params.keyword}, '%')) " +
            "</if>" +
            "<if test='params.branch != null and params.branch != \"\" and params.branch != \"all\"'>" +
            "AND branch = #{params.branch} " +
            "</if>" +
            "<if test='params.position != null and params.position != \"\" and params.position != \"all\"'>" +
            "AND position = #{params.position} " +
            "</if>" +
            "<if test='params.status != null and params.status != \"\" and params.status != \"all\"'>" +
            "AND status = #{params.status} " +
            "</if>" +
            "ORDER BY join_date DESC, create_time DESC " +
            "LIMIT #{offset}, #{limit}" +
            "</script>")
    List<PartyMember> selectPartyMemberList(@Param("params") Map<String, Object> params,
                                            @Param("offset") int offset,
                                            @Param("limit") int limit);

    @Select("<script>" +
            "SELECT COUNT(*) FROM party_member " +
            "WHERE deleted = 0 " +
            "<if test='params.villageId != null'>" +
            "AND village_id = #{params.villageId} " +
            "</if>" +
            "<if test='params.keyword != null and params.keyword != \"\"'>" +
            "AND (name LIKE CONCAT('%', #{params.keyword}, '%') " +
            "OR id_card LIKE CONCAT('%', #{params.keyword}, '%')) " +
            "</if>" +
            "<if test='params.branch != null and params.branch != \"\" and params.branch != \"all\"'>" +
            "AND branch = #{params.branch} " +
            "</if>" +
            "<if test='params.position != null and params.position != \"\" and params.position != \"all\"'>" +
            "AND position = #{params.position} " +
            "</if>" +
            "<if test='params.status != null and params.status != \"\" and params.status != \"all\"'>" +
            "AND status = #{params.status} " +
            "</if>" +
            "</script>")
    int countPartyMembers(@Param("params") Map<String, Object> params);

    @Select("SELECT id, name, gender, birth_date, age, id_card, ethnicity, education, political_status, " +
            "join_date, party_age, formal_date, join_type, branch, position, party_group, " +
            "phone, address, registered_address, emergency_contact, emergency_phone, " +
            "work_unit, work_position, work_status, status, transfer_date, transfer_reason, remarks, " +
            "create_time, update_time, create_by, update_by, deleted, village_id " +
            "FROM party_member WHERE id = #{id} AND deleted = 0")
    PartyMember selectPartyMemberById(@Param("id") Long id);

    @Insert("INSERT INTO party_member (name, gender, birth_date, age, id_card, ethnicity, education, political_status, " +
            "join_date, party_age, formal_date, join_type, branch, position, party_group, " +
            "phone, address, registered_address, emergency_contact, emergency_phone, " +
            "work_unit, work_position, work_status, status, transfer_date, transfer_reason, remarks, " +
            "create_time, update_time, create_by, update_by, deleted, village_id) " +
            "VALUES (#{name}, #{gender}, #{birthDate}, #{age}, #{idCard}, #{ethnicity}, #{education}, #{politicalStatus}, " +
            "#{joinDate}, #{partyAge}, #{formalDate}, #{joinType}, #{branch}, #{position}, #{partyGroup}, " +
            "#{phone}, #{address}, #{registeredAddress}, #{emergencyContact}, #{emergencyPhone}, " +
            "#{workUnit}, #{workPosition}, #{workStatus}, #{status}, #{transferDate}, #{transferReason}, #{remarks}, " +
            "#{createTime}, #{updateTime}, #{createBy}, #{updateBy}, 0, #{villageId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertPartyMember(PartyMember partyMember);

    @Update("UPDATE party_member SET " +
            "name = #{name}, gender = #{gender}, birth_date = #{birthDate}, age = #{age}, " +
            "id_card = #{idCard}, ethnicity = #{ethnicity}, education = #{education}, political_status = #{politicalStatus}, " +
            "join_date = #{joinDate}, party_age = #{partyAge}, formal_date = #{formalDate}, join_type = #{joinType}, " +
            "branch = #{branch}, position = #{position}, party_group = #{partyGroup}, " +
            "phone = #{phone}, address = #{address}, registered_address = #{registeredAddress}, " +
            "emergency_contact = #{emergencyContact}, emergency_phone = #{emergencyPhone}, " +
            "work_unit = #{workUnit}, work_position = #{workPosition}, work_status = #{workStatus}, " +
            "status = #{status}, transfer_date = #{transferDate}, transfer_reason = #{transferReason}, remarks = #{remarks}, " +
            "village_id = #{villageId}, update_time = #{updateTime}, update_by = #{updateBy} " +
            "WHERE id = #{id} AND deleted = 0")
    int updatePartyMember(PartyMember partyMember);

    @Update("UPDATE party_member SET deleted = 1, update_time = NOW() WHERE id = #{id}")
    int deletePartyMember(@Param("id") Long id);

    @Select("<script>" +
            "SELECT " +
            "COUNT(*) as totalMembers, " +
            "SUM(CASE WHEN gender = '男' THEN 1 ELSE 0 END) as maleCount, " +
            "SUM(CASE WHEN gender = '女' THEN 1 ELSE 0 END) as femaleCount, " +
            "SUM(CASE WHEN education IN ('大专', '本科', '研究生', '博士') THEN 1 ELSE 0 END) as collegeCount " +
            "FROM party_member WHERE deleted = 0 " +
            "<if test='villageId != null'>" +
            "AND village_id = #{villageId} " +
            "</if>" +
            "</script>")
    Map<String, Object> getPartyMemberStatistics(@Param("villageId") Long villageId);
}

