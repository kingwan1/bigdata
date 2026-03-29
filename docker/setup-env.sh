#!/bin/bash

# ===========================================
# 大数据平台 - 环境安装脚本 (macOS)
# ===========================================

set -e

# 颜色定义
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m'

echo ""
echo "=========================================="
echo "   大数据平台开发环境安装脚本"
echo "=========================================="
echo ""

# 检测芯片架构
ARCH=$(uname -m)
if [ "$ARCH" = "arm64" ]; then
    echo -e "${GREEN}检测到 Apple Silicon (M1/M2/M3)${NC}"
    BREW_PATH="/opt/homebrew"
else
    echo -e "${GREEN}检测到 Intel 芯片${NC}"
    BREW_PATH="/usr/local"
fi
echo ""

# 1. 安装 Homebrew
install_homebrew() {
    if command -v brew &> /dev/null; then
        echo -e "${GREEN}[✓] Homebrew 已安装${NC}"
        return 0
    fi

    echo -e "${YELLOW}[!] 正在安装 Homebrew...${NC}"
    /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

    # 配置 PATH
    if [ "$ARCH" = "arm64" ]; then
        echo 'eval "$(/opt/homebrew/bin/brew shellenv)"' >> ~/.zprofile
        eval "$(/opt/homebrew/bin/brew shellenv)"
    fi

    echo -e "${GREEN}[✓] Homebrew 安装完成${NC}"
}

# 2. 安装 Java 17
install_java() {
    if java -version 2>&1 | grep -q "17"; then
        echo -e "${GREEN}[✓] Java 17 已安装${NC}"
        return 0
    fi

    echo -e "${YELLOW}[!] 正在安装 Java 17...${NC}"
    brew install openjdk@17

    # 创建符号链接
    if [ "$ARCH" = "arm64" ]; then
        sudo ln -sfn /opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk /Library/Java/JavaVirtualMachines/openjdk-17.jdk
    else
        sudo ln -sfn /usr/local/opt/openjdk@17/libexec/openjdk.jdk /Library/Java/JavaVirtualMachines/openjdk-17.jdk
    fi

    # 配置环境变量
    if ! grep -q "JAVA_HOME" ~/.zshrc 2>/dev/null; then
        echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 17)' >> ~/.zshrc
        echo 'export PATH=$JAVA_HOME/bin:$PATH' >> ~/.zshrc
    fi

    echo -e "${GREEN}[✓] Java 17 安装完成${NC}"
}

# 3. 安装 Maven
install_maven() {
    if command -v mvn &> /dev/null; then
        echo -e "${GREEN}[✓] Maven 已安装${NC}"
        return 0
    fi

    echo -e "${YELLOW}[!] 正在安装 Maven...${NC}"
    brew install maven
    echo -e "${GREEN}[✓] Maven 安装完成${NC}"
}

# 4. 安装 Docker Desktop
install_docker() {
    if command -v docker &> /dev/null && docker info &> /dev/null; then
        echo -e "${GREEN}[✓] Docker 已安装并运行${NC}"
        return 0
    fi

    echo -e "${YELLOW}[!] 正在下载 Docker Desktop...${NC}"

    if [ "$ARCH" = "arm64" ]; then
        DOCKER_URL="https://desktop.docker.com/mac/main/arm64/Docker.dmg"
    else
        DOCKER_URL="https://desktop.docker.com/mac/main/amd64/Docker.dmg"
    fi

    curl -L -o /tmp/Docker.dmg "$DOCKER_URL"

    echo -e "${YELLOW}[!] 正在安装 Docker Desktop...${NC}"
    hdiutil attach /tmp/Docker.dmg
    sudo cp -R /Volumes/Docker/Docker.app /Applications/
    hdiutil detach /Volumes/Docker

    echo -e "${YELLOW}[!] 请手动启动 Docker Desktop 应用，然后重新运行此脚本${NC}"
    echo -e "${YELLOW}    打开方式: 在 Finder 中打开 Applications 文件夹，双击 Docker${NC}"

    open -a Docker 2>/dev/null || true

    exit 0
}

# 5. 验证安装
verify_installation() {
    echo ""
    echo "=========================================="
    echo "   环境验证"
    echo "=========================================="

    local all_ok=true

    # Java
    if java -version 2>&1 | grep -q "17"; then
        echo -e "Java:    ${GREEN}$(java -version 2>&1 | head -1)${NC}"
    else
        echo -e "Java:    ${RED}未安装或版本不对${NC}"
        all_ok=false
    fi

    # Maven
    if command -v mvn &> /dev/null; then
        echo -e "Maven:   ${GREEN}$(mvn -version 2>&1 | head -e "${YELLOW}下载地址: https://desktop.docker.com/mac/main/arm64/Docker.dmg${NC}"
    else
        echo -e "${YELLOW}下载地址: https://desktop.docker.com/mac/main/amd64/Docker.dmg${NC}"
    fi

    echo ""
    echo -e "${YELLOW}请手动安装 Docker Desktop 后重新运行此脚本${NC}"
    echo -e "${YELLOW}安装完成后请启动 Docker Desktop${NC}"
    return 1
}

# 5. 验证环境
verify_environment() {
    echo ""
    echo "=========================================="
    echo "   环境验证"
    echo "=========================================="

    local all_ok=true

    # Java
    if java -version 2>&1 | grep -q "17"; then
        JAVA_VER=$(java -version 2>&1 | head -1)
        echo -e "${GREEN}[✓] Java: $JAVA_VER${NC}"
    else
        echo -e "${RED}[✗] Java 17 未安装${NC}"
        all_ok=false
    fi

    # Maven
    if command -v mvn &> /dev/null; then
        MVN_VER=$(mvn -version | head -1)
        echo -e "${GREEN}[✓] Maven: $MVN_VER${NC}"
    else
        echo -e "${RED}[✗] Maven 未安装${NC}"
        all_ok=false
    fi

    # Docker
    if command -v docker &> /dev/null && docker info &> /dev/null; then
        DOCKER_VER=$(docker --version)
        echo -e "${GREEN}[✓] Docker: $DOCKER_VER${NC}"
    else
        echo -e "${RED}[✗] Docker 未安装或未运行${NC}"
        all_ok=false
    fi

    echo ""

    if $all_ok; then
        echo -e "${GREEN}=========================================="
        echo "   环境配置完成！"
        echo "==========================================${NC}"
        echo ""
        echo "下一步操作："
        echo "  cd docker"
        echo "  docker compose -f docker-compose.dev.yml up -d"
        echo ""
        return 0
    else
        echo -e "${YELLOW}请完成缺失的安装后重新运行${NC}"
        return 1
    fi
}

# 主程序
main() {
    echo -e "${BLUE}步骤 1/4: 安装 Homebrew${NC}"
    install_homebrew
    echo ""

    echo -e "${BLUE}步骤 2/4: 安装 Java 17${NC}"
    install_java
    echo ""

    echo -e "${BLUE}步骤 3/4: 安装 Maven${NC}"
    install_maven
    echo ""

    echo -e "${BLUE}步骤 4/4: 安装 Docker${NC}"
    install_docker
    echo ""

    verify_environment
}

main
