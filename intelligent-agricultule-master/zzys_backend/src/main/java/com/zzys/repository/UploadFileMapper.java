package com.zzys.repository;

import com.zzys.entity.UploadFile;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UploadFileMapper {
    @Insert("insert into upload_file(name,user_name,address,authority,create_time) values(#{name},#{userName},#{address},#{authority},#{createTime})")
    void insert(UploadFile uploadFile);

    @Select({
            "<script>",
            "select * from upload_file",
            "where 1=1",
            "<if test='authority != null and authority != \"all\"'>",
            "and authority = #{authority}",
            "</if>",
            "<if test='authority == null or authority == \"all\"'>",
            "and authority != 'all'",
            "</if>",
            "<if test='search != null and search != \"\"'>",
            "and name like concat('%', #{search}, '%')",
            "</if>",
            "order by create_time desc limit #{offset}, #{size}",
            "</script>"
    })
    List<UploadFile> getFileList(String authority, String search, int offset, Integer size);

    @Select("select * from upload_file where id = #{id}")
    UploadFile selectById(Long id);
    
    @Select("select * from upload_file where address = #{path} order by create_time desc limit 1")
    List<UploadFile> selectByPath(String path);

    @Delete("delete from upload_file where id = #{id}")
    void deleteById(Long id);
}
