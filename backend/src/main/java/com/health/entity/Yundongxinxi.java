package com.health.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("yundongxinxi")
public class Yundongxinxi {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String yundongxiangmu;
    private String yundongleixing;
    private String shiherenqun;
    private String xiaohaoreliang;
    private String jianyishizhang;
    private String yundongtupian;
    private Integer thumbsupnum;
    private Integer crazilynum;
    private LocalDateTime clicktime;
    private Integer discussnum;
    private Integer storeupnum;
    private Integer clicknum;
    private LocalDateTime addtime;
}
