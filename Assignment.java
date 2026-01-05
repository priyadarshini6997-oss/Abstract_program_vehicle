package rev.num;

import java.util.Scanner;

abstract class Vehicle{
	abstract double calculateMileage(double distance,double fuel);
	void startEngine() {
		System.out.println("Engine started");
	}
}

class Car extends Vehicle{
	double calculateMileage(double distance,double fuel)
	{
		return distance/fuel;
	}
	
}

class Bike extends Vehicle{
	double calculateMileage(double distance,double fuel)
	{
		return distance/fuel;
	}
	
}

public class Assignment {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the distance travelled by car (km): ");
		double cd = sc.nextDouble();
		
		System.out.println("Enter the fuel consumed by the car (liters): ");
		double cf = sc.nextDouble();
		
		System.out.println("Enter the distance travelled by bike (km): ");
		double bd = sc.nextDouble();
		
		System.out.println("Enter the fuel consumed by bike (liters): ");
		double bf = sc.nextDouble();
		
		Vehicle car = new Car();
		Vehicle bike = new Bike();
		
		car.startEngine();
		System.out.println("Car Mileage: "+car.calculateMileage(cd,cf)+" km/l");
		
		bike.startEngine();
		System.out.println("Bike Mileage: "+bike.calculateMileage(bd,bf)+" km/l");

	}

}
