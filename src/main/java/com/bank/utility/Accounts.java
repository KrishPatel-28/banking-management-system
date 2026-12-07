package com.bank.utility;

import java.security.SecureRandom;

public class Accounts {
	private static final SecureRandom RANDOM = new SecureRandom();

	public static String accountNumberGenerator() {
		return String.valueOf(RANDOM.nextLong(100_000_000_000_000L, 1_000_000_000_000_000L));
	}
}
