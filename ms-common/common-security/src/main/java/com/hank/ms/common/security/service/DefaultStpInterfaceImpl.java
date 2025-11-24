package com.hank.ms.common.security.service;

import cn.dev33.satoken.stp.StpInterface;
import java.util.Collections;
import java.util.List;

/**
 * 权限接口默认实现
 * 业务服务应实现此接口以提供实际的权限数据
 */
public class DefaultStpInterfaceImpl implements StpInterface {

    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        return Collections.emptyList();
    }

    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        return Collections.emptyList();
    }
}
