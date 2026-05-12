package com.health.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("yonghu")
public class Yonghu {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String yonghuzhanghao;
    private String mima;
    private String yonghuxingming;
    private String touxiang;
    private String shoujihao;
    private String xingbie;
    private Integer nianling;
    private LocalDateTime addtime;
}
