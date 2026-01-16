package sdm.designpattern.singleton;

public class DataBaseConnectionWithVolatile {

	private static volatile DataBaseConnectionWithVolatile instance;

	private DataBaseConnectionWithVolatile() {
		System.out.println("Connection established...");
	}

	public static DataBaseConnectionWithVolatile getInstance() {
		if (instance == null) {
			synchronized (DataBaseConnectionWithVolatile.class) {
				if (instance == null) {
					instance = new DataBaseConnectionWithVolatile();
				}
			}

		}
		return instance;
	}
}
