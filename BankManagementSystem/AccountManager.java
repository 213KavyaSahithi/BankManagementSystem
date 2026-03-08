package BankManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AccountManager {
	Connection con;
	Scanner input;
	public AccountManager(Connection con,Scanner input) {
		this.con=con;
		this.input=input;
	}
	public void debit(long acc_num) {
		System.out.println("Enter amount to be debited:");
		double amount=input.nextDouble();
		input.nextLine();
		System.out.println("Enter Security Pin:");
		String pin=input.nextLine();
		String query="select * from account_details where acc_num=? and pin=?";
		try {
			con.setAutoCommit(false);
			PreparedStatement pstmt=con.prepareStatement(query);
			pstmt.setLong(1, acc_num);
			pstmt.setString(2, pin);
			ResultSet rs=pstmt.executeQuery();
			if(rs.next()) {
				double bal=rs.getDouble("balance");
				if(bal<amount) {
					System.out.println("Insufficient Balance!");
				}else {
					String query1="UPDATE account_details SET balance=balance-? where acc_num=? and pin=?";
					PreparedStatement pstmt1=con.prepareStatement(query1);
					pstmt1.setDouble(1, amount);
					pstmt1.setLong(2,acc_num);
					pstmt1.setString(3, pin);
					int rows=pstmt1.executeUpdate();
					if(rows>0) {
						con.commit();
						System.out.println("Successfully debited from your account");
					}else {
						con.rollback();
						System.out.println("WithDrawal Failed!");
					}
				}
			}else {
				System.out.println("Invalid Pin");
			}
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
	}
	public void credit(long acc_num) {
		System.out.println("Enter amount to be credited:");
		double amount=input.nextDouble();
		input.nextLine();
		System.out.println("Enter Security Pin:");
		String pin=input.nextLine();
		String query="select * from account_details where acc_num=? and pin=?";
		try {
			con.setAutoCommit(false);
			PreparedStatement pstmt=con.prepareStatement(query);
			pstmt.setLong(1, acc_num);
			pstmt.setString(2, pin);
			ResultSet rs=pstmt.executeQuery();
			if(rs.next()) {
				String query1="UPDATE account_details SET balance=balance+? where acc_num=? and pin=?";
				PreparedStatement pstmt1=con.prepareStatement(query1);
				pstmt1.setDouble(1, amount);
				pstmt1.setLong(2, acc_num);
				pstmt1.setString(3, pin);
				int rows=pstmt1.executeUpdate();
				if(rows>0) {
					con.commit();
					System.out.println("Successfully credited to your account");
				}else {
					con.rollback();
					System.out.println("Deposit Failed!");
				}
			}else {
				System.out.println("Invalid Pin!");
			}
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
	}
	public void transferMoney(long acc_num) {
		System.out.println("Enter amount to be transferred:");
		double amount=input.nextDouble();
		System.out.println("Enter the account number to which amount to be tranferred:");
		long acc_num1=input.nextLong();
		input.nextLine();
		System.out.println("Enter Security Pin:");
		String pin=input.nextLine();
		String query="select * from account_details where acc_num=? and pin=?";
		try {
			con.setAutoCommit(false);
			PreparedStatement stmt=con.prepareStatement(query);
			stmt.setLong(1, acc_num);
			stmt.setString(2,pin);
			ResultSet rs=stmt.executeQuery();
			if(rs.next()) {
				double bal=rs.getDouble("balance");
				if(bal<amount) {
					System.out.println("Insufficient Balance!");
				}else {
					String withDrawlQuery="UPDATE account_details SET balance=balance-? where acc_num=? and pin=?";
					String depositQuery="UPDATE account_details SET balance=balance+? where acc_num=?";
					PreparedStatement withDrawlStmt=con.prepareStatement(withDrawlQuery);
					PreparedStatement depositStmt=con.prepareStatement(depositQuery);
					withDrawlStmt.setDouble(1, amount);
					withDrawlStmt.setLong(2, acc_num);
					withDrawlStmt.setString(3,pin);
					depositStmt.setDouble(1,amount);
					depositStmt.setLong(2,acc_num1);
					int rows1=withDrawlStmt.executeUpdate();
					int rows2=depositStmt.executeUpdate();
					if(rows1>0 && rows2>0) {
						con.commit();
						System.out.println("Amount transferred successfully!");
					}else {
						con.rollback();
						System.out.println("Tranfer Failed!");
					}
				}
			}else {
				System.out.println("Invalid Pin!");
			}
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
	}
	public void checkBalance(long acc_num) {
		System.out.println("Enter Security Pin:");
		input.nextLine();
		String pin=input.nextLine();
		String query="select * from account_details where acc_num=? and pin=?";
		try {
			PreparedStatement pstmt=con.prepareStatement(query);
			pstmt.setLong(1, acc_num);
			pstmt.setString(2, pin);
			ResultSet rs=pstmt.executeQuery();
			if(rs.next()) {
				System.out.println("Balance Fetched Successfully!");
				System.out.println("Available Balance: "+rs.getDouble("balance"));
			}else {
				System.out.println("Failed to fetch balance from your account!");
			}
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
	}
}
