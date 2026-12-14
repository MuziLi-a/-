# 全栈骨架应用（Spring Boot 3 + Vue 3 + MySQL 8）

一个可直接用 IntelliJ IDEA 打开的全栈项目骨架，包含后端 REST API、前端管理界面与数据库迁移脚本，并带一个用户 CRUD 示例用于验证完整链路。

## 技术栈

| 层次 | 框架 / 工具 | 版本 |
|------|-------------|------|
| 后端 | Spring Boot | 3.4.1（Java 17+） |
| 后端 | Spring Data JPA / Hibernate | 由 Spring Boot 管理 |
| 后端 | Flyway | 由 Spring Boot 管理 |
| 后端 | SpringDoc OpenAPI | 2.7.0 |
| 后端 | Lombok / Validation / Actuator | 由 Spring Boot 管理 |
| 前端 | Vue 3 / Vite | 3.5 / 6.0 |
| 前端 | Element Plus / Pinia / Vue Router / Axios | 见 `frontend/package.json` |
| 数据库 | MySQL 8（主）/ H2（本地验证） | - |

## 目录结构

```
.
├── backend/     # Spring Boot 后端（Maven 项目，可按 Maven 直接导入 IDEA）
│   └── src/main/java/com/pcxx/fullstack/
│       ├── config/     # 集中配置、CORS、OpenAPI
│       ├── common/     # 统一响应、异常、请求 ID
│       ├── domain/user/# controller / service / repository / dto
│       └── health/     # 健康检查端点
├── frontend/    # Vue 3 + Vite 前端
│   └── src/
│       ├── api/        # Axios 封装与接口定义
│       ├── router/     # 路由
│       ├── stores/     # Pinia
│       └── views/      # 用户管理页面
├── sql/init.sql # 独立的 MySQL 初始化脚本
└── README.md
```

## 用 IDEA 打开

1. 用 IDEA 打开本仓库根目录。
2. 弹出「Load Maven Project」提示时选择加载；若未弹出，右键 `backend/pom.xml` → *Add as Maven Project*。
3. 将 **Project SDK** 与 **Maven Runner JRE** 设置为 **JDK 17 或更高**。
   > 注意：若本机 Maven 命令行绑定 JDK 8，Spring Boot 3 无法编译；IDEA 中务必手动指定 JDK。
4. 前端：IDEA 打开 `frontend/` 目录即可识别 npm 脚本（`dev` / `build` / `preview`）。

## 启动

### 方式 A：零配置本地跑通（H2 内存库，默认）

```bash
# 终端 1 - 后端
cd backend
mvn spring-boot:run

# 终端 2 - 前端
cd frontend
npm install
npm run dev
```

前端访问 `http://localhost:5173`，接口文档 `http://localhost:8080/swagger-ui.html`。

### 方式 B：连接 MySQL 8

1. 初始化数据库：执行 `sql/init.sql`，或先创建空库 `fullstack`，由 Flyway 自动建表。
2. 复制 `backend/.env.example` 为 `backend/.env`，设置 `SPRING_PROFILES_ACTIVE=mysql` 与 `DB_URL` / `DB_USERNAME` / `DB_PASSWORD`。
3. 按方式 A 启动。

## API 端点

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/health` | 存活检查 |
| GET | `/ready` | 就绪检查 |
| GET | `/actuator/health` | Spring Boot 健康检查 |
| GET | `/api/users` | 用户列表 |
| GET | `/api/users/{id}` | 用户详情 |
| POST | `/api/users` | 创建用户 |
| PUT | `/api/users/{id}` | 更新用户 |
| DELETE | `/api/users/{id}` | 删除用户 |
| GET | `/v3/api-docs` | OpenAPI 规范 |
| GET | `/swagger-ui.html` | 接口文档 UI |

所有响应统一为 `{code, message, data, requestId}`，`code=0` 表示成功；错误码为 400/404/409/500，不返回堆栈信息。

## 验证

```bash
cd backend && mvn test          # 后端集成测试（含 CORS 预检）
cd frontend && npm run build    # 前端构建
```

## 已包含的基础能力

- 配置集中管理 + 启动校验
- 类型化异常 + 全局错误处理 + 统一响应信封
- 结构化 JSON 日志 + `X-Request-Id` 全链路贯穿
- 显式来源 CORS
- 数据库迁移（Flyway）、连接池、事务管理
- 优雅停机、健康检查、参数校验
- 前端 Axios 封装：错误文案映射、401 占位、5xx 幂等重试（最多 3 次）

## 后续建议

认证鉴权（JWT + RBAC）、分页排序搜索、后台任务与缓存、生产加固（HTTPS/限流/安全头/日志脱敏）。

真实密钥只放在 `.env` 或环境变量中，`.env` 已在 `.gitignore` 中排除，切勿提交。
