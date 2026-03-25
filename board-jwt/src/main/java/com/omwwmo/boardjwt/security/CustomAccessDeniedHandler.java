package com.omwwmo.boardjwt.security;

import java.io.IOException;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CustomAccessDeniedHandler implements AccessDeniedHandler {

	@Override
	public void handle(HttpServletRequest request, HttpServletResponse response,
			AccessDeniedException accessDeniedException) throws IOException, ServletException {
		// TODO Auto-generated method stub
		response.sendRedirect("/sign-api/exception");
	}
	// 인증이 완료되었으나 해당 엔드포인트에 접근할 권한이 없다면, 403 Forbidden 오류가 발생
	// 이 때, 스프링 시큐리티는 기본적으로 스프링의 기본 오류 페이지를 응답
	// 이를 커스텀하기 위해서는 AccessDeniedHandler 인터페이스를 구현
	
	
}
