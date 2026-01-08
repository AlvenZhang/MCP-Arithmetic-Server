# MCP Arithmetic Server

一个为Claude Code提供基本算术运算功能的MCP服务器。

## 功能

提供四个基本的整数算术运算工具：
- `add` - 加法 (a + b)
- `subtract` - 减法 (a - b)
- `multiply` - 乘法 (a × b)
- `divide` - 除法 (dividend ÷ divisor)，包含除零检查

## 安装和配置

### 1. 构建项目

```bash
mvn clean package
```

### 2. 启动服务器

```bash
./mcp-arithmetic.sh
```

## 使用示例

可以通过JSON-RPC协议调用算术工具：

```bash
# 加法示例
echo '{"jsonrpc":"2.0","id":"1","method":"tools/call","params":{"name":"add","arguments":{"a":15,"b":25}}}' | ./mcp-arithmetic.sh

# 除法示例
echo '{"jsonrpc":"2.0","id":"2","method":"tools/call","params":{"name":"divide","arguments":{"dividend":100,"divisor":4}}}' | ./mcp-arithmetic.sh

# 乘法示例
echo '{"jsonrpc":"2.0","id":"3","method":"tools/call","params":{"name":"multiply","arguments":{"a":7,"b":8}}}' | ./mcp-arithmetic.sh
```

## 工具详情

### add (加法)
- **参数**:
  - `a` (integer): 第一个整数
  - `b` (integer): 第二个整数
- **返回**: 两个整数的和

### subtract (减法)
- **参数**:
  - `a` (integer): 被减数
  - `b` (integer): 减数
- **返回**: a - b 的结果

### multiply (乘法)
- **参数**:
  - `a` (integer): 第一个整数
  - `b` (integer): 第二个整数
- **返回**: 两个整数的乘积

### divide (除法)
- **参数**:
  - `dividend` (integer): 被除数
  - `divisor` (integer): 除数
- **返回**: 整数除法的结果
- **错误处理**: 如果除数为0，返回错误信息

## 故障排除

### 权限问题
确保启动脚本有执行权限：
```bash
chmod +x mcp-arithmetic.sh
```

### Java环境
确保系统安装了Java 21或更高版本：
```bash
java -version
```

### 测试服务器
可以手动测试服务器是否正常工作：
```bash
echo '{"jsonrpc":"2.0","id":"test","method":"tools/list","params":{}}' | ./mcp-arithmetic.sh
```

## 技术详情

- **协议**: JSON-RPC 2.0 over stdio
- **框架**: Spring Boot 2.7.18
- **Java版本**: 21
- **数据类型**: 仅支持整数运算