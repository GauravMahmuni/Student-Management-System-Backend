package com.Student_Data.Contoller;

import java.util.Scanner;

import com.Student_Data.bean.Student;
import com.Student_Data.dao.Student_dao;

public class Student_controller {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		Student s=new Student();
		Scanner sc= new Scanner(System.in);
		Student_dao d=new Student_dao();
		
		System.out.println("----****----Student Management System----****----");
		System.out.println("	1.Register:     ");
		System.out.println("	2.Login:     ");
		System.out.println("	3.Update:     ");
		System.out.println("	4.Logout:     ");
		System.out.println("	5.Exit:     ");
	
		System.out.println("----****----Enter Your Choice----****----");
		int choice=sc.nextInt();
		
		//Regex
		String nameRegex = "^[A-Za-z]{2,30}$";
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z.-]+\\.[a-z]{2,6}$";
        String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
        String mobileRegex = "^[6-9]\\d{9}$";
		
		switch(choice) {
		case 1:
			System.out.println("----****----Insert Student Data---****----");
			System.out.println(" ");
			System.out.println("Inset Your Name: ");
			String name=sc.next();
			if(!name.matches(nameRegex)) {
				System.out.println("Enter valid Name");
				return;
			}
			s.setName(name);
			
			System.out.println("Enter Your Gender: ");
			String gender=sc.next();
			if(!gender.matches(nameRegex)) {
				System.out.println("Enter valid Gender");
				return;
				
			}
			s.setGender(gender);
			
			
			System.out.println("Enter Your Email: ");
			
			String email=sc.next();
			if(email.matches(emailRegex)) {
				s.setEmail(email);
			}
			
			else {
				System.out.println("ReEnter valid Email and This is last chance");
				String email2=sc.next();
				if(!email2.matches(emailRegex)) {
					System.out.println("Enter valid email");
					return;
				}
				s.setEmail(email2);
			}
			
		
			
			System.out.println("Enter password:");
			String password=sc.next();
			if(password.matches(passwordRegex)) {
				s.setPassword(password);
			}
			else {
				System.out.println("Enter Strong Password and this is last chance");
				String password2=sc.next();
				if(!password2.matches(passwordRegex)) {
					System.out.println("Enter Strong password");
					return;
				}
				s.setPassword(password2);
			}
			
			
			
			d.setdata(s);
			break;
		
		case 2:
			System.out.println("----****----Student Login---****----");
			System.out.println(" ");
			System.out.println("Enter Login Your Email: ");
		
			String email4=sc.next();
			if(email4.matches(emailRegex)) {
				s.setEmail(email4);
			}
			else {
				
				System.out.println("ReEnter valid Email and This is last chance");
				String email3=sc.next();
				if(email3.matches(emailRegex)) {
					s.setEmail(email3);
				}
				else {
					System.out.println("Your Email id is incorrect");
					return;
				}
				
			}
			
			System.out.println("Enter Login password:");
			String password3=sc.next();
			if(password3.matches(passwordRegex)) {
				s.setPassword(password3);
			}
			else {
				System.out.println("Login Password this is last chance");
				String password4=sc.next();
				if(password4.matches(passwordRegex)) {
					s.setPassword(password4);
				}
				else {
					System.out.println("Your Password Not matched");
					return;
				}
			}
			
			d.login(s);
			break;
			
		case 3:
			System.out.println("----****----Update Student Data---****----");
			System.out.println(" ");
			System.out.println("	1.Update Name:");
			System.out.println("	2.Update Email:");
			System.out.println("	3.Update Password");
			System.out.println(" ");
			System.out.println("Enter Your Choice");
			int choice2=sc.nextInt();
			switch(choice2) {
			case 1:

				System.out.println("Enter Your id:");
				int id=sc.nextInt();
				s.setId(id);
				System.out.println("Enter Your Password");
				String password4=sc.next();
				s.setPassword(password4);
				System.out.println("New Name Update:");
				String name2=sc.next();
				s.setName(name2);
				
				d.updatename(s);
				
				break;
			case 2:
				System.out.println("Enter Your id:");
				int id2=sc.nextInt();
				s.setId(id2);
				System.out.println("Enter Your Password");
				String password5=sc.next();
				s.setPassword(password5);
				System.out.println("New Email Update:");
				String email3=sc.next();
				s.setEmail(email3);
				
				d.update_email(s);
				break;
			
			case 3:
				System.out.println("Enter Your id:");
				int id3=sc.nextInt();
				s.setId(id3);
			
				System.out.println("New Password Update:");
				String password7=sc.next();
				s.setPassword(password7);
			
				d.update_password(s);
				break;
			}
			break;
		
		case 4:
			System.out.println("----****----Logout Student (delete all data)---****----");
			System.out.println("Enter Your id:");
			int id2=sc.nextInt();
			s.setId(id2);
			System.out.println("Enter Your Password");
			String password5=sc.next();
			s.setPassword(password5);
			
			d.deleteAccount(s);
			break;
		
		case 5:
			
			System.out.println("Exiting application...");

            // very important
			System.out.println("Resources closed successfully");
			System.exit(0);   
			break;
			
		default:
	        System.out.println("Invalid choice");
			
		}
	}
	catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
	}
	}

}
