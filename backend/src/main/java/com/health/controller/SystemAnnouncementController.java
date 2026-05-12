package com.health.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.health.entity.SystemAnnouncement;
import com.health.mapper.SystemAnnouncementMapper;
import com.health.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/systemAnnouncement")
public class SystemAnnouncementController {

    @Autowired
    private SystemAnnouncementMapper systemAnnouncementMapper;

    @GetMapping("/page")
    public Result<Page<SystemAnnouncement>> page(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<SystemAnnouncement> page = new Page<>(pageNum, pageSize);
        systemAnnouncementMapper.selectPage(page, new QueryWrapper<>());
        return Result.success(page);
    }

    @GetMapping("/list")
    public Result<List<SystemAnnouncement>> list() {
        return Result.success(systemAnnouncementMapper.selectList(null));
    }

    @GetMapping("/{id}")
    public Result<SystemAnnouncement> getById(@PathVariable Long id) {
        return Result.success(systemAnnouncementMapper.selectById(id));
    }

    @PostMapping
    public Result<String> save(@RequestBody SystemAnnouncement announcement) {
        systemAnnouncementMapper.insert(announcement);
        return Result.success("添加成功");
    }

    @PutMapping
    public Result<String> update(@RequestBody SystemAnnouncement announcement) {
        systemAnnouncementMapper.updateById(announcement);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        systemAnnouncementMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
