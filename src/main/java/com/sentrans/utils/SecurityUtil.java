package com.sentrans.utils;

import org.mindrot.jbcrypt.BCrypt;

public class SecurityUtil {
	
	public static String HashPassword(String userTypedPassword) {
		return BCrypt.hashpw(userTypedPassword, BCrypt.gensalt());
	}
	
	public static boolean isPasswordConform(String inputPassword, String hashedPasswordFromDb) {
	    return BCrypt.checkpw(inputPassword, hashedPasswordFromDb);
	}

}
