package com.serviceImple;

import java.util.Scanner;

import com.model.Vehicle;
import com.service.Parking;

public class ParkingAllotImple implements Parking {
	
	Scanner sc=new Scanner(System.in);
	Vehicle vehicle=new Vehicle();
	private Vehicle[] parkingSpaces=new Vehicle[5];
	private int count=0;

	@Override
	public void addVehicle() {

		
		Vehicle vehicle = new Vehicle();
		System.out.println("Enter Your Vehicle No : ");
		vehicle.setVehicleNo(sc.next());
		System.out.println("Enter Your Vehicle Owner Name : ");
		vehicle.setOwnerName(sc.next());
		System.out.println("Enter Your Vehicle Type : ");
		vehicle.setVehicleType(sc.next());
		parkingSpaces[count]=vehicle;
		count++;

	}

	@Override
	public void displayVehicle() {
		for(Vehicle s :parkingSpaces)
		{
			if(s != null)
			{
				System.out.println(s);
			}
			
		}
		
	}

	@Override
	public void searchVehicle() {
		

			System.out.println("Enter Vehicle need to search:");
			String vn=sc.next();
			for(Vehicle vehicle:parkingSpaces)
			{
				if(vehicle != null && vehicle.getVehicleNo().equals(vn))
				{
					System.out.println(vehicle);
				}
			}
	}

	@Override
	public void countVehicleByType() {
		System.out.println("Enter Vehicle Type: ");
		String countType=sc.next();
		int cnt=0;
		for(Vehicle vehicle:parkingSpaces)
		{
			
			if(vehicle!=null && vehicle.getVehicleType().equals(countType))
			{
				System.out.println(vehicle);
				cnt++;
			}
		}
		System.out.println(cnt);
		
	}

	



	

	

}
