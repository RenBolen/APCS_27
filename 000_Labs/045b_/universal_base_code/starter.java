/*
 *	Author:  
 *  Date: 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		String[] letters = {
            "a","b","c","d","e","f","g","h","i","j",
            "k","l","m","n","o","p","q","r","s","t",
            "u","v","w","x","y","z"
        };
		Scanner sc = new Scanner (System.in);
		System.out.println("Please enter a word to hide.");
		String word = sc.nextLine();
		while (word.length() < 2) {
			System.out.println("Please write a longer word.");
			word = sc.nextLine();
		}
		String arr[][] = new String [word.length() + 5][word.length() + 5];
		System.out.println("How would you like your word to be placed\n -(1)vertically \n -(2)horizontally\n -(3)diagonally?");
		int wordDirection = sc.nextInt();
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				arr[i][j] = letters[(int)(Math.random() * 26)];
			}
		}
		if (wordDirection == 1) {
			int down = (int) (Math.random() * (arr[0].length - word.length()));
			int side = (int) (Math.random() * arr.length);
			for (int i = 0; i < word.length(); i++) {
				arr[down][side] = word.substring(i, i + 1);
				System.out.println(1);
				down++;
			}
		}
		else if (wordDirection == 2) {
			int up = (int) (Math.random() * arr.length);
			int side = (int) (Math.random() * (arr[0].length - word.length()));
			for (int i = 0; i < word.length(); i++) {
				arr[up][side] = word.substring(i, i + 1);
				side++;
			}
		}
		else if (wordDirection == 3) {
			int down = (int) (Math.random() * (arr[0].length - word.length()));
			int side = (int) (Math.random() * (arr[0].length - word.length()));
				for (int i = 0; i < word.length(); i++) {
					arr[down][side] = word.substring(i, i + 1);
					side++;
					down++;
				}
		}
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}
}
