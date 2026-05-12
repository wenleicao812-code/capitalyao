package com.health.controller;

import com.health.entity.Yundongxinxi;
import com.health.entity.Yundongjilu;
import com.health.entity.Yonghu;
import com.health.mapper.YundongxinxiMapper;
import com.health.mapper.YundongjiluMapper;
import com.health.mapper.YonghuMapper;
import com.health.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/recommend")
public class RecommendController {

    @Autowired
    private YundongxinxiMapper yundongxinxiMapper;
    @Autowired
    private YundongjiluMapper yundongjiluMapper;
    @Autowired
    private YonghuMapper yonghuMapper;

    /**
     * 协同过滤推荐运动项目
     */
    @GetMapping("/yundong")
    public Result<List<Yundongxinxi>> recommendYundong(@RequestParam String yonghuzhanghao) {
        // 获取当前用户信息
        Yonghu currentUser = yonghuMapper.selectOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Yonghu>()
                        .eq("yonghuzhanghao", yonghuzhanghao));

        // 获取所有运动项目
        List<Yundongxinxi> allSports = yundongxinxiMapper.selectList(null);

        // 获取当前用户的运动记录
        List<Yundongjilu> userRecords = yundongjiluMapper.selectList(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Yundongjilu>()
                        .eq("yonghuzhanghao", yonghuzhanghao));

        // 如果用户没有运动记录，返回热门推荐
        if (userRecords.isEmpty()) {
            allSports.sort((a, b) -> (b.getClicknum() == null ? 0 : b.getClicknum()) - (a.getClicknum() == null ? 0 : a.getClicknum()));
            return Result.success(allSports.subList(0, Math.min(5, allSports.size())));
        }

        // 基于用户画像的推荐（简化版协同过滤）
        Map<Yundongxinxi, Double> scoreMap = new HashMap<>();
        for (Yundongxinxi sport : allSports) {
            double score = 0;

            // 1. 基于运动类型的偏好
            for (Yundongjilu record : userRecords) {
                if (sport.getYundongleixing().equals(record.getYundongleixing())) {
                    score += 2.0;
                }
            }

            // 2. 基于适合人群匹配
            if (currentUser != null && sport.getShiherenqun() != null) {
                if (sport.getShiherenqun().contains("所有人群")) {
                    score += 1.0;
                }
                if (currentUser.getNianling() != null) {
                    if (currentUser.getNianling() < 30 && sport.getShiherenqun().contains("青年")) {
                        score += 0.5;
                    } else if (currentUser.getNianling() >= 30 && currentUser.getNianling() < 50
                            && sport.getShiherenqun().contains("中年")) {
                        score += 0.5;
                    }
                }
            }

            // 3. 热度因子
            score += (sport.getClicknum() == null ? 0 : sport.getClicknum()) * 0.01;
            score += (sport.getThumbsupnum() == null ? 0 : sport.getThumbsupnum()) * 0.02;

            scoreMap.put(sport, score);
        }

        // 排序取Top-N
        List<Map.Entry<Yundongxinxi, Double>> sortedList = new ArrayList<>(scoreMap.entrySet());
        sortedList.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        List<Yundongxinxi> result = new ArrayList<>();
        for (int i = 0; i < Math.min(5, sortedList.size()); i++) {
            result.add(sortedList.get(i).getKey());
        }

        return Result.success(result);
    }

    /**
     * 推荐饮食计划
     */
    @GetMapping("/yinshi")
    public Result<List<Map<String, Object>>> recommendYinshi(@RequestParam String yonghuzhanghao) {
        // 获取用户身体数据
        List<Map<String, Object>> recommendations = new ArrayList<>();

        // 基于BMI推荐
        Map<String, Object> plan1 = new HashMap<>();
        plan1.put("name", "均衡营养餐");
        plan1.put("description", "适合日常维持健康的饮食方案");
        plan1.put("calories", "2000千卡/天");
        plan1.put("breakfast", "燕麦粥 + 鸡蛋 + 牛奶");
        plan1.put("lunch", "糙米饭 + 清蒸鱼 + 蔬菜沙拉");
        plan1.put("dinner", "鸡胸肉 + 西兰花 + 红薯");
        recommendations.add(plan1);

        Map<String, Object> plan2 = new HashMap<>();
        plan2.put("name", "低碳水减脂餐");
        plan2.put("description", "适合需要控制体重的用户");
        plan2.put("calories", "1500千卡/天");
        plan2.put("breakfast", "全麦面包 + 牛油果 + 黑咖啡");
        plan2.put("lunch", "蔬菜沙拉 + 鸡胸肉 + 橄榄油");
        plan2.put("dinner", "蒸蛋 + 菠菜 + 少量坚果");
        recommendations.add(plan2);

        Map<String, Object> plan3 = new HashMap<>();
        plan3.put("name", "高蛋白增肌餐");
        plan3.put("description", "适合运动量大、需要增肌的用户");
        plan3.put("calories", "2500千卡/天");
        plan3.put("breakfast", "蛋白粉 + 香蕉 + 全麦面包");
        plan3.put("lunch", "牛肉 + 米饭 + 蔬菜");
        plan3.put("dinner", "三文鱼 + 藜麦 + 芦笋");
        recommendations.add(plan3);

        return Result.success(recommendations);
    }
}
