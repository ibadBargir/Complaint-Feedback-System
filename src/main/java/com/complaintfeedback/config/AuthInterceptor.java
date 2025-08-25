package com.complaintfeedback.config;

import org.springframework.web.servlet.HandlerInterceptor;

import com.complaintfeedback.entity.User;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AuthInterceptor implements HandlerInterceptor {

	@Override
	 public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object h) throws Exception {
		    String uri = req.getRequestURI();
		    // public paths
		    if (uri.startsWith("/login") || uri.startsWith("/register") || uri.startsWith("/css") || uri.equals("/")) return true;
		    // protected paths start with /app
		    if (uri.startsWith("/app")) {
		      User u = (User) req.getSession().getAttribute("USER");
		      if (u==null) { res.sendRedirect("/login"); return false; }
		    }
		    return true;
		  }
		}