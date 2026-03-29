# 大数据平台 BigData Platform

基于 Spring Boot 3.x 的企业级大数据平台，提供数据采集、存储、处理、分析和治理的一站式解决方案。

## 项目结构

```
bigdata/
├── bigdata-common/              # 公共模块
│   ├── common-core/             # 核心工具（Result、异常、常量、枚举）
│   ├── common-mybatis/          # MyBatis Plus 封装
│   ├── common-redis/            # Redis 封装
│   ├── common-security/         # Sa-Token 安全认证
│   └── common-log/              # 操作日志切面
├── bigdata-gateway/             # API 网关服务 (8080)
├── bigdata-system/              # 系统管理服务 (8081)
├── bigdata-metadata/            # 元数据管理服务 (8082)
├── bigdata-scheduler/           # 任务调度服务 (8083)
├── docker/                      # Docker 配置
│   ├── docker-compose.yml       # 完整部署配置
│   ├── docker-compose.dev.yml   # 开发环境配置
│   ├── setup-env.sh             # 环境安装脚本
│   ├── start.sh                 # 启动脚本
│   └── test-api.sh              # API 测试脚本
├── plan.md                      # 项目方案文档
├── CLAUDE.md                    # 代码规范文档
└── README.md                    # 项目说明
```

## 技术栈

| 类型 | 技术 | 版本 |
|------|------|------|
| 基础框架 | Spring Boot | 3.2.2 |
| 微服务 | Spring Cloud | 2023.0.0 |
| 微服务 | Spring Cloud Alibaba | 2023.0.0.0-RC1 |
| ORM | MyBatis Plus | 3.5.5 |
| 数据库连接池 | Druid | 1.2.21 |
| 数据库 | MySQL | 8.0 |
| 缓存 | Redis | 7.x |
| 服务注册/配置 | Nacos | 2.3.0 |
| 权限认证 | Sa-Token | 1.37.0 |
| API 文档 | Knife4j | 4.4.0 |
| 工具类 | Hutool | 5.8.25 |

## 快速开始

### 1. 环境准备

**前置要求：**
- Docker Desktop（已安装并运行）
- JDK 17+
- Maven 3.6+

**自动安装环境（macOS）：**
```bash
cd /Users/coco/Desktop/myone/bigdata/docker
./setup-env.sh
```

**手动安装：**
```bash
# 安装 Homebrew
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# 安装 Java 17 和 Maven
brew install openjdk@17 maven

# 安装 Docker Desktop
brew install --cask docker
# 或手动下载: https://www.docker.com/products/docker-desktop
```

### 2. 启动基础设施

```bash
cd /Users/coco/Desktop/myone/bigdata/docker

# 启动 MySQL + Redis + Nacos
docker compose -f docker-compose.dev.yml up -d

# 查看服务状态
docker compose -f docker-compose.dev.yml ps
```

### 3. 编译项目

```bash
cd /Users/coco/Desktop/myone/bigdata
mvn clean install -DskipTests
```

### 4. 启动服务

```bash
# 启动系统服务
cd bigdata-system
mvn spring-boot:run

# 新终端 - 启动网关服务
cd bigdata-gateway
mvn spring-boot:run

# 新终端 - 启动元数据服务
cd bigdata-metadata
mvn spring-boot:run

# 新终端 - 启动调度服务
cd bigdata-scheduler
mvn spring-boot:run
```

### 5. 访问服务

| 服务 | 地址 | 说明 |
|------|------|------|
| API 网关 | http://localhost:8080 | 统一入口 |
| API 文档 | http://localhost:8080/doc.html | Knife4j |
| Nacos 控制台 | http://localhost:8848/nacos | nacos/nacos |
| Adminer | http://localhost:8088 | MySQL 可视化 |
| Redis Commander | http://localhost:8089 | Redis 可视化 |

## API 测试

```bash
# 执行测试脚本
./docker/test-api.sh

# 手动测试

# 1. 用户登录
curl -X POST http://localhost:8080/api/system/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"username":"admin","password":"Admin@123"}'

# 2. 查询用户列表（需要替换 token）
curl http://localhost:8080/api/system/user/page \
  -H 'Authorization: Bearer <your-token>'

# 3. 创建数据源
curl -X POST http://localhost:8080/api/metadata/datasource \
  -H 'Authorization: Bearer <your-token>' \
  -H 'Content-Type: application/json' \
  -d '{
    "name": "MySQL测试库",
    "type": "MYSQL",
    "host": "localhost",
    "port": 3306,
    "databaseName": "bigdata_system",
    "username": "root",
    "password": "root"
  }'

# 4. 创建调度任务
curl -X POST http://localhost:8080/api/scheduler/job \
  -H 'Authorization: Bearer <your-token>' \
  -H 'Content-Type: application/json' \
  -d '{
    "jobName": "数据同步任务",
    "jobType": "SQL",
    "cronExpression": "0 0 2 * * ?",
    "remark": "每天凌晨2点执行"
  }'
```

## 已实现功能

### 系统管理服务 (bigdata-system)
- ✅ 用户管理（CRUD、分页查询）
- ✅ 用户登录/登出
- ✅ 密码加密（BCrypt）
- ✅ Token 认证（Sa-Token）

### 元数据服务 (bigdata-metadata)
- ✅ 数据源管理
- ✅ 数据源连接测试
- ✅ 元数据表结构定义

### 任务调度服务 (bigdata-scheduler)
- ✅ 任务管理（CRUD）
- ✅ 任务执行/暂停/恢复
- ✅ 执行日志记录

### 网关服务 (bigdata-gateway)
- ✅ 路由转发
- ✅ 统一认证
- ✅ 全局异常处理

## 常用命令

```bash
# 停止基础设施
docker compose -f docker-compose.dev.yml down

# 清理数据卷
docker compose -f docker-compose.dev.yml down -v

# 查看日志
docker compose -f docker-compose.dev.yml logs -f mysql
docker compose -f docker-compose.dev.yml logs -f nacos

# 重新编译
mvn clean install -DskipTests

# 只编译指定模块
mvn clean install -DskipTests -pl bigdata-system -am
```

## 开发规范

详见 [CLAUDE.md](./CLAUDE.md)，包含：
- 命名规范
- 项目分层结构
- 统一返回格式
- 异常处理规范
- 数据库设计规范
- 日志规范

## 后续规划

- [ ] 数据采集服务 (bigdata-collection)
- [ ] 计算引擎服务 (bigdata-compute)
- [ ] 数据质量服务 (bigdata-quality)
- [ ] 监控告警服务 (bigdata-monitor)
