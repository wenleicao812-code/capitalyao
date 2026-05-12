package com.health.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.health.entity.Shentishuju;
import com.health.mapper.ShentishujuMapper;
import com.health.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@RestController
@RequestMapping("/shentishuju")
public class ShentishujuController {

    @Autowired
    private ShentishujuMapper shentishujuMapper;

    @GetMapping("/page")
    public Result<Page<Shentishuju>> page(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String yonghuzhanghao) {
        Page<Shentishuju> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Shentishuju> wrapper = new QueryWrapper<>();
        if (yonghuzhanghao != null && !yonghuzhanghao.isEmpty()) {
            wrapper.eq("yonghuzhanghao", yonghuzhanghao);
        }
        wrapper.orderByDesc("celiangriqi");
        shentishujuMapper.selectPage(page, wrapper);
        return Result.success(page);
    }

    @GetMapping("/list")
    public Result<List<Shentishuju>> list(@RequestParam(required = false) String yonghuzhanghao) {
        QueryWrapper<Shentishuju> wrapper = new QueryWrapper<>();
        if (yonghuzhanghao != null && !yonghuzhanghao.isEmpty()) {
            wrapper.eq("yonghuzhanghao", yonghuzhanghao);
        }
        wrapper.orderByDesc("celiangriqi");
        return Result.success(shentishujuMapper.selectList(wrapper));
    }

    @GetMapping("/{id}")
    public Result<Shentishuju> getById(@PathVariable Long id) {
        return Result.success(shentishujuMapper.selectById(id));
    }

    @PostMapping
    public Result<String> save(@RequestBody Shentishuju shentishuju) {
        // 自动计算BMI
        if (shentishuju.getShengao() != null && shentishuju.getTizhong() != null) {
            BigDecimal height = shentishuju.getShengao();
            BigDecimal weight = shentishuju.getTizhong();
            BigDecimal bmi = weight.divide(height.multiply(height), 2, RoundingMode.HALF_UP);
            // BMI可存储或返回
        }
        shentishujuMapper.insert(shentishuju);
        return Result.success("添加成功");
    }

    @PutMapping
    public Result<String> update(@RequestBody Shentishuju shentishuju) {
        shentishujuMapper.updateById(shentishuju);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        shentishujuMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
