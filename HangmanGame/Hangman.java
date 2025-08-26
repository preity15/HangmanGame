import java.util.Scanner;
import java.util.Random;

public class Hangman {
    private static final String[] WORDS = { 
        "Noattendance", "Exam", "Assignments", "Extraclass", 
        "Presentation", "Coding", "Surprisetest", "Viva"
    };

    // Horror ASCII stages
    private static final String[] HORROR_STAGES = {
        """
        😐 Career is hanging by a thread...
        """,
        """
        😱 Darkness creeps in...
          _______
         |       |
         |       😨
         |
         |
        """,
        """
        💀 Your career is almost gone!
          _______
         |       |
         |       💀
         |      /|\\
         |      / \\
        """,
        """
        ☠️ Darkness has consumed you completely!
          _______
         |       |
         |       ☠️
         |      /|\\
         |      / \\
        """
    };

    // Creepy whispers
    private static final String[] WHISPERS = {
        "📢 Whisper: Your GPA is falling...",
        "📢 Whisper: The backlog monsters are coming...",
        "📢 Whisper: Placement season is near... and you are not ready...",
        "📢 Whisper: Even the professor has given up on you...",
        "📢 Whisper: Your career is slipping into darkness...",
        "📢 Whisper: No attendance... no mercy..."
    };

    // Red text (ANSI escape codes)
    private static String red(String text) {
        return "\u001B[31m" + text + "\u001B[0m";
    }

    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String word = WORDS[random.nextInt(WORDS.length)];
        char[] guessedWord = new char[word.length()];
        boolean[] guessed = new boolean[26];
        int attempts = 3;

        for (int i = 0; i < word.length(); i++) {
            guessedWord[i] = '_';
        }

        // Intro
        System.out.println(red("😨 Welcome, Poor B.Tech Student! Your career is under a dreadful curse."));
        Thread.sleep(1000);
        System.out.println("You must guess a dreadful word from student life to save it!");
        Thread.sleep(1000);
        System.out.println("The cursed word has " + word.length() + " letters.");
        Thread.sleep(1000);
        System.out.println("Curse: " + new String(guessedWord));
        Thread.sleep(1000);
        System.out.println("You have " + attempts + " chances before " + red("darkness consumes your career...") + "\n");
        Thread.sleep(1000);

        while (attempts > 0) {
            System.out.print("Guess a dreadful letter: ");
            char guess = Character.toLowerCase(scanner.next().charAt(0));

            if (guess < 'a' || guess > 'z') {
                System.out.println(red("⚠️ Only letters are dreadful!"));
                continue;
            }
            if (guessed[guess - 'a']) {
                System.out.println(red("⚠️ You've already guessed this letter!"));
                continue;
            }
            guessed[guess - 'a'] = true;

            boolean correct = false;
            for (int i = 0; i < word.length(); i++) {
                if (Character.toLowerCase(word.charAt(i)) == guess) {
                    guessedWord[i] = word.charAt(i); // reveal the letter
                    correct = true;
                }
            }

            if (correct) {
                System.out.println("✨ Your career glows brighter! Correct guess!");
            } else {
                attempts--;
                System.out.println(red("💀 The darkness spreads... Attempts left: " + attempts));

                // Show horror stage
                int stageIndex = HORROR_STAGES.length - (attempts + 1);
                if (stageIndex >= 0 && stageIndex < HORROR_STAGES.length) {
                    System.out.println(red(HORROR_STAGES[stageIndex]));
                }

                // Whisper something creepy
                String whisper = WHISPERS[random.nextInt(WHISPERS.length)];
                Thread.sleep(800); // suspense pause
                System.out.println(red(whisper));
            }

            // Show current progress
            System.out.println("Curse now: " + new String(guessedWord));

            // Check win
            if (new String(guessedWord).equalsIgnoreCase(word)) {
                System.out.println("\n🎉 " + red("The curse is lifted! Your career is saved!") + " Word: " + word);
                scanner.close();
                return;
            }
        }

        // Game over
        System.out.println(red("\n☠️ Alas! Darkness has consumed your career... The dreadful word was: " + word));
        System.out.println(red(HORROR_STAGES[HORROR_STAGES.length - 1]));
        scanner.close();
    }
}
