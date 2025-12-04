環境
Java 21
MySQL 8.0.44
Node.js 24.11.1 (LTS)
Maven 3.x

資料庫
1. 執行 DB/DDL.sql      → 建立資料表
2. 執行 DB/DML.sql      → 新增測試資料



啟動後端
# 修改資料庫密碼（application.properties）
spring.datasource.password=Jeff1303

# 執行程式
mvn spring-boot:run

http://localhost:8080 執行

啟動前端

cd frontend
npm install
npm run dev

http://localhost:5173 執行


