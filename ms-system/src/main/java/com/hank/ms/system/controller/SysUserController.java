package com.hank.ms.system.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hank.ms.api.system.model.LoginUser;
import com.hank.ms.common.core.domain.R;
import com.hank.ms.system.domain.SysUser;
import com.hank.ms.system.mapper.SysUserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashSet;

@RestController
@RequestMapping("/system/user")
@RequiredArgsConstructor
public class SysUserController {

    private final SysUserMapper userMapper;

    /**
     * 获取用户信息
     */
    @GetMapping("/info/{username}")
    public R<LoginUser> getUserInfo(@PathVariable("username") String username) {
        SysUser sysUser = userMapper.selectOne(new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUsername, username));

        if (sysUser == null) {
            return R.fail("用户不存在");
        }

        LoginUser loginUser = new LoginUser();
        loginUser.setUserId(sysUser.getUserId());
        loginUser.setUsername(sysUser.getUsername());
        loginUser.setPassword(sysUser.getPassword());
        loginUser.setNickname(sysUser.getNickname());
        // TODO: 查询角色和权限
        loginUser.setRoles(new HashSet<>());
        loginUser.setPermissions(new HashSet<>());

        return R.ok(loginUser);
    }
}
