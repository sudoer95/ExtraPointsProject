import java.util.Scanner;
import java.lang.Math;

public class WheelOfFortune {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String[] words = {"JAVA", "METHOD", "CLASS", "TAB", "SHIFT"};
        String dispword = words[(int) (Math.random()*10)/2];
        boolean[] rev = new boolean[dispword.length()];

        int att = 6;
        int score = 0;
        boolean a = true;
        
        while(att != 0 && a){
            System.out.print("\nWord: ");
            for(int i = 0; i < dispword.length(); i++){
                System.out.print(rev[i] ? dispword.charAt(i) : "_");
            }
            System.out.print("\nGuess: ");
            String letter = scan.nextLine();
            if(letter.length() > 1){
                System.out.print("\nOnly one letter allowed.");
                continue;
            }
            if(rev[dispword.indexOf(letter)]){
                System.out.print("\nRepeated answers are not allowed.");
                continue;
            }
            boolean s = false;
            for(int i = 0; i < dispword.length(); i++){
                if(String.valueOf(dispword.charAt(i)).equals(letter)){
                    rev[i] = true;
                    score += 10;
                    s = true;
                }
            }
            if(!s){
                System.out.print("Wroong! -1 attempt!");
                att--;
            }else System.out.print("Score: " + score);
            int check = 0;
            for(boolean i : rev) if(i) check++;
            if(check == rev.length) a = false;


        }
        if(!a) System.out.print("\nYou won! The word was " + dispword + " and your score is: " + score + "!");
        else System.out.print("\nYou ran out of attempts and lose.");
        scan.close();
    }
}
