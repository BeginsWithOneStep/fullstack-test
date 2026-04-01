package com.eamon.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.eamon.backend.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author eamon
 * @since 2026-03-31
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

}
