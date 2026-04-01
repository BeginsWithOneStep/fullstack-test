package com.eamon.backend.service;

import com.eamon.backend.dto.UserDTO;
import com.eamon.backend.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author eamon
 * @since 2026-03-31
 */
public interface UserService extends IService<User> {

    UserDTO findById(Integer id);

    List<UserDTO> findAll();

    void add(UserDTO userDTO);
}
