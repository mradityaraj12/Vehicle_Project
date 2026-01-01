package vehicleProject;

public class Driver {
	public static void main(String[] args) {
		Game  g = new Game();
		Vehicle v1 = g.selectVehicle();
		v1.drive();
	}

}
