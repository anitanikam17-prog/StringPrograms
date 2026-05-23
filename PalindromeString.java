package com.str;

public class PalindromeString {
	public static void main(String[] args) {
		PalindromeString p = new PalindromeString();

		System.out.println(p.checkPalindromeString());
	}

	public boolean checkPalindromeString() {
		String s = "A man a plan A canal PanamA";
		s = s.replace(" ", "");
		s = s.toLowerCase();
		int start = 0;
		int end = s.length() - 1;
		while (start < end) {
			if (s.charAt(start) != (s.charAt(end))) {
				return false;
			}
			start++;
			end--;
		}
		return true;
	}
}
