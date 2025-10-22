package com.jxufe.travel.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 表单登录配置
            .formLogin(form -> form
                .loginPage("/backstage/admin_login")
                .usernameParameter("username")
                .passwordParameter("password")
                .loginProcessingUrl("/backstage/admin/login")
                .successForwardUrl("/backstage/index")
                .failureForwardUrl("/backstage/admin_fail"))

            // 授权配置
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/backstage/admin/login",
                    "/backstage/admin_fail",
                    "/backstage/admin_login",
                    "/backstage/product/upload",
                    "/error").permitAll()
                .requestMatchers(
                    "/backstage/css/**",
                    "/backstage/js/**",
                    "/upload/**",
                    "/frontdesk/**").permitAll()
                .requestMatchers("/backstage/**").authenticated())

            // 退出登录配置
            .logout(logout -> logout
                .logoutUrl("/backstage/admin/logout")
                .logoutSuccessUrl("/backstage/admin_login")
                .clearAuthentication(true)
                .invalidateHttpSession(true))

            // 异常处理
            .exceptionHandling(exceptions -> exceptions
                 .accessDeniedHandler(myAccessDeniedHandler()))

            // 关闭 CSRF
            .csrf(csrf -> csrf.disable())

            // 开启跨域
            .cors(cors -> cors.configurationSource(corsConfigurationSource()));  // 需要配合 CorsConfigurationSource Bean 使用

        return http.build();
    }

    // 跨域配置
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();

        // 配置跨域设置
        config.setAllowedOrigins(List.of("*"));  // 允许所有来源
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));  // 允许的HTTP方法
        config.setAllowedHeaders(List.of("*"));  // 允许所有请求头
        config.setExposedHeaders(List.of("Authorization", "Content-Disposition"));  // 暴露的响应头
        config.setAllowCredentials(false);  // 是否允许凭据（true时不能使用*）
        config.setMaxAge(3600L);  // 预检请求缓存时间（秒）

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);  // 应用到所有路径
        return source;
    }

    // 密码编码器
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 认证管理器
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    // 自定义访问拒绝处理器
    @Bean
    public AccessDeniedHandler myAccessDeniedHandler() {
        return new MyAccessDeniedHandler();
    }

}
