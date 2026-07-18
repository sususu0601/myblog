package com.sususu0601.myblog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sususu0601.myblog.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
