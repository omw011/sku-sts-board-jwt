package com.omwwmo.boardjwt.security;

import java.io.IOException;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {

	@Override
	public void commence(HttpServletRequest request, HttpServletResponse response,
			AuthenticationException authException) throws IOException, ServletException {
		// TODO Auto-generated method stub
		response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
	}
	// 인증이 안된 익명의 사용자가 인증이 필요한 엔드포인트로 접근하게 된다면 Spring Security의
	// 기본 설정으로는 HttpStatus 401과 함께 스프링의 기본 오류페이지를 보여줌
	// 이 때, 특정 페이지를 보여준다거나, 특정 로직 수행 후 JSON데이터로 응답해야 하는 경우에 구현
	
	
}
