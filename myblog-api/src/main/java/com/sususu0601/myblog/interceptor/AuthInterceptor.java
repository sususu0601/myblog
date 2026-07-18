package com.sususu0601.myblog.interceptor;

import com.sususu0601.myblog.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String path = request.getRequestURI();
        String method = request.getMethod();

        // Public: GET /articles, GET /categories
        if (method.equals("GET") && (path.startsWith("/articles") || path.startsWith("/categories"))) {
            return true;
        }
        // Public: POST /login, GET /hello
        if ((path.equals("/login") && method.equals("POST")) || path.equals("/hello")) {
            return true;
        }

        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"error\":\"\u672a\u767b\u5f55\"}");
            return false;
        }

        String token = authHeader.substring(7);
        if (!jwtUtil.validateToken(token)) {
            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"error\":\"Token\u65e0\u6548\u6216\u5df2\u8fc7\u671f\"}");
            return false;
        }
        return true;
    }
}
