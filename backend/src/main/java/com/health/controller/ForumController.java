package com.health.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.health.entity.Forum;
import com.health.mapper.ForumMapper;
import com.health.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/forum")
public class ForumController {

    @Autowired
    private ForumMapper forumMapper;

    @GetMapping("/page")
    public Result<Page<Forum>> page(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String title) {
        Page<Forum> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Forum> wrapper = new QueryWrapper<>();
        wrapper.isNull("parentid");
        if (title != null && !title.isEmpty()) {
            wrapper.like("title", title);
        }
        wrapper.orderByDesc("istop", "toptime", "addtime");
        forumMapper.selectPage(page, wrapper);
        return Result.success(page);
    }

    @GetMapping("/detail/{id}")
    public Result<List<Forum>> detail(@PathVariable Long id) {
        QueryWrapper<Forum> wrapper = new QueryWrapper<>();
        wrapper.eq("id", id).or().eq("parentid", id);
        wrapper.orderByAsc("addtime");
        return Result.success(forumMapper.selectList(wrapper));
    }

    @GetMapping("/{id}")
    public Result<Forum> getById(@PathVariable Long id) {
        return Result.success(forumMapper.selectById(id));
    }

    @PostMapping
    public Result<String> save(@RequestBody Forum forum) {
        forumMapper.insert(forum);
        return Result.success("发布成功");
    }

    @PutMapping
    public Result<String> update(@RequestBody Forum forum) {
        forumMapper.updateById(forum);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        forumMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
