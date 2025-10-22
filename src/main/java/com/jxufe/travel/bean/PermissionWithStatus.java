package com.jxufe.travel.bean;

import lombok.Data;

@Data
public class PermissionWithStatus {
    private Integer pid;
    private String permissionName;
    private String permissionDesc;
    private Boolean roleHas;
}
