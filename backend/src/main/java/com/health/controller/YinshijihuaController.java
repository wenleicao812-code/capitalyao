package com.health.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.health.entity.Yinshijihua;
import com.health.mapper.YinshijihuaMapper;
import com.health.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/yinshijihua")
public class YinshijihuaController {

    @Autowired
    private YinshijihuaMapper yinshijihuaMapper;

    @GetMapping("/page")
    public Result<Page<Yinshijihua>> page(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String yonghuzhanghao) {
        Page<Yinshijihua> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Yinshijihua> wrapper = new QueryWrapper<>();
        if (yonghuzhanghao != null && !yonghuzhanghao.isEmpty()) {
            wrapper.eq("yonghuzhanghao", yonghuzhanghao);
        }
        yinshijihuaMapper.selectPage(page, wrapper);
        return Result.success(page);
    }

    @GetMapping("/list")
    public Result<List<Yinshijihua>> list(@RequestParam(required = false) String yonghuzhanghao) {
        QueryWrapper<Yinshijihua> wrapper = new QueryWrapper<>();
        if (yonghuzhanghao != null && !yonghuzhanghao.isEmpty()) {
            wrapper.eq("yonghuzhanghao", yonghuzhanghao);
        }
        return Result.success(yinshijihuaMapper.selectList(wrapper));
    }

    @GetMapping("/{id}")
    public Result<Yinshijihua> getById(@PathVariable Long id) {
        return Result.success(yinshijihuaMapper.selectById(id));
    }

    @PostMapping
    public Result<String> save(@RequestBody Yinshijihua yinshijihua) {
        yinshijihuaMapper.insert(yinshijihua);
        return Result.success("添加成功");
    }

    @PutMapping
    public Result<String> update(@RequestBody Yinshijihua yinshijihua) {
        yinshijihuaMapper.updateById(yinshijihua);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        yinshijihuaMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
