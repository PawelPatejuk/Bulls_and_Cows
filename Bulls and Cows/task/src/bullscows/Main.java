    package bullscows;

    import java.util.*;

    public class Main {
        public static Scanner scanner = new Scanner(System.in);
        public static String secretCode = "";
        public static int bulls = 0;
        public static int cows = 0;

        public static void generateSecretCode() {
            Random random = new Random();
            StringBuilder sb = new StringBuilder();

            System.out.println("Input the length of the secret code:");
            String lengthString = scanner.nextLine();

            if (!lengthString.matches("[1-9]\\d*")) {
                System.out.println("Error: \"abc 0 -7\" isn't a valid number.");
                return;
            }

            int length = Integer.parseInt(lengthString);

            System.out.println("Input the number of possible symbols in the code:");
            int possibleSymbols = scanner.nextInt();

            if (possibleSymbols < length) {
                System.out.println("Error: it's not possible to generate a code with a length of " + length + " with " + possibleSymbols + " unique symbols.");
                return;
            }

            if (possibleSymbols > 36) {
                System.out.println("Error: maximum number of possible symbols in the code is 36 (0-9, a-z).");
                return;
            }

            List<Character> l = new ArrayList<>(List.of());

            int i = 0;
            for (; i < possibleSymbols; i++) {
                if (i < 10) {
                    l.add((char)(i + 48));
                } else {
                    l.add((char)(i + 87));
                }
            }


            if (length > 36) System.out.println("Error: can't generate a secret number with a length of " + length + " because there aren't enough unique digits.");
            else {
                Collections.shuffle(l);
                List<Character> randomChars = l.subList(0, length);
                for (char c : randomChars) {
                    sb.append(c);
                }
            }
            secretCode = sb.toString();
            System.out.print("The secret is prepared: ");
            for (int j = 0; j < length; j++) System.out.print("*");
            System.out.print(" (0-9, a-" + (char)(i + 86) + ")\n");
            System.out.println("Okay, let's start a game!");
        }

        public static void grade() {
            System.out.print("Grade: ");
            if (bulls == 0 && cows == 0) System.out.print("None.");
            else if (bulls != 0 && cows != 0) System.out.print(bulls + " bull" + (bulls == 1 ? "" : "s") + " and " + cows + " cow" + (cows == 1 ? "" : "s"));
            else if (bulls != 0) System.out.print(bulls + " bull" + (bulls == 1 ? "" : "s"));
            else System.out.print(cows + " cow" + (cows == 1 ? "" : "s"));
            System.out.println();
        }

        public static void game() {
            if (secretCode.isEmpty()) return;

            int turn = 1;

            for (;;) {
                System.out.println("Turn " + turn++ + ":");
                String code = scanner.next();

                bulls = 0;
                cows = 0;

                for (int i = 0; i < secretCode.length(); i++) {
                    if (secretCode.charAt(i) == code.charAt(i)) {
                        bulls++;
                    } else if (secretCode.contains("" + code.charAt(i))) {
                        cows++;
                    }
                }

                grade();

                if (bulls == secretCode.length()) break;
            }

            System.out.println("Congratulations! You guessed the secret code.");
        }

        public static void main(String[] args) {
            generateSecretCode();
            game();
        }
    }
