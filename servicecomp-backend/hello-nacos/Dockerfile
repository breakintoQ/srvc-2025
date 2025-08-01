# ---------- 直接运行阶段 ------------------------------------------------
FROM openjdk:17.0.2-jdk-slim
WORKDIR /app
# docker build -f hello-nacos/Dockerfile . 的上下文是项目根目录
# 所以JAR包的路径是 hello-nacos/target/hello-nacos-*.jar
COPY hello-nacos/target/hello-nacos-*.jar /app/app.jar
ENTRYPOINT ["sh","-c","exec java $JAVA_OPTS -jar /app/app.jar"]