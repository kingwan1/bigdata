#!/bin/bash

# ===========================================
# 大数据平台 - 开发工具安装脚本
# 自动下载并配置 Java 17 和 Maven
# ===========================================

set -e

TOOLS_DIR="$HOME/tools"
JAVA_HOME="$TOOLS_DIR/jdk-17"
MAVEN_HOME="$TOOLS_DIR/apache-maven-3.9.6"

# 颜色定义
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m'

echo ""
echo "=========================================="
echo "   开发工具安装脚本"
echo "=========================================="
echo ""

# 创建工具目录
mkdir -p "$TOOLS_DIR"
cd "$TOOLS_DIR"

# 检测系统架构
ARCH=$(uname -m)
echo -e "${BLUE}系统架构: $ARCH${NC}"

# 1. 下载 Java 17
download_java() {
    if [ -d "$JAVA_HOME" ]; then
        echo -e "${GREEN}[✓] Java 17 已存在${NC}"
        return 0
    fi

    echo -e "${YELLOW}[!] 下载 Java 17...${NC}"

    if [ "$ARCH" = "arm64" ]; then
        JAVA_URL="https://download.bell-sw.com/java/17.0.9+11/bellsoft-jdk17.0.9+11-macos-aarch64-full.zip"
    else
        JAVA_URL="https://download.bell-sw.com/java/17.0.9+11/bellsoft-jdk17.0.9+11-macos-x64-full.zip"
    fi

    curl -L -o java17.zip "$JAVA_URL"

    echo -e "${YELLOW}[!] 解压 Java 17...${NC}"
    unzip -q java17.zip
    mv bellsoft-jdk*/ "$JAVA_HOME" 2>/dev/null || true
    rm -f java17.zip

    echo -e "${GREEN}[✓] Java 17 安装完成${NC}"
}

# 2. 下载 Maven
download_maven() {
    if [ -d "$MAVEN_HOME" ]; then
        echo -e "${GREEN}[✓] Maven 已存在${NC}"
        return 0
    fi

    echo -e "${YELLOW}[!] 下载 Maven 3.9.6...${NC}"
    curl -L -o maven.tar.gz "https://dlcdn.apache.org/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.tar.gz"

    echo -e "${YELLOW}[!] 解压 Maven...${NC}"
    tar -xzf maven.tar.gz
    rm -f maven.tar.gz

    echo -e "${GREEN}[✓] Maven 安装完成${NC}"
}

# 3. 配置环境变量
setup_env() {
    echo -e "${YELLOW}[!] 配置环境变量...${NC}"

    # 检查使用的 shell
    SHELL_RC="$HOME/.zshrc"
    if [ -n "$BASH_VERSION" ]; then
        SHELL_RC="$HOME/.bashrc"
    fi

    # 添加 Java 和 Maven 环境变量
    if ! grep -q "BIGDATA_JAVA_HOME" "$SHELL_RC" 2>/dev/null; then
        cat >> "$SHELL_RC" << 'EOF'

# ===========================================
# 大数据平台开发环境
# ===========================================
export BIGDATA_JAVA_HOME="$HOME/tools/jdk-17"
export BIGDATA_MAVEN_HOME="$HOME/tools/apache-maven-3.9.6"
export PATH="$BIGDATA_JAVA_HOME/bin:$BIGDATA_MAVEN_HOME/bin:$PATH"

# 优先使用 JDK 17
if [ -d "$BIGDATA_JAVA_HOME" ]; then
    export JAVA_HOME="$BIGDATA_JAVA_HOME"
fi
EOF
        echo -e "${GREEN}[✓] 环境变量配置完成${NC}"
    else
        echo -e "${GREEN}[✓] 环境变量已配置${NC}"
    fi
}

# 4. 创建快捷启动脚本
create_start_script() {
    echo -e "${YELLOW}[!] 创建启动脚本...${NC}"

    cat > "$HOME/tools/bigdata-env.sh" << 'EOF'
#!/bin/bash
# 大数据平台开发环境设置
export JAVA_HOME="$HOME/tools/jdk-17"
export MAVEN_HOME="$HOME/tools/apache-maven-3.9.6"
export PATH="$JAVA_HOME/bin:$MAVEN_HOME/bin:$PATH"
echo "Java: $(java -version 2>&1 | head -1)"
echo "Maven: $(mvn -version 2>&1 | head -1)"
EOF
    chmod +x "$HOME/tools/bigdata-env.sh"

    echo -e "${GREEN}[✓] 启动脚本创建完成: ~/tools/bigdata-env.sh${NC}"
}

# 5. 验证安装
verify() {
    echo ""
    echo "=========================================="
    echo "   安装验证"
    echo "=========================================="

    export JAVA_HOME="$TOOLS_DIR/jdk-17"
    export MAVEN_HOME="$TOOLS_DIR/apache-maven-3.9.6"
    export PATH="$JAVA_HOME/bin:$MAVEN_HOME/bin:$PATH"

    if [ -x "$JAVA_HOME/bin/java" ]; then
        echo -e "${GREEN}[✓] Java: $($JAVA_HOME/bin/java -version 2>&1 | head -1)${NC}"
    else
        echo -e "${RED}[✗] Java 安装失败${NC}"
    fi

    if [ -x "$MAVEN_HOME/bin/mvn" ]; then
        echo -e "${GREEN}[✓] Maven: $($MAVEN_HOME/bin/mvn -version 2>&1 | head -1)${NC}"
    else
        echo -e "${RED}[✗] Maven 安装失败${NC}"
    fi

    echo ""
    echo "=========================================="
    echo "   使用说明"
    echo "=========================================="
    echo ""
    echo "请重新打开终端或执行以下命令："
    echo ""
    echo "  source ~/.zshrc"
    echo ""
    echo "或者在当前终端临时使用："
    echo ""
    echo "  source ~/tools/bigdata-env.sh"
    echo ""
}

# 主程序
main() {
    download_java
    download_maven
    setup_env
    create_start_script
    verify
}

main
