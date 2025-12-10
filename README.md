## 项目简介
- Spring Boot 3 + Spring AI 的示例项目，演示如何通过 MCP（Model Context Protocol）工具链，让大模型在调用本地数据（班级/学生信息）后，使用 `@antv/mcp-server-chart` 生成可访问的图表地址。
- 内置 PostgreSQL 数据示例，启动时自动生成 10 个班级、每班 40 名学生的随机数据（`DataInitializer`）。
- 默认监听端口 `8090`，Ollama 模型使用 `qwen3`，MCP 以 stdio 方式通过 `npx @antv/mcp-server-chart` 提供制图能力。

## 核心能力
- `SystemTool`：获取当前时间。
- `ClassroomTool`：返回所有班级列表（JSON）。
- `StudentTool`：按班级名称统计性别分布，返回“男生/女生”计数。
- `ChatService`：将问题发送给大模型，自动编排工具调用，并生成图表 URL（通过 MCP Chart 工具）。

## 环境要求
- Java 17，Maven
- PostgreSQL（默认连接 `jdbc:postgresql://localhost:5432/mcp-chart`，用户名 `postgres`，密码 `123456`）
- Node.js（提供 `npx` 用于启动 MCP Chart 服务器）
- Ollama（本地可用的 `qwen3` 模型，服务地址默认 `http://localhost:11434/`）

## 本地运行
1) 准备数据库
```bash
createdb mcp-chart
```
如需修改连接信息，调整 `src/main/resources/application.properties`。

2) 启动应用
```bash
mvn spring-boot:run
```
首次运行会自动向数据库写入模拟数据。

> 若未预先下载模型，可先执行 `ollama pull qwen3`，避免首次调用超时。

## 交互示例
- 参考测试用例 `McpChartApplicationTests#call`，示例问题：
```
查询一年级1班的同学性别分布信息，并根据性别绘制饼状图出来。
```

响应数据结果:
```
question:查询一年级1班的同学性别分布信息，并根据性别绘制饼状图出来。

thinking:好的，用户之前查询了一年级1班的性别分布，得到了男生22人，女生18人的结果。现在需要根据这些数据生成一个饼状图。首先，我需要确认用户的需求是否已经全部满足。用户明确要求绘制饼状图，所以接下来的步骤是调用生成饼状图的函数。

查看可用的工具，generate_pie_chart 函数适合用来创建饼状图，参数包括数据、高度、主题、标题、宽度等。数据部分需要将男生和女生的数量转化为数组形式，每个对象包含category和value。之前用户提供的数据是男生22，女生18，所以数据应该是[{"category":"男生","value":22},{"category":"女生","value":18}]。

接下来设置图表的参数，比如高度400，宽度600，主题默认，标题为“一年级1班性别分布”。这些参数符合用户的需求，没有特别复杂的配置，所以直接使用默认值即可。确认参数正确后，调用generate_pie_chart函数，生成饼状图的URL。

最后，确保返回的URL有效，并且图表正确显示数据。用户可能希望直观看到男女比例，饼状图能很好地展示这部分信息。检查是否有其他需求，比如是否需要调整颜色或样式，但用户没有特别说明，所以保持默认设置。完成这些步骤后，将生成的图片URL返回给用户。

answer:![](https://mdn.alipayobjects.com/one_clip/afts/img/M9whQLXKo8YAAAAAQ8AAAAgAoEACAQFr/original)

```

![chart](img.png)

应用会：
1) 通过工具查询班级与学生信息；
2) 调用 MCP Chart 将结果绘制为图表；
3) 返回可直接访问的图表图片 URL（最终响应只包含该 URL）。

## 配置说明（application.properties）
- `server.port`：HTTP 端口，默认 8090。
- `spring.datasource.*`：PostgreSQL 连接信息。
- `spring.jpa.hibernate.ddl-auto`：默认 `update`，可根据需要调整。
- `spring.ai.ollama.base-url`：Ollama 服务地址。
- `spring.ai.mcp.client.stdio.connections.mcp-chart.*`：MCP Chart stdio 配置，默认使用 `npx @antv/mcp-server-chart`。
  - 如果希望使用 SSE，可改用示例中注释的 `spring.ai.mcp.client.sse.connections.mcp-chart.url`。

## 结构概览
- `entity/`：JPA 实体 `Classroom`、`Student`
- `repository/`：数据访问层
- `initializer/`：`DataInitializer`，首启写入演示数据
- `tools/`：暴露给大模型的工具（时间、班级列表、性别统计）
- `service/ChatService`：封装模型调用与工具编排
- `scripts/`：数据库与打包脚本（可选）

## 常见问题
- **模型不可用**：确认 Ollama 已启动且 `qwen3` 已下载；必要时调整模型名。
- **数据库连接失败**：检查 PostgreSQL 服务与账号密码；或更新配置后重启。
- **MCP Chart 启动异常**：确保已安装 Node.js；可以手动运行 `npx -y @antv/mcp-server-chart` 验证。
