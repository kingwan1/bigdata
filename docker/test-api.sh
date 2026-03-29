#!/bin/bash

# ===========================================
# API 测试脚本
# ===========================================

BASE_URL="http://localhost:8080"
TOKEN=""

# 颜色定义
GREEN='\033[0;32m'
RED='\033[0;31m'
NC='\033[0m'

echo "=========================================="
echo "       大数据平台 API 测试"
echo "=========================================="

# 1. 测试健康检查
echo -e "\n${GREEN}[1] 测试健康检查${NC}"
curl -s "$BASE_URL/actuator/health" | jq . 2>/dev/null || echo "服务未启动或健康检查失败"

# 2. 测试登录
echo -e "\n${GREEN}[2] 测试用户登录${NC}"
LOGIN_RESPONSE=$(curl -s -X POST "$BASE_URL/api/system/auth/login" \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"Admin@123"}')

echo "$LOGIN_RESPONSE" | jq . 2>/dev/null || echo "$LOGIN_RESPONSE"

# 提取 token
TOKEN=$(echo "$LOGIN_RESPONSE" | jq -r '.data.accessToken' 2>/dev/null)

if [ "$TOKEN" = "null" ] || [ -z "$TOKEN" ]; then
    echo -e "${RED}登录失败，无法继续测试${NC}"
    exit 1
fi

echo -e "\n${GREEN}Token: ${TOKEN:0:20}...${NC}"

# 3. 测试获取当前用户
echo -e "\n${GREEN}[3] 获取当前用户信息${NC}"
curl -s "$BASE_URL/api/system/user/1" \
  -H "Authorization: Bearer $TOKEN" | jq . 2>/dev/null

# 4. 测试分页查询
echo -e "\n${GREEN}[4] 分页查询用户列表${NC}"
curl -s "$BASE_URL/api/system/user/page?pageNum=1&pageSize=10" \
  -H "Authorization: Bearer $TOKEN" | jq . 2>/dev/null

# 5. 测试创建用户
echo -e "\n${GREEN}[5] 创建新用户${NC}"
CREATE_RESPONSE=$(curl -s -X POST "$BASE_URL/api/system/user" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "Test@123456",
    "nickname": "测试用户",
    "email": "test@bigdata.com",
    "phone": "13900139000",
    "gender": 1,
    "status": 1
  }')

echo "$CREATE_RESPONSE" | jq . 2>/dev/null
USER_ID=$(echo "$CREATE_RESPONSE" | jq -r '.data' 2>/dev/null)

# 6. 测试更新用户
if [ "$USER_ID" != "null" ] && [ -n "$USER_ID" ]; then
    echo -e "\n${GREEN}[6] 更新用户信息${NC}"
    curl -s -X PUT "$BASE_URL/api/system/user" \
      -H "Authorization: Bearer $TOKEN" \
      -H "Content-Type: application/json" \
      -d "{
        \"id\": $USER_ID,
        \"nickname\": \"测试用户-已更新\",
        \"email\": \"test_updated@bigdata.com\"
      }" | jq . 2>/dev/null

    # 7. 删除用户
    echo -e "\n${GREEN}[7] 删除用户${NC}"
    curl -s -X DELETE "$BASE_URL/api/system/user/$USER_ID" \
      -H "Authorization: Bearer $TOKEN" | jq . 2>/dev/null
fi

# 8. 测试登出
echo -e "\n${GREEN}[8] 用户登出${NC}"
curl -s -X POST "$BASE_URL/api/system/auth/logout" \
  -H "Authorization: Bearer $TOKEN" | jq . 2>/dev/null

echo -e "\n${GREEN}=========================================="
echo "       测试完成"
echo "==========================================${NC}"
