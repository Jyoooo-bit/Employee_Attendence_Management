package com.eam.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@Component
@Scope(value="prototype")
public class Attendence {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long attendenceId;
	@CreationTimestamp
	private LocalDateTime loginTime;
	private LocalDateTime logoutTime;
	public LocalDateTime getLoginTime() {
		return loginTime;
	}
	public long getAttendenceId() {
		return attendenceId;
	}
	public void setAttendenceId(long attendenceId) {
		this.attendenceId = attendenceId;
	}
	public void setLoginTime(LocalDateTime loginTime) {
		this.loginTime = loginTime;
	}
	public LocalDateTime getLogoutTime() {
		return logoutTime;
	}
	public void setLogoutTime(LocalDateTime logoutTime) {
		this.logoutTime = logoutTime;
	}
	

	
	

}
