package com.nt.entity;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Component
@Data
public class Customer {
	private int eno;
	private String enmae;
	private long mob;
	
	public Customer(int eno, String enmae, long mob) {
		super();
		this.eno = eno;
		this.enmae = enmae;
		this.mob = mob;
	}
	public int getEno() {
		return eno;
	}
	public void setEno(int eno) {
		this.eno = eno;
	}
	public String getEnmae() {
		return enmae;
	}
	public void setEnmae(String enmae) {
		this.enmae = enmae;
	}
	public long getMob() {
		return mob;
	}
	public void setMob(long mob) {
		this.mob = mob;
	}
	@Override
	public String toString() {
		return "Customer [eno=" + eno + ", enmae=" + enmae + ", mob=" + mob + "]";
	}
	
	
}
