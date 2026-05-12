package com.health.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.health.entity.News;
import com.health.mapper.NewsMapper;
import com.health.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/news")
public class NewsController {

    @Autowired
    private NewsMapper newsMapper;

    @GetMapping("/page")
    public Result<Page<News>> page(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String typename) {
        Page<News> page = new Page<>(pageNum, pageSize);
        QueryWrapper<News> wrapper = new QueryWrapper<>();
        if (title != null && !title.isEmpty()) {
            wrapper.like("title", title);
        }
        if (typename != null && !typename.isEmpty()) {
            wrapper.eq("typename", typename);
        }
        wrapper.orderByDesc("addtime");
        newsMapper.selectPage(page, wrapper);
        return Result.success(page);
    }

    @GetMapping("/list")
    public Result<List<News>> list(@RequestParam(required = false) String typename) {
        QueryWrapper<News> wrapper = new QueryWrapper<>();
        if (typename != null && !typename.isEmpty()) {
            wrapper.eq("typename", typename);
        }
        wrapper.orderByDesc("addtime");
        return Result.success(newsMapper.selectList(wrapper));
    }

    @GetMapping("/{id}")
    public Result<News> getById(@PathVariable Long id) {
        News news = newsMapper.selectById(id);
        if (news != null) {
            news.setClicknum(news.getClicknum() + 1);
            newsMapper.updateById(news);
        }
        return Result.success(news);
    }

    @PostMapping
    public Result<String> save(@RequestBody News news) {
        newsMapper.insert(news);
        return Result.success("添加成功");
    }

    @PutMapping
    public Result<String> update(@RequestBody News news) {
        newsMapper.updateById(news);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        newsMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
