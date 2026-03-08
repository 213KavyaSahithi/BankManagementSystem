package BankManagementSystem;

import java.sql.*;
import java.util.*;
public class BankApp {
	public static void main(String args[]) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded successfully!");
		}catch(ClassNotFoundException e) {
			System.out.println(e.getMessage());
		}
		String url="jdbc:mysql://localhost:3306/bank_db";
		String userName="root";
		String password="XXXX";
		Scanner input=new Scanner(System.in);
		try {
			Connection con=DriverManager.getConnection(url,userName,password);
			Account acc=new Account(con,input);
			AccountManager accMan=new AccountManager(con,input);
			User user=new User(con,input);
			long acc_num;
			System.out.println("---WELCOME TO BANK MANAGEMENT SYSTEM---");
			while(true) {
				System.out.println();
				System.out.println("1. Register");
				System.out.println("2. Login");
				System.out.println("3. Exit");
				System.out.println("Enter your choice:");
				int choice=input.nextInt();
				switch(choice) {
				case 1:
					user.register();
					break;
				case 2:
					System.out.println("Enter email_ID to login:");
					input.nextLine();
					String mail=input.nextLine();
					if(user.userExists(mail)) {
						System.out.println("User Logged In");
						boolean loggedIn=true;
						if(!acc.accountExists(mail)) {
							System.out.println("1. Open Account");
							System.out.println("2. Exit");
							System.out.println("Enter your choice:");
							int choice2=input.nextInt();
							switch(choice2) {
							case 1:
								acc_num=acc.openAccount(mail);
								System.out.println("Your Account number:"+acc_num);
								break;
							case 2:
								exitSystem(con);
								return;
							default:
								System.out.println("Invalid Choice");
								break;
							}
						}
						acc_num=acc.getAccountNumber(mail);
						while(loggedIn) {
							System.out.println();
							System.out.println("1. Debit");
							System.out.println("2. Credit");
							System.out.println("3. Transfer Money");
							System.out.println("4. Check Balance");
							System.out.println("5. LogOut");
							System.out.println("Enter your choice:");
							int choice1=input.nextInt();
							switch(choice1) {
							case 1:
								accMan.debit(acc_num);
								break;
							case 2:
								accMan.credit(acc_num);
								break;
							case 3:
								accMan.transferMoney(acc_num);
								break;
							case 4:
								accMan.checkBalance(acc_num);
								break;
							case 5:
								System.out.print("Logging Out");
								try {
									for(int i=0;i<3;i++) {
										Thread.sleep(500);
										System.out.print(".");
									}
									System.out.println("\nLogged Out Successfully!");
								}catch(InterruptedException e) {
									System.out.println(e.getMessage());
								}
								loggedIn=false;
								break;
							default:
								System.out.println("Invalid Choice.");
								break;
							}
						}
					}else {
						System.out.println("User with this email Id doesnot exist.");
					}
					break;
				case 3:
					exitSystem(con);
					return;
				default:
					System.out.println("Invalid Choice. Enter a valid choice");
					break;
				}
			}
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
	}
	public static void exitSystem(Connection con) {
		try {
			con.close();
			System.out.print("Exiting");
			try {
				for(int i=0;i<5;i++) {
					Thread.sleep(1000);
					System.out.print(".");
				}
			}catch(InterruptedException e) {
				System.out.println(e.getMessage());
			}
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
		System.out.println("\nThankYou for using Bank Management System");
	}
}

