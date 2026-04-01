package com.eamon.backend.controller;

import com.eamon.backend.common.RestResult;
import com.eamon.backend.dto.UserDTO;
import com.eamon.backend.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 *
 * @author eamon
 * @since 2026-03-31
 */
@RestController
@CrossOrigin(origins = {"*"})
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;

    @GetMapping("/findById/{id}")
    public RestResult<UserDTO> findById(@PathVariable Integer id){
        return RestResult.success(userService.findById(id));
    }

    @PostMapping("/list")
    public RestResult<List<UserDTO>> list(){
        return RestResult.success(userService.findAll());
    }

    @PostMapping("/add")
    public RestResult<Void> add(@RequestBody UserDTO userDTO){
        userService.add(userDTO);
        return RestResult.success();
    }
}
