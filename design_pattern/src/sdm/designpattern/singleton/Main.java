package sdm.designpattern.singleton;

public class Main {

	public static void main(String[] args) {
		// Get the first instance
		DataBaseConnection db1 = DataBaseConnection.getInstance();
		db1.executeQuery("SELECT * FROM EMPLOYEE");

		// Try to get another instance
		DataBaseConnection db2 = DataBaseConnection.getInstance();
		db2.executeQuery("SELECT * FROM STUDENT");

		// Both db1 and db2 point to the same object
		System.out.println(db1 == db2); // True
	}
}
