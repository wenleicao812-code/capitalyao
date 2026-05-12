package com.health.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.health.entity.Yundongjilu;
import com.health.mapper.YundongjiluMapper;
import com.health.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/yundongjilu")
public class YundongjiluController {

    @Autowired
    private YundongjiluMapper yundongjiluMapper;

    @GetMapping("/page")
    public Result<Page<Yundongjilu>> page(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String yonghuzhanghao,
            @RequestParam(required = false) String yundongmingcheng) {
        Page<Yundongjilu> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Yundongjilu> wrapper = new QueryWrapper<>();
        if (yonghuzhanghao != null && !yonghuzhanghao.isEmpty()) {
            wrapper.eq("yonghuzhanghao", yonghuzhanghao);
        }
        if (yundongmingcheng != null && !yundongmingcheng.isEmpty()) {
            wrapper.like("yundongmingcheng", yundongmingcheng);
        }
        wrapper.orderByDesc("addtime");
        yundongjiluMapper.selectPage(page, wrapper);
        return Result.success(page);
    }

    @GetMapping("/list")
    public Result<List<Yundongjilu>> list(@RequestParam(required = false) String yonghuzhanghao) {
        QueryWrapper<Yundongjilu> wrapper = new QueryWrapper<>();
        if (yonghuzhanghao != null && !yonghuzhanghao.isEmpty()) {
            wrapper.eq("yonghuzhanghao", yonghuzhanghao);
        }
        wrapper.orderByDesc("addtime");
        return Result.success(yundongjiluMapper.selectList(wrapper));
    }

    @GetMapping("/{id}")
    public Result<Yundongjilu> getById(@PathVariable Long id) {
        return Result.success(yundongjiluMapper.selectById(id));
    }

    @PostMapping
    public Result<String> save(@RequestBody Yundongjilu yundongjilu) {
        yundongjiluMapper.insert(yundongjilu);
        return Result.success("添加成功");
    }

    @PutMapping
    public Result<String> update(@RequestBody Yundongjilu yundongjilu) {
        yundongjiluMapper.updateById(yundongjilu);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        yundongjiluMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
