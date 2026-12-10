import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
        int strength1 = 0;
        int strength2 = 0;
        int strength3 = 0;
        int theWeak = 0;
        for (int j = 0; j < passwords.length; j++) {
            String p = passwords[j];
            boolean hasSymbol = false;
            if (p.contains("!") || p.contains("@") || p.contains("#") || p.contains("$") || p.contains("%") || p.contains("^") || p.contains("&") || p.contains("*")) {
                hasSymbol = true;
            }
            if (p.length() >= 8 & hasSymbol) {
                strength3++;
            }
            else if (p.length() >= 8) {
                strength1++;
            }
            else if (hasSymbol) {
                strength2++;
            }
            else {
                theWeak++;
            }
        }
		System.out.println("There were " + theWeak + " passwords that were the weakest strength level.");
        System.out.println("There were " + strength1 + " passwords that were in the first strength level.");
        System.out.println("There were " + strength2 + " passwords that were in the second strength level.");
        System.out.println("There were " + strength3 + " passwords that were in the third strength level.");
	}
}
