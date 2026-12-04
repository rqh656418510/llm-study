# MCP 舆情分析项目

本项目旨在构建一个本地智能舆情分析系统，通过自然语言处理与多工具协作，实现用户查询意图的自动理解、新闻检索、情绪倾向分析、结构化输出报告与邮件推送。

## 项目介绍

- [手动开发自己的 MCP 项目](http://www.techgrow.cn/posts/6c04834c.html)

## 项目配置

- 替换为你自己的账号信息

```text
# 大模型配置：DeepSeek 的 OpenAI 兼容接口地址、模型名称和 API Key
BASE_URL="https://api.deepseek.com"
MODEL=deepseek-flash
DASHSCOPE_API_KEY="你的 DeepSeek API Key"

# Serper API Key，用于搜索 Google 新闻
SERPER_API_KEY="你的 Serper API Key"

# 发件邮箱 SMTP 配置（比如使用网易 163 邮箱）
SMTP_SERVER=smtp.163.com
SMTP_PORT=465
EMAIL_USER="你的 163 邮箱账号"
EMAIL_PASS="你的 163 邮箱授权码"
```

## 项目运行

- 安装依赖
 
```bash
# 安装包管理器
pip install uv

# 安装项目依赖
uv sync
```

- 运行项目

```bash
# 激活项目虚拟环境（PowerShell）
.\.venv\Scripts\Activate.ps1

# 只需要执行 client.py 就可以运行整个 MCP 项目
python client.py
```

也可以不激活虚拟环境，直接使用：

```bash
uv run python client.py
```
