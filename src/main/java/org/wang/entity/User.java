package org.wang.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@TableName("t_user")
@Data
public class User {

    private Integer Id;

    private String name;

    private String phone;

}
