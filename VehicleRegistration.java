package com.exceptions;

import java.util.Scanner;

public class VehicleRegistration {
	static int customerAge;
	static String licenseNumber;
	static boolean isDriveTestQualified;
	static float amount;
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("Enter your Age: ");
			customerAge =sc.nextInt();
			if(customerAge<18) {
				throw new InvalidAgeForRegistratonException("Your Age is not Sufficient");	
			}
			
			System.out.println("Enter your License Number :");
			licenseNumber = sc.next();
			if(licenseNumber.length()< 8) {
				throw new InvalidLicenseNumberException("You have entered Invalid License Number");
				
			}
			
			System.out.println("have you Qualified the Driving Test: True / False");
			isDriveTestQualified = sc.nextBoolean();
			if(!isDriveTestQualified) {
				throw new DrivingTestNotQualifiedException("Driving Test need to be Qualified! Best of luck next time");
			}
				
			System.out.println("Enter Amount: ");
			amount = sc.nextFloat();
			if(amount<1500) {
				throw new InsufficientAmountException("Entered Insufficient Amount");
			}
			System.out.println("Successfully Registered");
		}
		catch(InvalidAgeForRegistratonException | InvalidLicenseNumberException |DrivingTestNotQualifiedException| InsufficientAmountException e) {
			System.out.println(e.getMessage());
		}
		
		
		
		finally {
			sc.close();
		}
		}

	}


