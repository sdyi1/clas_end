package com.nanhang.Pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

/**
 *
 * @author 徐
 * @TableName news_user
 */

@Data
public class User {
    @TableId
    private Integer uid;

    private String username;

    private String userPwd;

    private String nickName;
    @Version
    private Integer version;

    private Integer isDeleted;
}