package com.hank.ms.auth.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.hank.ms.api.system.RemoteUserService;
import com.hank.ms.api.system.model.LoginUser;
import com.hank.ms.auth.form.LoginBody;
import com.hank.ms.common.core.domain.R;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final RemoteUserService remoteUserService;

    @PostMapping("/login")
    public R<String> login(@RequestBody LoginBody loginBody) {
        // 1. 远程调用查询用户
        R<LoginUser> result = remoteUserService.getUserInfo(loginBody.getUsername());
        if (result.getCode() != R.SUCCESS) {
            return R.fail(result.getMsg());
        }
        LoginUser userInfo = result.getData();

        // 2. 校验密码 (这里简单比对，实际应使用 BCryptPasswordEncoder)
        if (!userInfo.getPassword().equals(loginBody.getPassword())) {
            return R.fail("密码错误");
        }

        // 3. 登录
        StpUtil.login(userInfo.getUserId());

        // 4. 返回 Token
        return R.ok(StpUtil.getTokenValue());
    }
}
