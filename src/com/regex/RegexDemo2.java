package com.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo2 {

	public static void main(String[] args) {
		
		// \d [0-9]
		// \D [^0-9]
		// \w [A-Za-z0-9_]
		// \W 
		// \s space \n tab
		// \S no white space
		Pattern p = Pattern.compile("");
		Matcher m = p.matcher("samirvithlani");
		System.out.println(m.matches());
	}
}
