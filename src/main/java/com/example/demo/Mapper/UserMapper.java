package com.example.demo.Mapper;


import com.example.demo.pojo.administrator;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper {
    @Select("select id, unionId, name, phone, isdelete from administrator")
    public List<administrator> List();
}
