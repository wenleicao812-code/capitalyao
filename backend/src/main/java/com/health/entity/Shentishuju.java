package com.health.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("shentishuju")
public class Shentishuju {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String yonghuzhanghao;
    private String yonghuxingming;
    private String xingbie;
    private Integer nianling;
    private Integer xinlv;
    private String xueya;
    private BigDecimal shengao;
    private BigDecimal tizhong;
    private BigDecimal xuetang;
    private Integer xueyang;
    private LocalDateTime celiangriqi;
    private LocalDateTime addtime;
}
