package com.controller;
import java.util.Scanner;
import com.serviceImple.ParkingAllotImple;
import com.service.Parking;

public class InputHelper {
		public static void main(String[] args) {
			
			Parking parking=new ParkingAllotImple();
			Scanner sc=new Scanner(System.in);
			boolean flag=true;
			
			while(flag)
			{
				System.out.println(" ________________________________");
				System.out.println("|  Parking Lot Management System |");
				System.out.println("|________________________________|");
				System.out.println("|1.Add Vehicle.                  |");
				System.out.println("|2.Display All Vehicle.          |");
				System.out.println("|3.Search Vehicle by Number.     |");
				System.out.println("|4.Count Vehicle by Types.       |");
				System.out.println("|5.Exit.                          |");
				System.out.println("|________________________________|");
			
			System.out.println("Enter your choice between 1 to 5");
			int choice=sc.nextInt();
			switch(choice)
			{
			case 1:
				parking.addVehicle();
				break;
			case 2:
				parking.displayVehicle();
				break;
			case 3:
				parking.searchVehicle();
				break;
			case 4:
				parking.countVehicleByType();
				break;
			case 5:
				flag=false;
				break;
			default:
				System.out.println("Invalid choice...");
				break;
				
			}
			
				
			
		}
			//System.out.println();

		}
	}




//public static void main(String[] args) {
//ParkingAllotImple parking=new ParkingAllotImple();
//parking.addVehicle();
//parking.addVehicle();
//parking.addVehicle();
//parking.displayVehicle();
//parking.searchVehicle();
//parking.countVehicleByType();
//}



