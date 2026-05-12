package com.health.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("forum")
public class Forum {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String content;
    private Long parentid;
    private Long userid;
    private String username;
    private String avatarurl;
    private String isdone;
    private Integer istop;
    private LocalDateTime toptime;
    private LocalDateTime addtime;
}
