package com.jxufe.travel.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class Product {

    @TableId
    private Integer pid;
    private String productName;
    private BigDecimal price;
    private String hotline;
    private Boolean status;
    private String productDesc;
    private String pImage;
    private Integer cid;
    @TableField(exist = false)
    private Category category;

}
