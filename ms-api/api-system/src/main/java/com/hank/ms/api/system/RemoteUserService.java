package com.hank.ms.api.system;

import com.hank.ms.api.system.model.LoginUser;
import com.hank.ms.common.core.domain.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 系统服务远程调用
 */
@FeignClient(contextId = "remoteUserService", value = "ms-system")
public interface RemoteUserService {

    /**
     * 通过用户名查询用户信息
     *
     * @param username 用户名
     * @return 结果
     */
    @GetMapping("/system/user/info/{username}")
    R<LoginUser> getUserInfo(@PathVariable("username") String username);
}
