package com.hank.ms.system.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("sys_menu")
public class SysMenu implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long menuId;

    private String menuName;

    private Long parentId;

    private Integer orderNum;

    private String path;

    private String component;

    /** 权限标识 */
    private String perms;

    /** 类型 M:目录 C:菜单 F:按钮 */
    private String menuType;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
