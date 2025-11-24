# ms-fundation 项目概览

## 项目结构
```
ms-fundation/
├─ ms-gateway/      # Spring Cloud Gateway，统一入口，统一鉴权（Sa‑Token）
│   └─ src/main/resources/application.yml   # Gateway 配置、路由、Redis、Sa‑Token
│   └─ src/main/java/com/hank/ms/gateway/... # 路由、过滤器配置
├─ ms-auth/         # 鉴权服务，提供登录、Token 生成、用户信息查询
│   └─ src/main/resources/application.yml   # Auth 服务端口 9100、Redis、Sa‑Token
│   └─ src/main/java/com/hank/ms/auth/...   # AuthController、RemoteUserService
├─ ms-system/       # 业务系统服务，示例用户信息查询接口
│   └─ src/main/resources/application.yml   # System 服务端口 9200、Redis、Sa‑Token
│   └─ src/main/java/com/hank/ms/system/... # SysUserController、Domain、Mapper
├─ ms-common/       # 公共模块，封装通用工具、实体、返回体 R
├─ ms-api/          # 对外 API 接口定义（starter），供其他微服务依赖
├─ pom.xml          # 父 POM，统一管理依赖、插件、模块聚合
└─ .gitignore       # 忽略编译产物、IDE 配置、日志等
```

## 关键功能
- **统一网关** (`ms-gateway`)：使用 **Sa‑Token** 实现统一鉴权，所有请求在进入业务服务前都会校验登录状态。
- **认证中心** (`ms-auth`)：提供 `/auth/login` 登录接口，返回 Sa‑Token token；通过远程调用 `ms-system` 获取用户信息。
- **业务系统** (`ms-system`)：示例用户信息查询接口 `GET /system/user/info/{username}`，返回 `LoginUser` 对象。
- **Redis**：在各服务的 `application.yml` 中统一配置，用于缓存、会话等（后续可扩展 RBAC、权限缓存）。
- **微服务注册与发现**：基于 **Spring Cloud Alibaba Nacos**，各服务自动向 Nacos 注册并通过 `lb://` 进行负载均衡。
- **统一返回体**：`R<T>`（位于 `ms-common`）统一包装接口返回，包含 `code`、`msg`、`data`。

## 快速启动步骤
1. **启动 Nacos**（本地或 Docker）
2. **启动子服务**（顺序不重要，Gateway 会自动发现）
   ```bash
   # 在项目根目录执行
   ./mvnw spring-boot:run -pl ms-auth
   ./mvnw spring-boot:run -pl ms-system
   ./mvnw spring-boot:run -pl ms-gateway
   ```
3. **登录获取 Token**
   ```bash
   curl -X POST http://localhost:9000/auth/login \
        -H "Content-Type: application/json" \
        -d '{"username":"admin","password":"123456"}'
   ```
4. **访问受保护的业务接口**（携带返回的 `satoken` Header）
   ```bash
   curl http://localhost:9000/system/user/info/admin \
        -H "satoken: <your-token>"
   ```

## 贡献指南
- **代码风格**：使用 `spring-boot-starter-parent` 推荐的格式，保持统一的包结构。
- **新增模块**：在根 `pom.xml` 中添加 `<module>`，并在对应目录下创建 `src/main/java`、`src/main/resources`。
- **提交规范**：遵循 Conventional Commits，确保 CI 能通过。

---
*本项目旨在提供一个 **Spring Cloud 微服务基础框架**，可在此基础上快速构建业务微服务。*
