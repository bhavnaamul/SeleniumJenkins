package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
	private static Properties properties;

	static {

		try {

			String env = System.getProperty("env");
			/*
			 * Now: if Maven profile not passed, framework defaults to QA.
			 */
			if (env == null || env.isEmpty()) {

				env = "qa";
			}

			System.out.println("Current Environment : " + env);

			// String filePath = "src/test/resources/config/" + env + ".properties";

//			FileInputStream fis = new FileInputStream(filePath);
//
			properties = new Properties();
//
//			properties.load(fis);

			InputStream input = ConfigManager.class.getClassLoader()
					.getResourceAsStream("config/" + env + ".properties");

			if (input == null) {

				throw new RuntimeException("Properties file not found");
			}

			properties.load(input);

		} catch (IOException e) {

			throw new RuntimeException("Failed to load properties file");
		}
	}

	public static String getProperty(String key) {

		return properties.getProperty(key);
	}

}
