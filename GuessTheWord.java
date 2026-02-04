import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class GuessTheWord {
    private static final ArrayList<String> wordList = new ArrayList<>(Arrays.asList(
            "APPLE", "MAJOR", "MINOR", "OCEAN", "AUDIO", "ARROW", "MAGIC", "WATCH", "QUIET",
            "CLASS", "FRAME", "TIGER", "PILOT", "CHAIR", "BREAD", "DANCE", "FLAME", "HOUSE",
            "KNIFE", "TRAIN", "UNITY", "VOICE", "NIGHT", "NOBLE", "VIVID", "ELBOW", "JOINT",
            "IDEAL", "HASTY", "LINGO", "QUICK", "DWELL", "NIFTY", "TONIC", "SONIC", "USUAL",
            "NEEDY", "OLIVE", "TWEAK", "WOVEN", "VAGUE", "ROUGE", "HELLO", "QUAKE", "CHORE",
            "YIELD", "FIELD", "ZESTY", "VOWEL", "WHISK", "ALERT", "OPINE", "SCENT", "ORBIT",
            "WOMEN", "HAPPY", "HARDY", "MATCH", "PICKY", "RADIO", "ALARM", "ALERT", "UNCLE",
            "SLICK", "CRAFT", "TABLE", "DRIFT", "PARTY", "DANCE", "STEER", "CLEAR", "JUICE"));
    private static final int maxAttempts = 6;

    private static String getFeedBack(String userGuess, String secretWord) {
        StringBuilder feedback = new StringBuilder();
        for(int i = 0; i < 5; i++) {
            char guessChar = userGuess.charAt(i);

            if(guessChar == secretWord.charAt(i)) {
                feedback.append("[").append(guessChar).append("]");
            } else if(secretWord.indexOf(guessChar) != -1) {
                feedback.append("(").append(guessChar).append(")");
            } else {
                feedback.append(" ").append(guessChar).append(" ");
            }
        }
        return feedback.toString();
    }

    public static void main(String[] args) {

        //Game setup

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String secretWord = wordList.get(random.nextInt(wordList.size()));
        char[] guess = "_____".toCharArray();
        int attempts = 0;

        //Introduction

        System.out.println("Guess The Word");
        System.out.println("[Letter] = correct position");
        System.out.println("(Letter) = correct letter wrong position");

        //Game mechanics

        while(attempts < maxAttempts) {
            System.out.println("Guess the five letter word");
            String userGuess = scanner.next().toUpperCase();

            if(userGuess.length() != 5) {
                System.out.println("Guess must be a five letter word");
                continue;
            }

            //Game won

            attempts++;
            if(userGuess.equals(secretWord)) {
                System.out.println("You got it! You guessed " + secretWord + " in "+ attempts);
                break;
            } else {
                String feedback = getFeedBack(userGuess, secretWord);
                System.out.println(feedback);
                for(int i = 0; i < 5; i++) {
                    if(userGuess.charAt(i) == secretWord.charAt(i)) {
                        guess[i] = secretWord.charAt(i);
                    }
                }
            }
        }

        //Game lost

        if(attempts == maxAttempts) {
            System.out.println("Better luck next time! The word was: " + secretWord);
        }

        scanner.close();
    }
}