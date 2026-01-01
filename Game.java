package vehicleProject;

import java.util.Scanner;

public class Game {
	
	
	{
		System.out.println("===========Game Has Started=======");
	}
	
	public Vehicle selectVehicle() {
		Scanner Sc = new Scanner(System.in);
		System.out.println("Press 1 for ===> Car");
		System.out.println("Press 2 for ===> Bus");
		System.out.println("Press 3 for ===> Bike");
		
		int choice = Sc.nextInt();
		
		if (choice==1){
			System.out.println("You have Selected Car");
			
			Car c = new Car();
			return c;
		}
		else if(choice==2) {
			System.out.println("You have selected Bus");
			Bus b = new Bus ();
			return b;
		}
		else if(choice==3) {
			System.out.println(" You have Selected Bike");
			Bike b = new Bike();
			return b;
		}
		else {
			System.out.println("Invalid Choice Entere ! pls Select form Valid Option ! ");
			return selectVehicle();
		}
	}

}
