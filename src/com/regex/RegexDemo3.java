package com.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo3 {

	public static void main(String[] args) {
		
		//Pattern p = Pattern.compile("(\\d{4})-(\\d{2})-(\\d{2})");
		//Pattern p = Pattern.compile("(?:Java|Python)");
		//Pattern p = Pattern.compile("([0-9])([A-Z])");
		//?=.*[]
		//Pattern p = Pattern.compile("(?=.*[0-9])(?=.*[A-Z])(?=.*[_$#@!])(?=.*[a-z]).{8,}");
		//Pattern p = Pattern.compile("(?=.*[\\w]).{8,}");
		Pattern p = Pattern.compile("(?=.*[A-Za-z0-9]).*@(?=.*[A-Za-z]).*(.com|.in)$");
		
		Matcher m = p.matcher("abc@gmail.in");
		System.out.println(m.matches());
		
		
		
		
	}
}
