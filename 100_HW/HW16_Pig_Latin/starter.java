/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner (System.in);
      System.out.println("Please enter a sentence.");
      String sentence = sc.nextLine();
      while (sentence.contains(" ")) {
         String section = sentence.substring(0, sentence.indexOf(" "));
         sentence = sentence.substring(sentence.indexOf(" ") + 1);
         if ("aeiou".contains(sentence.substring(0, 1))) {
            section += "way";
         }
         else if (!("aeiou".contains(sentence.substring(0, 1))) && "aeiou".contains(sentence.substring(1, 2))) {
            section = section.substring(1) + section.substring(0, 1) + "ay";
         }
         else if (!("aeiou".contains(sentence.substring(0, 1))) && !("aeiou".contains(sentence.substring(1, 2)))){
            section = section.substring(2) + section.substring(0, 2) + "ay";
         }
         else {
            section = "error";
         }
         System.out.print(section + " ");
      }
	}
}
