package com.health.interceptor;

import com.health.utils.JwtUtil;
import com.health.utils.Result;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // OPTIONS 请求直接放行
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String token = request.getHeader("token");
        if (token == null || token.isEmpty()) {
            token = request.getParameter("token");
        }

        if (token == null || token.isEmpty()) {
            writeError(response, "请先登录");
            return false;
        }

        try {
            JwtUtil.verifyToken(token);
            return true;
        } catch (Exception e) {
            writeError(response, "登录已过期，请重新登录");
            return false;
        }
    }

    private void writeError(HttpServletResponse response, String msg) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(401);
        // 手动拼接 JSON，避免依赖 fastjson
        Result result = Result.error(401, msg);
        String json = "{\"code\":" + result.getCode() + ",\"msg\":\"" + msg + "\",\"data\":null}";
        response.getWriter().write(json);
    }
}
