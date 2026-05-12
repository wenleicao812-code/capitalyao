package com.health.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("yundongmubiao")
public class Yundongmubiao {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String yundongmingcheng;
    private String yundongleixing;
    private String mubiao;
    private LocalDateTime kaishishijian;
    private LocalDateTime jieshushijian;
    private String yonghuzhanghao;
    private String yonghuxingming;
    private String touxiang;
    private String guwenzhanghao;
    private String guwenxingming;
    private LocalDateTime addtime;
}
