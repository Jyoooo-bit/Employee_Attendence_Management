package com.eam.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eam.dao.AttendenceDao;
import com.eam.dao.EmployeeDao;
import com.eam.entity.Attendence;
import com.eam.entity.Employee;
@Service
public  class EmployeeAttendeceServiceImplementation implements IEmployeeAttendenceService {
	@Autowired
	Scanner scanner;
	@Autowired
	EmployeeDao employeeDao;
	@Autowired
	AttendenceDao attendenceDao;

	public  void registerEmployee(Employee employee) {
		System.out.println("Enter name");
		String name=scanner.next();
		System.out.println("Enter email");
		String email=scanner.next();
		System.out.println("Enter Password");
		String password=scanner.next();
		employee.setEmail(email);
		employee.setName(name);
		employee.setPassword(password);
		employeeDao.saveEmployee(employee);
		
		
	}

	public void loginEmployee(Attendence attendence) {
		System.out.println("Enter EMp id");
		long empid=scanner.nextLong();
		attendenceDao.saveAttendence(attendence);
		Employee employee=employeeDao.findEmployeeId(empid);
		List<Attendence>listattendences=employee.getAttendences();
		if(listattendences==null) {
			listattendences=new ArrayList<Attendence>();
		}
		listattendences.add(attendence);
		employeeDao.updateEmployee(employee);
		}

	public void logoutEmployee(long attendenceId) {
	    Attendence attendence = attendenceDao.getAttendenceById((int) attendenceId);
	    if (attendence != null) {
	        attendence.setLogoutTime(LocalDateTime.now());
	        attendenceDao.updateAttendance(attendence);
	        System.out.println("Logout time updated successfully!");
	    } else {
	        System.out.println("Invalid attendance ID!");
	    }
	}
	@Override
	public void updateEmployee() {
	    System.out.println("Enter Employee ID to update:");
	    long id = scanner.nextLong();
	    Employee employee = employeeDao.findEmployeeId(id);
	    if (employee != null) {
	        System.out.println("Enter new name:");
	        employee.setName(scanner.next());
	        employeeDao.updateEmployee(employee);
	        System.out.println("Updated successfully!");
	    } else {
	        System.out.println("Employee not found!");
	    }
	}

	@Override
	public void deleteEmployee() {
	    System.out.println("Enter Employee ID to delete:");
	    long id = scanner.nextLong();
	    if (employeeDao.deleteEmployee((int) id))
	        System.out.println("Deleted successfully!");
	    else
	        System.out.println("Employee not found!");
	}


		
}

