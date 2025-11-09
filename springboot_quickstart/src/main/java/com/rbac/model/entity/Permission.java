package com.rbac.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Permission {
    private Long id;
    private String permissionName;
    private Long parentId;
    private Integer type;
    private String code;
    private String path;
    private String icon;
    private Integer sortOrder;
    private String createBy;
    private LocalDateTime createTime;
    private String updateBy;
    private LocalDateTime updateTime;
    private Integer isDeleted;

}
