package com.example.dashboard.model.entity;

import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 菜单权限表
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SysMenu {
    /**
    * 菜单ID
    */
    private Long menuId;

    /**
    * 父菜单ID
    */
    private Long parentId;

    /**
    * 父节点ID集合
    */
    private String parentIds;

    /**
    * 菜单名称
    */
    private String menuName;

    /**
    * 菜单类型（M目录 C菜单 F按钮）
    */
    private String menuType;

    /**
    * 权限标识
    */
    private String percode;

    /**
    * 路由地址
    */
    private String path;

    /**
    * 备注
    */
    private String remark;

    /**
    * 菜单状态（0正常 1停用）
    */
    private String status;

    /**
    * 创建时间
    */
    private Date createTime;

    /**
    * 更新时间
    */
    private Date updateTime;

    /**
    * 创建者
    */
    private String createBy;

    /**
    * 更新者
    */
    private String updateBy;
}