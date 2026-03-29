# Java 项目代码规范

本项目严格遵循以下代码规范，AI 助手在编写代码时必须遵守。

---

## 一、命名规范

### 1.1 基本规则

| 类型 | 规范 | 示例 |
|------|------|------|
| 类名 | UpperCamelCase | `UserService`, `OrderController` |
| 方法名 | lowerCamelCase | `getUserById()`, `calculateTotal()` |
| 变量名 | lowerCamelCase | `userName`, `orderList` |
| 常量名 | UPPER_SNAKE_CASE | `MAX_RETRY_COUNT`, `DEFAULT_TIMEOUT` |
| 包名 | 全小写 | `com.bigdata.system.service` |

### 1.2 类命名后缀约定

```
Controller  -> XxxController    # 控制器
Service     -> XxxService       # 服务接口
ServiceImpl -> XxxServiceImpl   # 服务实现
Repository  -> XxxRepository    # 数据访问
Entity      -> XxxEntity        # 数据库实体
DTO         -> XxxDTO           # 数据传输对象
VO          -> XxxVO            # 视图对象
Mapper      -> XxxMapper        # MyBatis映射器
Config      -> XxxConfig        # 配置类
Exception   -> XxxException     # 自定义异常
```

---

## 二、项目结构规范

### 2.1 标准分层结构

```
com.bigdata.{module}/
├── controller/          # 控制器层
├── service/             # 服务层
│   └── impl/           # 服务实现
├── repository/          # 数据访问层
├── entity/              # 实体类
├── dto/                 # 数据传输对象
│   ├── request/        # 请求DTO
│   └── response/       # 响应DTO
├── vo/                  # 视图对象
├── mapper/              # MyBatis Mapper
├── config/              # 配置类
├── constant/            # 常量类
├── enums/               # 枚举类
├── exception/           # 异常类
├── util/                # 工具类
├── aspect/              # 切面类
└── annotation/          # 自定义注解
```

### 2.2 公共模块结构

```
bigdata-common/
├── common-core/
│   ├── exception/       # 全局异常
│   ├── result/          # 统一返回
│   ├── constant/        # 公共常量
│   ├── enums/           # 公共枚举
│   └── util/            # 工具类
├── common-redis/
├── common-security/
└── common-log/
```

---

## 三、代码规范

### 3.1 统一返回格式

```java
/**
 * 统一返回结果
 */
@Data
public class Result<T> {

    private Integer code;
    private String message;
    private T data;
    private Long timestamp;

    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("success");
        result.setData(data);
        result.setTimestamp(System.currentTimeMillis());
        return result;
    }

    public static <T> Result<T> error(Integer code, String message) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(message);
        result.setTimestamp(System.currentTimeMillis());
        return result;
    }
}
```

### 3.2 分页参数

```java
@Data
public class PageRequest {

    @Min(value = 1, message = "页码最小为1")
    private Integer pageNum = 1;

    @Min(value = 1, message = "每页条数最小为1")
    @Max(value = 100, message = "每页条数最大为100")
    private Integer pageSize = 10;

    private String orderBy;

    private Boolean isAsc = true;
}
```

### 3.3 Controller 规范

```java
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public Result<UserVO> getById(@PathVariable Long id) {
        return Result.success(userService.getById(id));
    }

    @PostMapping
    public Result<Long> create(@Valid @RequestBody UserCreateDTO dto) {
        return Result.success(userService.create(dto));
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @Valid @RequestBody UserUpdateDTO dto) {
        userService.update(id, dto);
        return Result.success(null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return Result.success(null);
    }
}
```

### 3.4 Service 规范

```java
public interface UserService {

    UserVO getById(Long id);

    Long create(UserCreateDTO dto);

    void update(Long id, UserUpdateDTO dto);

    void delete(Long id);

    PageResult<UserVO> page(UserPageQuery query);
}
```

```java
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserVO getById(Long id) {
        UserEntity entity = userRepository.findById(id)
            .orElseThrow(() -> new BusinessException("用户不存在"));
        return userMapper.toVO(entity);
    }

    // ... 其他方法实现
}
```

### 3.5 异常处理规范

```java
/**
 * 业务异常
 */
public class BusinessException extends RuntimeException {

    private final Integer code;

    public BusinessException(String message) {
        super(message);
        this.code = 500;
    }

    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }
}
```

```java
/**
 * 全局异常处理器
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusinessException(BusinessException e) {
        return Result.error(e.getCode(), e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleValidationException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldErrors().stream()
            .map(FieldError::getDefaultMessage)
            .collect(Collectors.joining(", "));
        return Result.error(400, message);
    }
}
```

---

## 四、注解规范

### 4.1 必须使用的注解

```java
// 实体类
@Data                    // Lombok
@TableName("t_user")     // MyBatis Plus
@ApiModel("用户实体")     // Swagger

// 字段
@TableField("user_name") // MyBatis Plus
@ApiModelProperty("用户名") // Swagger

// 控制器
@RestController
@RequestMapping
@RequiredArgsConstructor  // 替代 @Autowired
@Tag(name = "用户管理")    // Swagger

// 服务
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
```

### 4.2 参数校验注解

```java
@Data
public class UserCreateDTO {

    @NotBlank(message = "用户名不能为空")
    @Size(min = 2, max = 20, message = "用户名长度2-20个字符")
    private String username;

    @NotBlank(message = "密码不能为空")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$",
             message = "密码必须包含大小写字母和数字，至少8位")
    private String password;

    @Email(message = "邮箱格式不正确")
    private String email;

    @NotNull(message = "部门ID不能为空")
    private Long deptId;
}
```

---

## 五、数据库规范

### 5.1 表设计规范

```sql
-- 表名使用 t_ 前缀，小写下划线命名
CREATE TABLE t_user (
    id            BIGINT PRIMARY KEY COMMENT '主键ID',
    username      VARCHAR(50) NOT NULL COMMENT '用户名',
    password      VARCHAR(100) NOT NULL COMMENT '密码',
    email         VARCHAR(100) COMMENT '邮箱',
    phone         VARCHAR(20) COMMENT '手机号',
    status        TINYINT DEFAULT 1 COMMENT '状态：0禁用，1启用',
    deleted       TINYINT DEFAULT 0 COMMENT '删除标记：0未删除，1已删除',
    create_time   DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time   DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by     BIGINT COMMENT '创建人',
    update_by     BIGINT COMMENT '更新人',
    UNIQUE KEY uk_username (username),
    KEY idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';
```

### 5.2 必备字段

每个表必须包含以下字段：
- `id` - 主键，BIGINT 类型
- `deleted` - 逻辑删除标记
- `create_time` - 创建时间
- `update_time` - 更新时间
- `create_by` - 创建人
- `update_by` - 更新人

---

## 六、日志规范

### 6.1 日志级别使用

| 级别 | 使用场景 |
|------|----------|
| ERROR | 系统异常、业务错误 |
| WARN | 潜在问题、需要关注的异常情况 |
| INFO | 关键业务流程、重要状态变更 |
| DEBUG | 详细调试信息（生产环境关闭） |
| TRACE | 最详细信息（仅开发调试使用） |

### 6.2 日志规范示例

```java
@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Override
    public Long create(UserCreateDTO dto) {
        log.info("创建用户开始, username={}", dto.getUsername());

        try {
            // 业务逻辑
            Long userId = saveUser(dto);
            log.info("创建用户成功, userId={}", userId);
            return userId;
        } catch (DuplicateKeyException e) {
            log.warn("用户名已存在, username={}", dto.getUsername());
            throw new BusinessException("用户名已存在");
        } catch (Exception e) {
            log.error("创建用户失败, dto={}", dto, e);
            throw new BusinessException("创建用户失败");
        }
    }
}
```

---

## 七、注释规范

### 7.1 类注释

```java
/**
 * 用户服务实现类
 *
 * <p>提供用户的增删改查功能
 *
 * @author bigdata
 * @since 1.0.0
 */
@Service
public class UserServiceImpl implements UserService {
    // ...
}
```

### 7.2 方法注释

```java
/**
 * 根据ID查询用户
 *
 * @param id 用户ID
 * @return 用户信息
 * @throws BusinessException 用户不存在时抛出
 */
@Override
public UserVO getById(Long id) {
    // ...
}
```

### 7.3 复杂逻辑注释

```java
// 计算用户等级：根据消费金额和活跃天数综合计算
// 等级 = (消费金额/1000) * 0.6 + (活跃天数/30) * 0.4
int level = calculateUserLevel(amount, activeDays);
```

---

## 八、其他规范

### 8.1 禁止事项

- ❌ 禁止使用 `System.out.println()`
- ❌ 禁止在循环中执行数据库操作
- ❌ 禁止捕获异常后不处理
- ❌ 禁止使用魔法值（如 `if (status == 1)`）
- ❌ 禁止在 Controller 中直接操作数据库
- ❌ 禁止返回类型为 void 且无响应体的接口

### 8.2 推荐做法

- ✅ 使用 `@RequiredArgsConstructor` 进行构造注入
- ✅ 使用枚举替代常量
- ✅ 使用 Optional 处理空值
- ✅ 使用 Stream API 处理集合操作
- ✅ 使用 Builder 模式构建复杂对象
- ✅ 关键操作添加事务注解

### 8.3 代码格式

```java
// if 语句
if (condition) {
    // do something
} else {
    // do something else
}

// for 循环
for (int i = 0; i < list.size(); i++) {
    // 循环体
}

// 方法参数较多时换行
public Result<Long> create(
    @Valid @RequestBody UserCreateDTO dto,
    HttpServletRequest request
) {
    // ...
}
```

---

## 九、依赖版本管理

```xml
<!-- 父POM版本管理 -->
<properties>
    <java.version>17</java.version>
    <spring-boot.version>3.2.2</spring-boot.version>
    <mybatis-plus.version>3.5.5</mybatis-plus.version>
    <hutool.version>5.8.25</hutool.version>
    <lombok.version>1.18.30</lombok.version>
    <swagger.version>2.2.20</swagger.version>
</properties>
```

---

*此规范文档将作为开发过程中的强制约束，请严格遵守。*
