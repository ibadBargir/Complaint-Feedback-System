package com.complaintfeedback.config;

import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

public class WebConfig implements WebMvcConfigurer  {

	 @Override
	 public void addInterceptors(InterceptorRegistry reg){
		    reg.addInterceptor(new AuthInterceptor()).addPathPatterns("/app/**");
		  }
		  @Override 
		  public void addViewControllers(ViewControllerRegistry r){
		    r.addViewController("/").setViewName("index");
		  }
		}