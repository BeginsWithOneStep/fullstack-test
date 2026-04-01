package com.eamon.backend.convert;

import com.eamon.backend.dto.UserDTO;
import com.eamon.backend.entity.User;

public class UserDTOConvert {
    public static UserDTO convertFromUser(User user) {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setName(user.getName());
        userDTO.setBirthday(user.getBirthday());
        userDTO.setTelephone(user.getTelephone());
        userDTO.setEmail(user.getEmail());
        userDTO.setAddress(user.getAddress());
        return userDTO;
    }
}
