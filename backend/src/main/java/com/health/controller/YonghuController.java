package com.health.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.health.entity.Yonghu;
import com.health.mapper.YonghuMapper;
import com.health.utils.JwtUtil;
import com.health.utils.Md5Util;
import com.health.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/yonghu")
public class YonghuController {

    @Autowired
    private YonghuMapper yonghuMapper;

    @PostMapping("/register")
    public Result<String> register(@RequestBody Yonghu yonghu) {
        QueryWrapper<Yonghu> wrapper = new QueryWrapper<>();
        wrapper.eq("yonghuzhanghao", yonghu.getYonghuzhanghao());
        if (yonghuMapper.selectCount(wrapper) > 0) {
            return Result.error("账号已存在");
        }
        yonghu.setMima(Md5Util.encrypt(yonghu.getMima()));
        yonghuMapper.insert(yonghu);
        return Result.success("注册成功");
    }

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Yonghu yonghu) {
        QueryWrapper<Yonghu> wrapper = new QueryWrapper<>();
        wrapper.eq("yonghuzhanghao", yonghu.getYonghuzhanghao());
        Yonghu user = yonghuMapper.selectOne(wrapper);
        if (user == null) {
            return Result.error("账号不存在");
        }
        if (!user.getMima().equals(Md5Util.encrypt(yonghu.getMima()))) {
            return Result.error("密码错误");
        }
        String token = JwtUtil.createToken(String.valueOf(user.getId()), user.getYonghuzhanghao(), "用户");
        Map<String, Object> map = new HashMap<>();
        map.put("token", token);
        map.put("user", user);
        return Result.success(map);
    }

    @GetMapping("/info")
    public Result<Yonghu> info(HttpServletRequest request) {
        String token = request.getHeader("token");
        String userId = JwtUtil.getUserId(token);
        Yonghu user = yonghuMapper.selectById(userId);
        return Result.success(user);
    }

    @PutMapping("/update")
    public Result<String> update(@RequestBody Yonghu yonghu) {
        yonghuMapper.updateById(yonghu);
        return Result.success("更新成功");
    }

    @GetMapping("/page")
    public Result<Page<Yonghu>> page(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String yonghuzhanghao,
            @RequestParam(required = false) String yonghuxingming) {
        Page<Yonghu> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Yonghu> wrapper = new QueryWrapper<>();
        if (yonghuzhanghao != null && !yonghuzhanghao.isEmpty()) {
            wrapper.like("yonghuzhanghao", yonghuzhanghao);
        }
        if (yonghuxingming != null && !yonghuxingming.isEmpty()) {
            wrapper.like("yonghuxingming", yonghuxingming);
        }
        yonghuMapper.selectPage(page, wrapper);
        return Result.success(page);
    }

    @GetMapping("/{id}")
    public Result<Yonghu> getById(@PathVariable Long id) {
        return Result.success(yonghuMapper.selectById(id));
    }

    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        yonghuMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
