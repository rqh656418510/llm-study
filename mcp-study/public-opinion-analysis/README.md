# MCP 舆情分析项目

## 项目配置

```text
BASE_URL="https://api.deepseek.com"
MODEL=deepseek-flash
DASHSCOPE_API_KEY="你的 DeepSeek API Key"

SERPER_API_KEY="你的 Serper API Key"

SMTP_SERVER=smtp.163.com
SMTP_PORT=465
EMAIL_USER="你的 163 邮箱账号"
EMAIL_PASS="你的 163 邮箱授权码"
```

## 项目运行

- 安装依赖
 
```bash
pip install uv

uv sync
```

- 运行项目

```bash
python client.py
```

## 项目介绍

- [手动开发自己的 MCP 项目](http://www.techgrow.cn/posts/6c04834c.html)
