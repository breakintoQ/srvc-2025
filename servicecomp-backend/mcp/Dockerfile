# ---------- 直接运行阶段 ------------------------------------------------
FROM openjdk:17.0.2-jdk-slim
WORKDIR /app
# docker build -f mcp/Dockerfile . 的上下文是项目根目录
# 所以JAR包的路径是 mcp/target/mcp-*.jar
COPY mcp/target/mcp-*.jar /app/app.jar
ENTRYPOINT ["sh","-c","exec java $JAVA_OPTS -jar /app/app.jar"]