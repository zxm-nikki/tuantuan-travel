package com.jxufe.travel.pojo;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
public class Member {

    @TableId
    private Integer mid;
    private String username;
    private String password;
    private String email;
    private String phoneNum;
    private String sex;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date birthday;
    private boolean active;
    private String activeCode;

}
