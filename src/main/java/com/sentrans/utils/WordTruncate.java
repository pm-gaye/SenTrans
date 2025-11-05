package com.sentrans.utils;

public class WordTruncate {
	public static String truncate (String word, int start, int end) {
		 return word.substring(start, end) + "...";
	}
}
