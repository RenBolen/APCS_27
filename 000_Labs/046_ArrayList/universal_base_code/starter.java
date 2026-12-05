/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		ArrayList <String> cookie = new ArrayList<String>();
		System.out.println("How many cookies would you like.");
		Scanner sc = new Scanner (System.in);
		int cookieNum = sc.nextInt();
		for(int i = 0; i < cookieNum; i++) {
			cookie.add("cookie");
		}
		for(int i = 0; i < cookieNum; i++) {
			System.out.println(cookie.get(i));
		}
	}
}
