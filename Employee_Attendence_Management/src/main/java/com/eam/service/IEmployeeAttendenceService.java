package com.eam.service;

import com.eam.entity.Attendence;
import com.eam.entity.Employee;

public interface IEmployeeAttendenceService {
	public void registerEmployee(Employee employee);
	public void loginEmployee(Attendence attendence);
	public void logoutEmployee(long attendenceId);
	void updateEmployee();
	void deleteEmployee();



}
