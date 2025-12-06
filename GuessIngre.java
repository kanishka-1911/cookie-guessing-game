import java.util.Scanner;

public class GuessIngre {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] recipe = { "flour", "sugar", "butter", "eggs" };
        int score = 0;
        System.out.println("Welcome! Now you have to guess 4 ingredients to make a cookie");
        System.out.println("Get ready...");

        for (int i = 0; i < 4; i++) {
            System.out.print("Ingredient " + (i + 1) + " ?");
            String guess = sc.nextLine().toLowerCase();

            boolean found = false;
            for (String s : recipe) {
                if (s.equals(guess)) {
                    found = true;
                    break;
                }
            }

            if (found) {
                System.out.println("Congrats! You successfully guessed ingredient " + (i + 1));
                score++;
            } else {
                System.out.println("Oops! Its a wrong guess");
            }
            System.out.println();
        }

        System.out.println("Game over! Your final score is " + score);
        System.out.println();

        if (score == 4)
            System.out.println("You guessed all ingredients correctly!");

        System.out.print("The actual recipe is: ");
        for (String ingredient : recipe) {
            System.out.print(ingredient + " , ");
        }

        sc.close();
    }
}
