package sdm.designpattern.singleton;

//Singleton class for Database Connection
public class DataBaseConnection {

	// Step 1: Create a private static instance variable
	private static DataBaseConnection instance;

	// Step 2: Make the constructor private so no one can create it directly
	private DataBaseConnection() {

		System.out.println("Database connection established...");
	}

	// Step 3: Provide a public method to get the single instance
	public static DataBaseConnection getInstance() {
		if (instance == null) { // If no instance exists yet
			instance = new DataBaseConnection(); // Create it once
		}
		return instance; // Return the same instance every time
	}

	// Step 4: Example method to simulate a query
	public void executeQuery(String query) {
		System.out.println("Executing query :" + query);
	}
}
