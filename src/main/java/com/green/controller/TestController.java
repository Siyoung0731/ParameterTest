package com.green.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class TestController {
	//http://localhost:8080
	@RequestMapping("/")
	public String home() {
		System.out.println("Home");
		return "home";
	}
	//a=hello	&	b=123
	//http://localhost:8080/temp
	@RequestMapping("/temp")
	public String temp(String a, int b) {
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		// file 명이 없으면 500, none 이면 404
		return "none"; // none jsp 가 없음 404
	}
	// /temp1?a=hello&b=123
	//1. GetParameter 방식
	@RequestMapping("/temp1")
	// HttpServletRequest : 클라이언트가 서버로 보내는 모든 요청 정보가 담겨 있는 객체
	// HttpServletResponse : 서버가 요청을 처리한 후, 클라이언트에게 다시 돌려보내는 모든 응답 정보를 세팅하는 객체
	public String temp1(HttpServletRequest request,
			HttpServletResponse response) {
		String in_a = request.getParameter("a"); //hello
		String in_b = request.getParameter("b"); //123
		
		String a = in_a;
		int b = Integer.parseInt(in_b);
		
		System.out.println("a= " + a);
		System.out.println("b= " + (b + 7));
		return "";
	}
	// /temp2?a=hello&b=123
	//2. Map<> map
	@RequestMapping("/temp2")
	// @RequestParam Map<key, value> map : 모든 파라미터들을 키-값 쌍으로 묶어서 map 에 담음
	public String temp2(@RequestParam Map<String, String> map) { 
		System.out.println("map=" + map); //map={a=hello, b=123}
		String a = map.get("a"); // 키 반환
		int b =Integer.parseInt(map.get("b")); // 값 반환
		
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));		
		return "none";
	}
	// /temp3?a=hello&b=123
	//3. 
	@RequestMapping("/temp3")
	public String temp3(
			// a 는 String type 의 x, b 는 int type 의 y 
			@RequestParam("a") String x, @RequestParam("b") int y) { 
		System.out.println("a=" + x);
		System.out.println("b=" + (y + 3));
		return "none";
	}
	// /temp4?a=hello&b=123
	@RequestMapping("/temp4")
	public String temp4() {
		return "";
	}
}
