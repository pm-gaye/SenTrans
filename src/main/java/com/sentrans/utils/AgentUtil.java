package com.sentrans.utils;

public final class AgentUtil {
	
	private AgentUtil() {}
	
	public static String generateMatricule(String roleCode, int id) {
	    if (id < 1000) {
	        return String.format("%s-%03d", roleCode, id); 
	    } else {
	        return String.format("%s-%d", roleCode, id);  
	    }
	}
}
