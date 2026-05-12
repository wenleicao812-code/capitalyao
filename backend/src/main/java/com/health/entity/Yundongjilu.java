package com.health.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("yundongjilu")
public class Yundongjilu {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String yundongmingcheng;
    private String yundongleixing;
    private LocalDateTime kaishishijian;
    private LocalDateTime jieshushijian;
    private String yonghuzhanghao;
    private String yonghuxingming;
    private String touxiang;
    private LocalDateTime jilushijian;
    private LocalDateTime addtime;
}
