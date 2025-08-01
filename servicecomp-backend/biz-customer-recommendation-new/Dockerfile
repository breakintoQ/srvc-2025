# ---------- 直接运行阶段 ------------------------------------------------
FROM openjdk:17.0.2-jdk-slim
WORKDIR /app
# docker build -f biz-customer-recommendation-new/Dockerfile . 的上下文是项目根目录
# 所以JAR包的路径是 biz-customer-recommendation-new/target/biz-customer-recommendation-new-*.jar
COPY biz-customer-recommendation-new/target/biz-customer-recommendation-new-*.jar /app/app.jar
ENTRYPOINT ["sh","-c","exec java $JAVA_OPTS -jar /app/app.jar"]