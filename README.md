# myblog
Spring Boot 3 + Vue3 Blog Project

## 已完成功能

### Users 模块
| 接口 | 说明 |
|------|------|
| GET /users | 查询用户列表 |
| GET /users/{id} | 根据ID查询用户 |
| POST /users | 新增用户 |
| PUT /users/{id} | 修改用户信息 |
| DELETE /users/{id} | 删除用户 |

### Articles 模块
| 接口 | 说明 |
|------|------|
| GET /articles | 查询文章列表（含分类ID） |
| GET /articles/{id} | 根据ID查询文章 |
| POST /articles | 新增文章（支持指定分类） |
| PUT /articles/{id} | 修改文章 |
| DELETE /articles/{id} | 删除文章 |

### Categories 模块
| 接口 | 说明 |
|------|------|
| GET /categories | 查询分类列表 |
| GET /categories/{id} | 根据ID查询分类 |
| POST /categories | 新增分类 |
| PUT /categories/{id} | 修改分类 |
| DELETE /categories/{id} | 删除分类 |

## 技术栈
- **Spring Boot** 3.5.16
- **Java** 21 (Eclipse Temurin)
- **Maven** 3.9.16
- **MyBatis-Plus** 3.5.17
- **MySQL** 8.0.19
- **Lombok**
- **Validation**

## 分支策略
- main — 稳定版本
- develop — 开发主线
- eature/* — 新功能开发（如 eature/tag、eature/login）
