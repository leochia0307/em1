package com.leoh.em1.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MyMvcConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // 瀏覽器輸入 / 或 /index.html 會直接開登入頁面
        registry.addViewController("/").setViewName("index");
        registry.addViewController("/index.html").setViewName("index");

        // 404 自訂映射
        registry.addViewController("/error404").setViewName("404");
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginHandlerInterceptor())
                .addPathPatterns("/**") // 攔截所有請求
                .excludePathPatterns(  // 放行以下名單
                        "/",
                        "/index.html",
                        "/user/login",
                        "/css/**",
                        "/js/**",
                        "/img/**",
                        "/error",
                        "/error404",
                        "/api/v1/**" // 🟢 關鍵：放行所有 RESTful API，讓 api-test.http 可以直接訪問！
                );
    }
}
