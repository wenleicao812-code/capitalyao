package com.health.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("yinshijihua")
public class Yinshijihua {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String yinshijihua;
    private String yonghuzhanghao;
    private String yonghuxingming;
    private String touxiang;
    private String guwenzhanghao;
    private String guwenxingming;
    private LocalDateTime fabushijian;
    private LocalDateTime addtime;
}
