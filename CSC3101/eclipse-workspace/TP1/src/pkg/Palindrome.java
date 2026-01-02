package pkg;

public class Palindrome {

	public static void main(String[] args) {
		char[][] words={{ 'a', 'n', 'i', 'm', 'a', 'l' },
		                     { 'r', 'a', 'd', 'a', 'r' },
		                     { 'r', 'e', 's', 'u', 'm', 'a' },
		                     { 'r', 'e', 's', 's', 'a', 's', 's', 'e', 'r' },
		                     { 'r', 'e', 'l', 'a', 'c', 'e', 'r' },
		                     { 'k', 'a', 'y', 'a', 'k' },
		                     { 'v', 'i', 'v', 'e', ' ', 'J', 'a', 'v', 'a', ' ', '!' }
		};
		 printWords(reverseWords(words));
	 }
	
	static void printWord(char[] word) {
		for (int i=0; i<word.length; i++) {
				System.out.print(word[i]);
		}
	}
	
	static void printWords(char[][] word) {
		for (int i=0; i<word.length;i++) {
			printWord(word[i]);
			System.out.println();
		}
	}
	
	static boolean isPalindrome(char[] word) {
		for (int i=0; i<(word.length/2); i++) {
			if ( word[i] != word[word.length -1 - i]) {
				return false;
			}
		}
		return true;
	}
	
	static char[] reverseWord(char[] word) {
		for (int i=0; i<(word.length/2);i++) {
			char inter=word[i];
			word[i]=word[word.length -1 -i];
			word[word.length -1 -i]=inter;
		}
		return word;
	}
	
	static char[][] reverseWords(char[][] list) {
		for (int i=0; i<list.length;i++) {
			reverseWord(list[i]);
		}
		return list;
	}

}
