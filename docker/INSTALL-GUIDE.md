# 大数据平台开发环境 - 安装指南

由于网络下载速度较慢，请按照以下步骤手动下载安装。

---

## 一、下载安装包

### 方法 1：浏览器直接下载（推荐）

点击以下链接使用浏览器下载：

| 工具 | 下载链接 | 文件大小 |
|------|----------|----------|
| **Java 17** | [下载链接](https://download.bell-sw.com/java/17.0.10+11/bellsoft-jdk17.0.10+11-macos-aarch64-full.zip) | ~190MB |
| **Maven** | [下载链接](https://mirrors.tuna.tsinghua.edu.cn/apache/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.tar.gz) | ~9MB |
| **Docker Desktop** | [下载链接](https://desktop.docker.com/mac/main/arm64/Docker.dmg) | ~600MB |

### 方法 2：国内镜像下载

如果上述链接速度慢，可使用以下国内镜像：

**Java 17（阿里云镜像）：**
```bash
# 在终端执行
curl -L -o ~/Downloads/java17.zip \
  "https://mirrors.aliyun.com/openjdk/17.0.2/openjdk-17.0.2_macos-aarch64_bin.tar.gz"
```

**Maven（清华镜像）：**
```bash
curl -L -o ~/Downloads/maven.tar.gz \
  "https://mirrors.tuna.tsinghua.edu.cn/apache/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.tar.gz"
```

---

## 二、安装步骤

### 1. 安装 Java 17

```bash
# 创建目录
mkdir -p ~/tools

# 解压 Java（根据下载的文件格式选择）
cd ~/tools

# 如果下载的是 .zip 格式
unzip ~/Downloads/bellsoft-jdk17*.zip
mv bellsoft-jdk*/ jdk-17

# 如果下载的是 .tar.gz 格式
tar -xzf ~/Downloads/openjdk-17*.tar.gz
mv jdk-17* jdk-17
```

### 2. 安装 Maven

```bash
cd ~/tools
tar -xzf ~/Downloads/apache-maven-3.9.6-bin.tar.gz
```

### 3. 配置环境变量

```bash
# 添加到 shell 配置文件
cat >> ~/.zshrc << 'EOF'

# ===========================================
# 大数据平台开发环境
# ===========================================
export JAVA_HOME=$HOME/tools/jdk-17/Contents/Home
export MAVEN_HOME=$HOME/tools/apache-maven-3.9.6
export PATH=$JAVA_HOME/bin:$MAVEN_HOME/bin:$PATH
EOF

# 使配置生效
source ~/.zshrc
```

### 4. 安装 Docker Desktop

1. 双击下载的 `Docker.dmg` 文件
2. 将 Docker 图标拖到 Applications 文件夹
3. 打开 Docker Desktop 应用
4. 等待 Docker 启动完成（托盘图标稳定）

---

## 三、验证安装

```bash
# 检查 Java
java -version
# 期望输出: openjdk version "17.0.x"

# 检查 Maven
mvn -version
# 期望输出: Apache Maven 3.9.6

# 检查 Docker
docker --version
# 期望输出: Docker version 24.x.x
```

---

## 四、启动项目

```bash
# 进入项目目录
cd /Users/coco/Desktop/myone/bigdata

# 编译项目
mvn clean install -DskipTests

# 启动基础设施
cd docker
docker compose -f docker-compose.dev.yml up -d

# 等待服务启动
# 然后启动应用服务
cd ../bigdata-system
mvn spring-boot:run
```

---

## 五、常见问题

### Q1: 下载速度太慢怎么办？

建议使用浏览器下载，或者使用下载工具（如迅雷、FDM）加速。

### Q2: unzip 命令报错？

确保文件下载完整，可以检查文件大小是否正确。

### Q3: Docker 启动失败？

确保 macOS 系统版本兼容，M1/M2/M3 Mac 需要使用 Apple Silicon 版本。

---

安装完成后，在此对话中回复"完成"，我将继续测试。
