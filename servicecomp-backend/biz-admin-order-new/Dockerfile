# ---------- 直接运行阶段 ------------------------------------------------
FROM openjdk:17.0.2-jdk-slim
WORKDIR /app
# docker build -f biz-admin-order-new/Dockerfile . 的上下文是项目根目录
# 所以JAR包的路径是 biz-admin-order-new/target/biz-admin-order-new-*.jar
COPY biz-admin-order-new/target/biz-admin-order-new-*.jar /app/app.jar
ENTRYPOINT ["sh","-c","exec java $JAVA_OPTS -jar /app/app.jar"]