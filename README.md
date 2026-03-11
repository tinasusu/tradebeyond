# TradeBeyond

這是一個使用 Spring Boot 2.7、Spring Data JPA、MySQL 與 Swagger 的 API 專案。

## 環境需求

- Java 11
- Maven
- MySQL 8.x

## 1. 建立資料庫

先登入 MySQL，建立專案要用的 database 與帳號。

```sql
CREATE DATABASE tradebeyond CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE USER 'app'@'localhost' IDENTIFIED BY 'app';
GRANT ALL PRIVILEGES ON tradebeyond.* TO 'app'@'localhost';
FLUSH PRIVILEGES;
```

如果你的 MySQL 已經有 `app` 帳號，可以只建立 database。

## 2. 檢查資料庫設定

專案預設連線設定在 [src/main/resources/application.properties](/Users/tina/IdeaProjects/tradebeyond/src/main/resources/application.properties)：

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/tradebeyond
spring.datasource.username=app
spring.datasource.password=app
```

如果你要改成自己的帳號密碼，可以直接修改檔案，或用環境變數覆蓋：

```bash
export SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/tradebeyond
export SPRING_DATASOURCE_USERNAME=app
export SPRING_DATASOURCE_PASSWORD=app
```

## 3. 啟動專案

在專案根目錄執行：

```bash
mvn spring-boot:run
```

如果你想先編譯再啟動：

```bash
mvn clean package
java -jar target/tradebeyond-0.0.1-SNAPSHOT.jar
```

## 4. 自動建表與測試資料

專案目前使用 Hibernate 自動建表：

```properties
spring.jpa.hibernate.ddl-auto=update
```

啟動後會依 entity 自動建立或更新 table。

另外，專案有一份初始化資料：

- [src/main/resources/data.sql](/Users/tina/IdeaProjects/tradebeyond/src/main/resources/data.sql)

這份檔案會插入測試資料到：

- `users`
- `product_category`
- `product`
- `orders`

`orders.order_id` 使用的格式是：

```text
ORD000001
```

如果你的舊資料表 `orders.order_id` 還是數字型別，請先執行：

- [src/main/resources/order-id-migration.sql](/Users/tina/IdeaProjects/tradebeyond/src/main/resources/order-id-migration.sql)

## 5. 使用 Swagger

專案啟動成功後，打開：

```text
http://localhost:8080/swagger-ui/index.html
```

如果你的環境導向的是舊入口，也可以試：

```text
http://localhost:8080/swagger-ui.html
```

OpenAPI JSON 文件位置：

```text
http://localhost:8080/v3/api-docs
```

## 6. 常用 API

### 建立訂單

`POST /api/order`

範例 request body：

```json
{
  "userId": 1,
  "productId": 1,
  "orderAmount": 2
}
```

### 修改訂單

`PATCH /api/order/{order_id}`

範例：

```text
/api/order/ORD000001
```

### 刪除訂單

`DELETE /api/order/{order_id}`

### 查詢某位使用者的訂單

`GET /api/order/user/{userId}`

範例：

```text
/api/order/user/1
```

## 7. 常見問題

### 問題：找不到 table

先確認目前使用的 database 是 `tradebeyond`：

```sql
USE tradebeyond;
SHOW TABLES;
```

### 問題：新增訂單時 `order_id` 報錯

先檢查 `orders.order_id` 型別：

```sql
USE tradebeyond;
DESCRIBE orders;
```

如果還是 `BIGINT` 或 `AUTO_INCREMENT`，代表舊 schema 沒轉過來，要先執行：

- [src/main/resources/order-id-migration.sql](/Users/tina/IdeaProjects/tradebeyond/src/main/resources/order-id-migration.sql)

### 問題：Swagger 看起來還是舊 API

重啟 Spring Boot 後重新整理 Swagger 頁面。
