package com.EhospitalApp.util;

import java.nio.charset.StandardCharsets;

import org.springframework.core.io.ClassPathResource;

import io.jsonwebtoken.io.IOException;

public class SqlFileReader {

	public static String loadSql(String filePath) throws IOException, java.io.IOException {
		return new String(new ClassPathResource(filePath).getInputStream().readAllBytes(), StandardCharsets.UTF_8);
	}

}
