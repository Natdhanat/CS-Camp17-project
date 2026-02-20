import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class hangmanproject {
    public static boolean youwin = false;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("************************");
        System.out.println("Welcome to Java Hangman!");
        System.out.println("************************");

        System.out.println("**********Mode**********");
        System.out.println("1.Easy");
        System.out.println("2.Medium");
        System.out.println("3.Hard");

        System.out.println("Rule: You must type one character at a time or an entire word!!!!!!");
        System.out.println("************************");

        while (!youwin) {
            System.out.print("Enter select difficulty (1/2/3) : ");
            int mode = sc.nextInt();
            switch (mode) {
                case 1:
                    easy(args);
                    break;
                case 2:
                    medium(args);
                    break;
                case 3:
                    hard(args);
                    break;
                default:
                    System.out.println("do good good");
                    break;
            }

        }
        sc.close();
    }

    static void easy(String[] args) {

        // JAVA HANGMAN GAME
        ArrayList<String> words = new ArrayList<>();
        String[] box = { "apple", "meatball", "salt", "jellyfish", "star" };
        for (int i = 0; i < box.length; i++) {
            words.add(box[i]);
        }
        Random random = new Random();

        String word = words.get(random.nextInt(words.size()));

        Scanner scanner = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses = 0;

        for (int i = 0; i < word.length(); i++) {
            wordState.add('_');
        }

        while (wrongGuesses < 6) {

            System.out.print(getHangmanArt(wrongGuesses));

            System.out.print("Word: ");

            for (char c : wordState) {
                System.out.print(c + " ");
            }
            System.out.println();

            System.out.print("Guess a letter: ");
            String guess = scanner.next().toLowerCase();
            String g = guess;
            if (g.length() > 1) {
                if (word.equals(guess)) {
                    for (int i = 0; i < word.length(); i++) {
                        wordState.set(i, guess.charAt(i));
                        System.out.println("Good job! You guess the whole word!");
                    }
                }

            }

            if (word.indexOf(guess) >= 0) {
                System.out.println("Correct guess!");

                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess.charAt(0)) {
                        wordState.set(i, guess.charAt(0));
                    }
                }

                if (!wordState.contains('_')) {
                    youwin = true;
                    System.out.print(getHangmanArt(wrongGuesses));
                    System.out.println("YOU WIN!");
                    System.out.println("The word was: " + word);
                    break;
                }
            } else {
                wrongGuesses++;
                System.out.println("Wrong guess!");
            }
        }

        if (wrongGuesses >= 6) {
            System.out.print(getHangmanArt(wrongGuesses));
            System.out.println("GAME OVER!");
            System.out.println("The word was: " + word);
        }

        scanner.close();

    }

    static void medium(String[] args) {

        // JAVA HANGMAN GAME
        ArrayList<String> words = new ArrayList<>();
        String[] box = { "apple", "meatball", "salt", "jellyfish", "star" };
        for (int i = 0; i < box.length; i++) {
            words.add(box[i]);
        }
        Random random = new Random();

        String word = words.get(random.nextInt(words.size()));

        Scanner scanner = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses = 0;

        for (int i = 0; i < word.length(); i++) {
            wordState.add('_');
        }

        while (wrongGuesses < 6) {

            System.out.print(getHangmanArt(wrongGuesses));

            System.out.print("Word: ");

            for (char c : wordState) {
                System.out.print(c + " ");
            }
            System.out.println();

            System.out.print("Guess a letter: ");
            String guess = scanner.next().toLowerCase();
            String g = guess;
            if (g.length() > 1) {
                if (word.equals(guess)) {
                    for (int i = 0; i < word.length(); i++) {
                        wordState.set(i, guess.charAt(i));
                        System.out.println("Good job! You guess the whole word!");
                    }
                }

            }

            if (word.indexOf(guess) >= 0) {
                System.out.println("Correct guess!");

                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess.charAt(0)) {
                        wordState.set(i, guess.charAt(0));
                    }
                }

                if (!wordState.contains('_')) {
                    System.out.print(getHangmanArt(wrongGuesses));
                    System.out.println("YOU WIN!");
                    System.out.println("The word was: " + word);
                    break;
                }
            } else {
                wrongGuesses++;
                System.out.println("Wrong guess!");
            }
        }

        if (wrongGuesses >= 6) {
            System.out.print(getHangmanArt(wrongGuesses));
            System.out.println("GAME OVER!");
            System.out.println("The word was: " + word);
        }

        scanner.close();

    }

    static void hard(String[] args) {

        // JAVA HANGMAN GAME
        ArrayList<String> words = new ArrayList<>();
        String[] box = { "apple", "meatball", "salt", "jellyfish", "star" };
        for (int i = 0; i < box.length; i++) {
            words.add(box[i]);
        }
        Random random = new Random();

        String word = words.get(random.nextInt(words.size()));

        Scanner scanner = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses = 0;

        for (int i = 0; i < word.length(); i++) {
            wordState.add('_');
        }

        while (wrongGuesses < 6) {

            System.out.print(getHangmanArt(wrongGuesses));

            System.out.print("Word: ");

            for (char c : wordState) {
                System.out.print(c + " ");
            }
            System.out.println();

            System.out.print("Guess a letter: ");
            String guess = scanner.next().toLowerCase();
            String g = guess;
            if (g.length() > 1) {
                if (word.equals(guess)) {
                    for (int i = 0; i < word.length(); i++) {
                        wordState.set(i, guess.charAt(i));
                        System.out.println("Good job! You guess the whole word!");
                    }
                }

            }

            if (word.indexOf(guess) >= 0) {
                System.out.println("Correct guess!");

                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess.charAt(0)) {
                        wordState.set(i, guess.charAt(0));
                    }
                }

                if (!wordState.contains('_')) {
                    System.out.print(getHangmanArt(wrongGuesses));
                    System.out.println("YOU WIN!");
                    System.out.println("The word was: " + word);
                    break;
                }
            } else {
                wrongGuesses++;
                System.out.println("Wrong guess!");
            }
        }

        if (wrongGuesses >= 6) {
            System.out.print(getHangmanArt(wrongGuesses));
            System.out.println("GAME OVER!");
            System.out.println("The word was: " + word);
        }

        scanner.close();

    }

    static String getHangmanArt(int wrongGuesses) {

        return switch (wrongGuesses) {
            case 0 -> """



                    """;
            case 1 -> """
                     o


                    """;
            case 2 -> """
                     o
                     |

                    """;
            case 3 -> """
                     o
                    /|

                    """;
            case 4 -> """
                     o
                    /|\\

                    """;
            case 5 -> """
                     o
                    /|\\
                    /
                    """;
            case 6 -> """
                     o
                    /|\\
                    / \\
                    """;
            default -> "";
        };
    }
}
