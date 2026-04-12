# 安全上传使用文档

## 1. 本次改动解决了什么

- 管理端 `/admin/common/upload` 现在只允许上传图片。
- 上传前会校验文件是否为空、文件大小、文件扩展名、 MIME 类型，以及文件内容是否真的是图片。
- OSS 上传时会补充 `Content-Type` 元数据，避免所有文件都以默认二进制类型落库。
- 仓库中的 `application-dev.yml` 已改成环境变量占位符，不再提交本地明文密钥。
- 新增 `.gitignore` 规则，避免运行日志和证书文件再次被提交。

## 2. 上传接口说明

接口地址：

```text
POST /admin/common/upload
```

表单字段：

```text
file=<图片文件>
```

当前默认限制：

- 仅允许 `jpg`、`jpeg`、`png`、`gif`
- 单文件最大 `2MB`
- 文件名最长 `120` 个字符

上传成功后返回 OSS 访问地址。

## 3. 可以怎么调整上传限制

在 `sky-admin-operation-service/src/main/resources/application.yml` 中可以调整：

```yml
spring:
  servlet:
    multipart:
      max-file-size: 2MB
      max-request-size: 2MB

sky:
  upload:
    max-file-size: 2097152
    max-file-name-length: 120
    allowed-image-extensions: jpg,jpeg,png,gif
    allowed-content-types: image/jpeg,image/png,image/gif
```

也可以通过环境变量覆盖：

```text
SKY_UPLOAD_MAX_FILE_SIZE
SKY_UPLOAD_MAX_FILE_NAME_LENGTH
SKY_UPLOAD_ALLOWED_EXTENSIONS
SKY_UPLOAD_ALLOWED_CONTENT_TYPES
```

## 4. 开发配置怎么填写

仓库里的 `application-dev.yml` 现在只保留安全占位符，真正的敏感值建议通过环境变量注入。

常用变量如下：

```text
SKY_DB_HOST
SKY_DB_PORT
SKY_DB_NAME
SKY_DB_USERNAME
SKY_DB_PASSWORD

SKY_OSS_ENDPOINT
SKY_OSS_ACCESS_KEY_ID
SKY_OSS_ACCESS_KEY_SECRET
SKY_OSS_BUCKET_NAME

SKY_REDIS_HOST
SKY_REDIS_PORT
SKY_REDIS_PASSWORD

SKY_WECHAT_APPID
SKY_WECHAT_SECRET
SKY_WECHAT_MCHID
SKY_WECHAT_MCH_SERIAL_NO
SKY_WECHAT_API_V3_KEY
SKY_WECHAT_NOTIFY_URL
SKY_WECHAT_REFUND_NOTIFY_URL
```

如果你更习惯本地文件方式，可以在本机自行把占位符替换成实际值，但不要再提交到远端仓库。

## 5. 推荐的公开仓库使用习惯

- 不要提交 `runtime-logs/`
- 不要提交 `.env`、证书、私钥
- 不要把 OSS、微信支付、数据库密码写死在 Git 仓库里
- 若上传接口未来要支持更多类型，优先增加白名单，不要放开为任意文件

## 6. 验证建议

- 上传正常 jpg/png/gif 图片，确认返回 OSS 地址
- 上传超大文件，确认接口拒绝
- 上传扩展名伪装的非图片文件，确认接口拒绝
- 上传空文件，确认接口拒绝
