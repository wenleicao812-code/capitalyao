package com.health.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("news")
public class News {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String introduction;
    private String typename;
    private String name;
    private String headportrait;
    private Integer clicknum;
    private Integer thumbsupnum;
    private Integer crazilynum;
    private Integer storeupnum;
    private String picture;
    private String content;
    private LocalDateTime addtime;
}
