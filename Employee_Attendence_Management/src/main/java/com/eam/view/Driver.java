package com.eam.view;

import java.util.Scanner;
import com.eam.util.MyConfig;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.eam.entity.Attendence;
import com.eam.entity.Employee;
import com.eam.service.IEmployeeAttendenceService;

public class Driver {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext app = new AnnotationConfigApplicationContext(MyConfig.class);
		IEmployeeAttendenceService service = app.getBean(IEmployeeAttendenceService.class);
		Scanner scanner = (Scanner) app.getBean("scanner");

		while (true) {
			System.out.println("WELCOME TO EMPLOYEE ATTENDENCE MANAGEMENT");
			System.out.println("1.REGISTER\n2.LOGIN\n3.LOGOUT\n4.UPDATE\n5.DELETE\n6.EXIT");
			System.out.println("CHOOSE AN OPTION");
			int choice = scanner.nextInt();

			switch (choice) {
			case 1:
				Employee employee = app.getBean(Employee.class);
				service.registerEmployee(employee);
				break;

			case 2:
				Attendence attendence = app.getBean(Attendence.class);
				service.loginEmployee(attendence);
				break;

				/*
				 * for logout
				 * ask attendence id, fetch attendence using id and set logout time
				 * attendence.setLogoutTime(LocalDateTime.now());
				 * update attendence object
				 * service.logoutEmployee();
				 */
			case 3:
			    System.out.println("Enter Attendance ID to logout:");
			    long attId = scanner.nextLong();
			    service.logoutEmployee(attId);
			    break;

			case 6:
				System.out.println("THANK YOU...");
				System.exit(0);
				break;

			default:
				System.out.println("INVALID OPTION");
			}
		}
	}
}
