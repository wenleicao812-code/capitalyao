package com.health.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.health.entity.Yundongxinxi;
import com.health.mapper.YundongxinxiMapper;
import com.health.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/yundongxinxi")
public class YundongxinxiController {

    @Autowired
    private YundongxinxiMapper yundongxinxiMapper;

    @GetMapping("/page")
    public Result<Page<Yundongxinxi>> page(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String yundongxiangmu,
            @RequestParam(required = false) String yundongleixing) {
        Page<Yundongxinxi> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Yundongxinxi> wrapper = new QueryWrapper<>();
        if (yundongxiangmu != null && !yundongxiangmu.isEmpty()) {
            wrapper.like("yundongxiangmu", yundongxiangmu);
        }
        if (yundongleixing != null && !yundongleixing.isEmpty()) {
            wrapper.eq("yundongleixing", yundongleixing);
        }
        yundongxinxiMapper.selectPage(page, wrapper);
        return Result.success(page);
    }

    @GetMapping("/list")
    public Result<List<Yundongxinxi>> list() {
        return Result.success(yundongxinxiMapper.selectList(null));
    }

    @GetMapping("/{id}")
    public Result<Yundongxinxi> getById(@PathVariable Long id) {
        return Result.success(yundongxinxiMapper.selectById(id));
    }

    @PostMapping
    public Result<String> save(@RequestBody Yundongxinxi yundongxinxi) {
        yundongxinxiMapper.insert(yundongxinxi);
        return Result.success("添加成功");
    }

    @PutMapping
    public Result<String> update(@RequestBody Yundongxinxi yundongxinxi) {
        yundongxinxiMapper.updateById(yundongxinxi);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        yundongxinxiMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
