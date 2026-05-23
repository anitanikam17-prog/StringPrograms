package com.str;

public class CountVowelsNConsonants {
	public static void main(String[] args) {
		CountVowelsNConsonants c = new CountVowelsNConsonants();
		c.countLettersOfString();
	}

	public void countLettersOfString() {
		String s = "234!Hello World@i am java123";
		String s1 = s.replace(" ", "");
		s1 = s1.toLowerCase();
		int countVowels = 0;
		int countConsonants = 0;
		for (int i = 0; i < s1.length(); i++) {
			char ch = s1.charAt(i);
			if (ch >= 'a' && ch <= 'z') {
				if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
					countVowels++;
				} else {
					countConsonants++;
				}
			}
		}
		System.out.println("Count of Vowels : " + countVowels);
		System.out.println("Count of Consonants : " + countConsonants);

	}

}
