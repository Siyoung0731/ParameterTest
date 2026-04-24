package com.green.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.green.vo.DataVo;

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
	// @RequestParam Map<key, value> map : 모든 파라미터들을 자동으로 키-값 쌍으로 묶어서 map 에 담음
	public String temp2(@RequestParam Map<String, String> map) { 
		System.out.println("map=" + map); //map={a=hello, b=123}
		String a = map.get("a"); // 키 반환
		int b =Integer.parseInt(map.get("b")); // 값 반환
		
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 1));		
		return "none";
	}
	// /temp3?a=hello&b=123
	// 요즘 springboot 가 인자를 처리하는 방식
	@RequestMapping("/temp3")
	public String temp3(
			// a 는 String type 의 x, b 는 int type 의 y 
			@RequestParam("a") String x, @RequestParam("b") int y) { 
		System.out.println("a=" + x);
		System.out.println("b=" + (y + 6));
		return "none";
	}
	// /temp4?a=hello&b=123
	// DTO 방식
	@RequestMapping("/temp4")
	public String temp4(DataVo vo) {
		String a = vo.getA();
		int b = vo.getB();
		
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 5));
		return "none";
	}
//----------------------------------------------------------------------------------
	// 넘겨 받은 값을 처리해서 JSP 에 넘기는 방법 Model 을 사용
	// /temp5?a=hello&b=123
	// JSP 에 넘겨줄 데이터를 Model class 에 담아서 전달 -> JSP ${}
	@RequestMapping("/temp5")
	public String temp5(String a, int b, String c,Model model) {
		System.out.println("a=" + a);
		System.out.println("b=" + (b * 3));
		System.out.println("c=" + c);
		
		model.addAttribute("a", a);
		model.addAttribute("b", (b*3));
		model.addAttribute("c", "이것도 넘어가나?");
		return "reqdata";
	}
	// /temp6?a=hello&b=123
	// 전달 : DataVo vo , 받음 : Model model
	@RequestMapping("/temp6")
	public String temp6(DataVo vo, Model model) {
		String a = vo.getA();
		int b = vo.getB();
		String c = "안녕하세요";
		
		System.out.println("a=" + a);
		System.out.println("b=" + b);
		System.out.println("c=" + c);
		
		model.addAttribute("a", a);
		model.addAttribute("b", b);
		model.addAttribute("c", c);
		return "reqdata";
	}
	@RequestMapping("/temp7")
	public String temp7(
			// vo 를 attrName 이라는 모델에 담음
			@ModelAttribute("attrName") DataVo vo, 
			Model model
			) {
		System.out.println("a=" + vo.getA());
		System.out.println("b=" + vo.getB());
		
		model.addAttribute("a", vo.getA());
		model.addAttribute("b", vo.getB());
		
		return "noneModel";
	}
//----------------------------------------------------------------------------------
	// Path Variable : 경로에 데이터를 포함시키는 방법
	// URL 경로에 포함된 변수 값을 추출하여 메서드 파라미터로 바인딩
	// /temp8/hello/123 a = hello b = 123
	// 주의!!!!!! @PathVariable 생략하면 Error
	@RequestMapping("/temp8/{a}/{b}")
	public String temp8 (
		@PathVariable("a") String a,
		@PathVariable("b") int b
			) {
		System.out.println("a=" + a);
		System.out.println("b=" + (b * 0.001));
		
		return "none";
	}
	// @PathVariable 생략 가능
	// /temp9/hello/123
	@RequestMapping("/temp9/{a}/{b}")
	public String temp9 (DataVo vo) {
		
		System.out.println("a=" + vo.getA());
		System.out.println("b=" + vo.getB());
		return "none";
	}
	// /temp10/hello/123
	@RequestMapping("/temp10/{a}/{b}")
	public String temp10 (
			@ModelAttribute("vo") DataVo vo
			) {
		System.out.println("a=" + vo.getA());
		System.out.println("b=" + vo.getB());
		
		return "noneModel";
	}
	@RequestMapping("temp11/{tempid}") 
	public String temp11(
			@PathVariable("tempid") String tempid
			) {
		System.out.println("tempid=" + tempid);
		return "none";
		
	}
}










