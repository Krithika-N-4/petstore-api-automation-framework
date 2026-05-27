package com.parameters;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonUtil {
	public static String readJsonFile(String filePath) {
		try {
			return new String(Files.readAllBytes(Paths.get(filePath)));
		}
		catch (IOException ioe){
			throw new RuntimeException("Failed to read JSON file: " + filePath, ioe);
		}
	}
}
