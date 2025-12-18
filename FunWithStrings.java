/**
 * FunWithStrings
 *
 * @author Caedmon Carlyle
 * @version 09/22/2025
 */
import java.util.Scanner;

public class FunWithStrings {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("[Program]:Hi there! What is your name?");
        System.out.print("[User]:");
        String name = in.nextLine();
        System.out.println("[Program]:Hello, " + name + "! Nice to meet you.");
        
        System.out.println("[Program]:Tell me something (a sentence) you have been thinking about.");
        System.out.print("[User]:");
        String currentThought = in.nextLine();
        System.out.println("[Program]:Awesome!");
        int currentThoughtLength = currentThought.length();
        System.out.println("[Program]:Did you know your sentence is " + currentThoughtLength + " characters long (including spaces)?");

        int spaceCount = 0;
        for (int n = 0; n < currentThoughtLength; n++)
        {
           char ch = currentThought.charAt(n);
           if (ch == ' ')
           {
              spaceCount++;
           }
        }
        
        int wordCount = spaceCount + 1;
        System.out.println("[Program]:The space count is " + spaceCount);
        System.out.println("[Program]:Also, it has " + wordCount + " words in it."); 
        int firstIndex = currentThought.indexOf(" ");
        int lastIndex = currentThought.lastIndexOf(" ");
        String firstWord = currentThought.substring(0, firstIndex);
        String lastWord = currentThought.substring(lastIndex);
        System.out.println("[Program]:First word is " + firstWord);
        System.out.println("[Program]:Last word is" + lastWord);

        System.out.println("[Program]:Which word would you like to replace?");
        System.out.print("[User]:");
        String replacedWord = in.nextLine();
        System.out.println("[Program]:What should I replace it with?");
        System.out.print("[User]:");
        String replacementWord = in.nextLine();
        String newCurrentThought = currentThought.replace(replacedWord, replacementWord);
        System.out.println("[Program]:Here is your new sentence: " + newCurrentThought);
        
        String uppercaseNewCurrentThought = newCurrentThought.toUpperCase();
        System.out.println("[Program]:Make your sentence shout! Here it is in all uppercase: " + uppercaseNewCurrentThought);
        System.out.print("[Program]:That was fun, " + name + "! Goodbye");
        in.close();
    }
}