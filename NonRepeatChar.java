package com.str;

public class NonRepeatChar {

	public static void main(String[] args) {
		NonRepeatChar n = new NonRepeatChar();
		n.firstNonRepeatChar();
	}
	public void firstNonRepeatChar() {
		String s = "oops"; 	//programming	aabbcc
		boolean found = false;
		for(int i = 0; i<s.length(); i++) {
			int count = 0;
		char c = s.charAt(i);
		for(int j =0; j<s.length(); j++) {
			if(c==s.charAt(j)) {
				count++;
			}
		}
		if(count==1) {
			found = true;
			System.out.println("First Non repeating character : "+c);
			break;
		}
		}
		if(!found) {
			System.out.println("No unique Character...");
		}
	}
}
