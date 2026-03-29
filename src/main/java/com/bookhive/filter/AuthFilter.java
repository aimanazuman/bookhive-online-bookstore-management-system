package com.bookhive.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * AuthFilter - Servlet filter that protects pages from unauthorized access.
 * Allows access to login, register, and static resources without authentication.
 * All other pages require a valid session.
 */
@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        String path = request.getServletPath();

        // Allow access to public pages and resources
        boolean isPublicPage = path.equals("/login") || path.equals("/register")
                || path.startsWith("/css") || path.startsWith("/js")
                || path.startsWith("/images");

        if (isPublicPage) {
            chain.doFilter(request, response);
            return;
        }

        // Check for valid session
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // Check admin-only pages
        String role = (String) session.getAttribute("role");
        boolean isAdminPage = path.equals("/users");

        if (isAdminPage && !"ADMIN".equals(role)) {
            response.sendRedirect(request.getContextPath() + "/dashboard");
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void init(FilterConfig filterConfig) {}

    @Override
    public void destroy() {}
}
