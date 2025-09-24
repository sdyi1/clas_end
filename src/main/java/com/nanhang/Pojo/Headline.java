package com.nanhang.Pojo;

import com.baomidou.mybatisplus.annotation.*;

import java.util.Date;
import lombok.Data;

/**
 * @TableName news_headline
 */

@Data
public class Headline {
    @TableId
    private Integer hid;//头条id

    private String title;//头条标题

    private String article;//头条新闻内容

    private Integer type;//头条类型id

    private Integer publisher;//头条发布用户id

    private Integer pageViews;//头条浏览量

    private Date createTime;

    private Date updateTime;

    @Version
    private Integer version;

    private Integer isDeleted;
}