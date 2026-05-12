package com.health.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.health.entity.Users;
import com.health.mapper.UsersMapper;
import com.health.utils.JwtUtil;
import com.health.utils.Md5Util;
import com.health.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UsersController {

    @Autowired
    private UsersMapper usersMapper;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Users user) {
        QueryWrapper<Users> wrapper = new QueryWrapper<>();
        wrapper.eq("username", user.getUsername());
        Users admin = usersMapper.selectOne(wrapper);
        if (admin == null) {
            return Result.error("账号不存在");
        }
        if (!admin.getPassword().equals(Md5Util.encrypt(user.getPassword()))) {
            return Result.error("密码错误");
        }
        String token = JwtUtil.createToken(String.valueOf(admin.getId()), admin.getUsername(), "管理员");
        Map<String, Object> map = new HashMap<>();
        map.put("token", token);
        map.put("user", admin);
        return Result.success(map);
    }

    @GetMapping("/info")
    public Result<Users> info(@RequestParam String token) {
        String userId = JwtUtil.getUserId(token);
        return Result.success(usersMapper.selectById(userId));
    }

    @PutMapping("/update")
    public Result<String> update(@RequestBody Users user) {
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(Md5Util.encrypt(user.getPassword()));
        }
        usersMapper.updateById(user);
        return Result.success("更新成功");
    }
}
