package com.health.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.health.entity.Yundongmubiao;
import com.health.mapper.YundongmubiaoMapper;
import com.health.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/yundongmubiao")
public class YundongmubiaoController {

    @Autowired
    private YundongmubiaoMapper yundongmubiaoMapper;

    @GetMapping("/page")
    public Result<Page<Yundongmubiao>> page(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String yonghuzhanghao,
            @RequestParam(required = false) String yundongmingcheng) {
        Page<Yundongmubiao> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Yundongmubiao> wrapper = new QueryWrapper<>();
        if (yonghuzhanghao != null && !yonghuzhanghao.isEmpty()) {
            wrapper.eq("yonghuzhanghao", yonghuzhanghao);
        }
        if (yundongmingcheng != null && !yundongmingcheng.isEmpty()) {
            wrapper.like("yundongmingcheng", yundongmingcheng);
        }
        yundongmubiaoMapper.selectPage(page, wrapper);
        return Result.success(page);
    }

    @GetMapping("/list")
    public Result<List<Yundongmubiao>> list(@RequestParam(required = false) String yonghuzhanghao) {
        QueryWrapper<Yundongmubiao> wrapper = new QueryWrapper<>();
        if (yonghuzhanghao != null && !yonghuzhanghao.isEmpty()) {
            wrapper.eq("yonghuzhanghao", yonghuzhanghao);
        }
        return Result.success(yundongmubiaoMapper.selectList(wrapper));
    }

    @GetMapping("/{id}")
    public Result<Yundongmubiao> getById(@PathVariable Long id) {
        return Result.success(yundongmubiaoMapper.selectById(id));
    }

    @PostMapping
    public Result<String> save(@RequestBody Yundongmubiao yundongmubiao) {
        yundongmubiaoMapper.insert(yundongmubiao);
        return Result.success("添加成功");
    }

    @PutMapping
    public Result<String> update(@RequestBody Yundongmubiao yundongmubiao) {
        yundongmubiaoMapper.updateById(yundongmubiao);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        yundongmubiaoMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
