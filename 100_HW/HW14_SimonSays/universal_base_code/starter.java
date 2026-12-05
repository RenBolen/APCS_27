/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;
import pkg.*;

class starter {
    
	public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a difficulty level: 1, 2, or 3");
        int diff = sc.nextInt();
        sc.nextLine();
        int counter = 1;
        
        // Notice: for the colors, you must concatenate "BRIGHT_" or "BG_" to the input parameter to get the bright or background versions of the colors.

        if(diff == 1){
            while (true) {
                System.out.println("Memorize the things below.");
                System.out.println("===============================");
                String words[] = new String[counter];
                String answer[] = new String[counter];
                for (int i = 0; i < counter; i++) {
                    words[i] = getColorWord();
                    System.out.println(words[i]);
                }
                System.out.println("===============================");
                delay(5);
                System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                System.out.println("Please write the words with 1 word on each line.");
                for (int i = 0; i < counter; i++) {
                    answer[i] = sc.nextLine();
                }
                boolean pass = true;
                for (int i = 0; i < counter; i++) {
                    if (!answer[i].equalsIgnoreCase(words[i])) {
                        pass = false;
                    }
                }
                if (pass == false) {
                    System.out.println("You lost.");
                    for (int i = 0; i < counter; i++) {
                        System.out.println(words[i]);
                    }
                    break;
                }
                counter++;
            }
        }
        else if(diff == 2){
            while (true) {
                    System.out.println("Memorize the things below.");
                    System.out.println("===============================");
                    String words[] = new String[counter];
                    String color[] = new String[counter];
                    String answer[] = new String[counter];
                    for (int i = 0; i < counter; i++) {
                        words[i] = getColorWord();
                        color[i] = getColorWord();
                        Colors.println(words[i], color[i]);
                    }
                    System.out.println("===============================");
                    delay(5);
                    System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                    int question = (int)(Math.random() * 2 + 1);
                    if (question == 1){
                        System.out.println("Please write the color of the words with 1 word on each line.");
                        for (int i = 0; i < counter; i++) {
                            answer[i] = sc.nextLine();
                    }
                        boolean pass = true;
                        for (int i = 0; i < counter; i++) {
                        if (!answer[i].equalsIgnoreCase(color[i])) {
                                pass = false;
                            }
                    }
                        if (pass == false) {
                        System.out.println("You lost.");
                            for (int i = 0; i < counter; i++) {
                                System.out.println(color[i]);
                            }
                            break;
                        }
                        counter++;
                        }
                    if (question == 2){
                        System.out.println("Please write the colors of the text with 1 word on each line.");
                        for (int i = 0; i < counter; i++) {
                        answer[i] = sc.nextLine();
                    }
                    boolean pass = true;
                    for (int i = 0; i < counter; i++) {
                        if (!answer[i].equalsIgnoreCase(words[i])) {
                            pass = false;
                        }
                    }
                    if (pass == false) {
                        System.out.println("You lost.");
                        for (int i = 0; i < counter; i++) {
                            System.out.println(words[i]);
                        }
                        break;
                    }
                    counter++;
                    }
                }
            }
            else if(diff == 3){
                while(true){
                System.out.println("Memorize the things below.");
                    System.out.println("===============================");
                    String words[] = new String[counter];
                    String answer[] = new String[counter];
                    String color[] = new String[counter];
                    String backColor[] = new String[counter];
                    for (int i = 0; i < counter; i++) {
                        words[i] = getColorWord();
                        color[i] = getColorWord();
                        backColor[i] = getColorWord();
                        Colors.println(words[i], color[i], backColor[i]);
                    }
                    System.out.println("===============================");
                    delay(5);
                    System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                    int question = (int) (Math.random() * 3 + 1);
                    String correctAnswer[] = new String [counter];
                    if (question == 1) {
                        correctAnswer = words;
                        System.out.println("Please write the words with 1 word on each line.");
                    }
                    else if (question == 2) {
                        correctAnswer = color;
                        System.out.println("Please write the color of the words with 1 word on each line.");
                    }
                    else if (question == 3){
                        correctAnswer = backColor;
                        System.out.println("Please write the background with 1 word on each line.");
                    }

                    for (int i = 0; i < counter; i++) {
                        answer[i] = sc.nextLine();
                    }
                    boolean pass = true;
                    for (int i = 0; i < counter; i++) {
                        if (!answer[i].equalsIgnoreCase(correctAnswer[i])) {
                            pass = false;
                        }
                    }
                    if (pass == false) {
                        System.out.println("You lost.");
                        for (int i = 0; i < counter; i++) {
                            System.out.println(correctAnswer[i]);
                        }
                        break;
                    }
                    counter++;
            }
        }
        else {
            System.out.println("Wrong number, try again.");
        }
    }

    // This method should take in a String array as a parameter and print out each element in the array.
    public static void printArray(String[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
	}


    // This method can be called to return a random color. This syntax is the correct syntax for the Colors class. 
    public static String getColorWord(){
        int rand = (int)(Math.random()*5);
        switch (rand){
            case 0: return "Purple";
            case 1: return "Red";
            case 2: return "Green";
            case 3: return "Yellow";
            case 4: return "Blue";
            default: return "White";
        }
    }

    // This method can be called to delay for a certain number of seconds.
    // The parameter count represents the number of seconds to delay.
    public static void delay(int count){
        for (int i = 0; i < count; i++) {
			System.out.print(count-i);
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
        }
    }
}
