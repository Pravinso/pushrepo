package com.example.demo.dto;

public class TrainerDto {
	private int id;
	private String name;
	private int exp;
	private long Mbno;
	public long getMbno() {
		return Mbno;
	}
	public void setMbno(long mbno) {
		Mbno = mbno;
	}
	private String subject;
	
	public int getId() {
		return id;
	}
	public int getExp() {
		return exp;
	}
	public void setExp(int exp) {
		this.exp = exp;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	
	

}
