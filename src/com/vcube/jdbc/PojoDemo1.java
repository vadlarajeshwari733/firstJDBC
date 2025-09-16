package com.vcube.jdbc;

public class PojoDemo1 {
	private int pid;
	private String pname;
	private int price;

	public PojoDemo1() {

	}

	public PojoDemo1(int pid, String pname, int price) {
		this.pid = pid;
		this.pname = pname;
		this.price = price;

	}

	public PojoDemo1(String pname, int price) {
		this.pid = pid;
		this.pname = pname;
		this.price = price;

	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return pid + pname + price;

	}

}
