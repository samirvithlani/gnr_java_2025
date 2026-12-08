package com.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo1 {

	public static void main(String[] args) {
		
		//.
		//caret ^ begining check
		//$ Doller ending string check
		//* zero or more repetition...
		//+ plus:one or more
		//? zero and one
		//a{3}
		//a{3,}
		//a{2,4}
		//pipe | : Java|Python
		//[a-z]
		//[^]:negation
		
		//Pattern p =Pattern.compile("a.c");
		//Pattern p =Pattern.compile("^a..");
		//Pattern p =Pattern.compile("..com$");
		//Pattern p =Pattern.compile("a*");
		
		//Pattern p =Pattern.compile("a?");
		//Pattern p =Pattern.compile("a{2,4}");
		//Pattern p =Pattern.compile("Java|Python");
		//Pattern p =Pattern.compile("[a-z]");
		//Pattern p =Pattern.compile("[a-z]+");
		//Pattern p =Pattern.compile("[a-zA-Z]+");
		//Pattern p =Pattern.compile("[^0-9]*");
		//Pattern p =Pattern.compile("[^_!@#$%^&*()]*");
		//Pattern p =Pattern.compile("[a-z&&[^m-p]]*");
		Pattern p =Pattern.compile("^[6-9]{1}[0-9]{9}");
		String data ="8460224296";
		Matcher m = p.matcher(data);
		System.out.println(m.matches());
	}
}
