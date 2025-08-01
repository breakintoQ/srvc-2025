# ---------- 直接运行阶段 ------------------------------------------------
FROM openjdk:17.0.2-jdk-slim
WORKDIR /app
# docker build -f biz-customer-order-new/Dockerfile . 的上下文是项目根目录
# 所以JAR包的路径是 biz-customer-order-new/target/biz-customer-order-new-*.jar
COPY biz-customer-order-new/target/biz-customer-order-new-*.jar /app/app.jar
ENTRYPOINT ["sh","-c","exec java $JAVA_OPTS -jar /app/app.jar"]