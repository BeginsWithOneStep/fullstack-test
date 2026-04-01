package com.eamon.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.eamon.backend.convert.UserDTOConvert;
import com.eamon.backend.dto.UserDTO;
import com.eamon.backend.entity.User;
import com.eamon.backend.mapper.UserMapper;
import com.eamon.backend.service.UserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author eamon
 * @since 2026-03-31
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Resource
    private UserMapper userMapper;

    @Override
    public UserDTO findById(Integer id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new RuntimeException("查询数据异常");
        }
        return UserDTOConvert.convertFromUser(user);
    }

    @Override
    public List<UserDTO> findAll() {
        LambdaQueryWrapper<User> queryWrapper = Wrappers.lambdaQuery(User.class);
        queryWrapper.orderByDesc(User::getUpdateTime);
        List<User> userList = userMapper.selectList(queryWrapper);
        if (CollectionUtils.isEmpty(userList)) {
            return new LinkedList<>();
        }
        return userList.stream().map(UserDTOConvert::convertFromUser).toList();
    }

    @Override
    public void add(UserDTO userDTO) {
        User user = new User();
        user.setName(userDTO.getName());
        user.setBirthday(userDTO.getBirthday());
        user.setTelephone(userDTO.getTelephone());
        user.setEmail(userDTO.getEmail());
        user.setAddress(userDTO.getAddress());
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        userMapper.insert(user);
    }
}
