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

### 2. 在Claude Code中配置

#### 方法A: 通过设置界面
1. 打开Claude Code设置
2. 找到"MCP Servers"部分
3. 添加新服务器：
   - **名称**: `arithmetic-server`
   - **命令**: `/Users/xxxxxx/project/mcp-addition/mcp-arithmetic.sh`

#### 方法B: 通过配置文件
将以下配置添加到Claude Code的配置文件中：

```json
{
  "mcpServers": {
    "arithmetic-server": {
      "command": "/Users/xxxxxx/project/mcp-addition/mcp-arithmetic.sh",
      "args": [],
      "env": {}
    }
  }
}
```

### 3. 重启Claude Code

配置完成后，重启Claude Code以加载新的MCP服务器。

## 使用示例

配置完成后，你可以在Claude Code中直接使用这些工具：

```
请帮我计算 15 + 25
请计算 100 除以 4
请计算 7 乘以 8
```

Claude Code会自动调用相应的算术工具来完成计算。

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