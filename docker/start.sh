#!/bin/bash

# ===========================================
# 大数据平台 - 快速启动脚本
# ===========================================

set -e

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
PROJECT_DIR="$(dirname "$SCRIPT_DIR")"

cd "$PROJECT_DIR"

# 颜色定义
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# 日志函数
log_info() {
    echo -e "${BLUE}[INFO]${NC} $1"
}

log_success() {
    echo -e "${GREEN}[SUCCESS]${NC} $1"
}

log_warn() {
    echo -e "${YELLOW}[WARN]${NC} $1"
}

log_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# 检查 Docker
check_docker() {
    if ! command -v docker &> /dev/null; then
        log_error "Docker 未安装，请先安装 Docker Desktop"
        log_info "下载地址: https://www.docker.com/products/docker-desktop"
        exit 1
    fi

    if ! docker info &> /dev/null; then
        log_error "Docker 未运行，请先启动 Docker Desktop"
        exit 1
    fi

    log_success "Docker 检查通过"
}

# 检查 Docker Compose
check_docker_compose() {
    if docker compose version &> /dev/null; then
        COMPOSE_CMD="docker compose"
    elif command -v docker-compose &> /dev/null; then
        COMPOSE_CMD="docker-compose"
    else
        log_error "Docker Compose 未安装"
        exit 1
    fi
    log_success "Docker Compose 检查通过"
}

# 启动基础设施
start_infrastructure() {
    log_info "启动基础设施服务..."
    $COMPOSE_CMD up -d mysql redis

    log_info "等待 MySQL 启动..."
    sleep 10

    # 等待 MySQL 就绪
    for i in {1..30}; do
        if docker exec bigdata-mysql mysqladmin ping -h localhost -uroot -proot &> /dev/null; then
            log_success "MySQL 已就绪"
            break
        fi
        log_info "等待 MySQL 启动中... ($i/30)"
        sleep 2
    done

    log_info "等待 Redis 启动..."
    for i in {1..10}; do
        if docker exec bigdata-redis redis-cli ping &> /dev/null; then
            log_success "Redis 已就绪"
            break
        fi
        sleep 1
    done

    log_info "初始化 Nacos 数据库..."
    $COMPOSE_CMD up -d nacos-init

    sleep 5

    log_info "启动 Nacos..."
    $COMPOSE_CMD up -d nacos

    log_info "等待 Nacos 启动..."
    for i in {1..60}; do
        if curl -s http://localhost:8848/nacos/v1/console/health/readiness | grep -q "UP" 2>/dev/null; then
            log_success "Nacos 已就绪"
            break
        fi
        log_info "等待 Nacos 启动中... ($i/60)"
        sleep 3
    done

    log_success "基础设施启动完成"
}

# 构建并启动应用
start_applications() {
    log_info "构建并启动应用服务..."
    $COMPOSE_CMD up -d --build bigdata-gateway bigdata-system

    log_info "等待应用启动..."
    sleep 15

    log_success "应用服务启动完成"
}

# 查看状态
show_status() {
    echo ""
    echo "=========================================="
    echo "       大数据平台服务状态"
    echo "=========================================="
    $COMPOSE_CMD ps
    echo ""
    echo "=========================================="
    echo "       访问地址"
    echo "=========================================="
    echo -e "网关服务:    ${GREEN}http://localhost:8080${NC}"
    echo -e "系统服务:    ${GREEN}http://localhost:8081${NC}"
    echo -e "Nacos控制台: ${GREEN}http://localhost:8848/nacos${NC} (nacos/nacos)"
    echo -e "API文档:     ${GREEN}http://localhost:8080/doc.html${NC}"
    echo ""
    echo "=========================================="
    echo "       测试接口"
    echo "=========================================="
    echo "# 用户登录"
    echo "curl -X POST http://localhost:8080/api/system/auth/login \\"
    echo "  -H 'Content-Type: application/json' \\"
    echo "  -d '{\"username\":\"admin\",\"password\":\"Admin@123\"}'"
    echo ""
    echo "# 查询用户列表"
    echo "curl http://localhost:8080/api/system/user/page \\"
    echo "  -H 'Authorization: Bearer <token>'"
    echo ""
}

# 停止服务
stop_services() {
    log_info "停止所有服务..."
    $COMPOSE_CMD down
    log_success "服务已停止"
}

# 清理数据
clean_data() {
    log_warn "这将删除所有数据卷！"
    read -p "确认删除？(y/N): " confirm
    if [ "$confirm" = "y" ] || [ "$confirm" = "Y" ]; then
        $COMPOSE_CMD down -v
        log_success "数据已清理"
    else
        log_info "操作已取消"
    fi
}

# 查看日志
view_logs() {
    $COMPOSE_CMD logs -f "$1"
}

# 主菜单
show_menu() {
    echo ""
    echo "=========================================="
    echo "       大数据平台管理脚本"
    echo "=========================================="
    echo "1. 启动基础设施 (MySQL + Redis + Nacos)"
    echo "2. 启动全部服务 (包含应用)"
    echo "3. 查看服务状态"
    echo "4. 查看日志 (可选: 指定服务名)"
    echo "5. 停止服务"
    echo "6. 清理所有数据"
    echo "0. 退出"
    echo "=========================================="
}

# 主程序
main() {
    case "$1" in
        start)
            check_docker
            check_docker_compose
            start_infrastructure
            start_applications
            show_status
            ;;
        start-infra)
            check_docker
            check_docker_compose
            start_infrastructure
            show_status
            ;;
        stop)
            stop_services
            ;;
        restart)
            stop_services
            check_docker
            check_docker_compose
            start_infrastructure
            start_applications
            show_status
            ;;
        status)
            show_status
            ;;
        logs)
            view_logs "$2"
            ;;
        clean)
            clean_data
            ;;
        menu)
            check_docker
            check_docker_compose
            while true; do
                show_menu
                read -p "请选择: " choice
                case $choice in
                    1) start_infrastructure; show_status ;;
                    2) start_infrastructure; start_applications; show_status ;;
                    3) show_status ;;
                    4) read -p "输入服务名(留空查看全部): " svc; view_logs "$svc" ;;
                    5) stop_services ;;
                    6) clean_data ;;
                    0) exit 0 ;;
                    *) log_error "无效选择" ;;
                esac
            done
            ;;
        *)
            echo "用法: $0 {start|start-infra|stop|restart|status|logs|clean|menu}"
            echo ""
            echo "命令说明:"
            echo "  start       - 启动全部服务"
            echo "  start-infra - 仅启动基础设施"
            echo "  stop        - 停止服务"
            echo "  restart     - 重启服务"
            echo "  status      - 查看状态"
            echo "  logs        - 查看日志"
            echo "  clean       - 清理数据"
            echo "  menu        - 交互式菜单"
            exit 1
            ;;
    esac
}

main "$@"
