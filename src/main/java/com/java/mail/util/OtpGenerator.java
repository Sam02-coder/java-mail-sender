package com.java.mail.util;

import java.security.SecureRandom;

public class OtpGenerator {

	private static final SecureRandom RANDOM = new SecureRandom();

	public static int generate() {
		return RANDOM.nextInt(900000) + 100000;
	}
}
