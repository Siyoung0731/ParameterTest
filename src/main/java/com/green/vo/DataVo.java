package com.green.vo;

public class DataVo {
	//Field
	private String a;
	private int b;
	
	//Constructor	
	public DataVo() { }
	public DataVo(String a, int b) {
		this.a = a;
		this.b = b;
	}
	
	//Getter/Setter
	public String getA() {
		return a;
	}
	public void setA(String a) {
		this.a = a;
	}
	public int getB() {
		return b;
	}
	public void setB(int b) {
		this.b = b;
	}
	
	//Override
	@Override
	public String toString() {
		return "DataVo [a=" + a + ", b=" + b + "]";
	}
}
