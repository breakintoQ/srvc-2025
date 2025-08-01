# 云原生实践-订餐管理系统
成员：
1. 2022110553-杨昊岩
2. 2022111199-窦悦心
3. 2022111601-洪梓淇

指导教师： 郭勇

## 主要组件
1. 利用 Nacos 作为注册中心
2. Springboot-Gateway 做服务网关
3. OpenFeign 实现服务间调用与负载均衡
4. Sentinel 实现 Gateway 级别流量监控与熔断
5. K8s 组件实现部署
6. Jenkins 实现 CICD
7. Docker 推送阿里云镜像仓库

## 主要模块
1. biz-auth-new 实现登录注册
2. biz-customer-comment-new 实现用户评价
3. biz-customer-order-new 实现订单及用户相关信息
4. biz-customer-recommendation-new 实现菜单推荐
5. consumer 实现 FeignClient
6. gateway-new 实现网关及路由
7. common 为公共配置项
8. biz 测试业务调用
9. hello-nacos 测试注册中心

## 环境
JDK 17版本， Maven 3.6.3