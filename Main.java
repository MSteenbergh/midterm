//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;






public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        //26 values
        double[] values = {
                0.01, 1, 5, 10, 25, 50, 75, 100, 200, 300, 400, 500, 750, 1000, 5000, 10000, 25000, 50000, 75000, 100000, 200000, 300000, 400000, 500000, 750000, 1000000
        };

        //shuffle numbers
        ArrayList<Double> shuffledValues = new ArrayList<>();
        for (double v : values) shuffledValues.add(v);
        Collections.shuffle(shuffledValues, new Random());

        //track cases
        boolean[] opened = new boolean[26];

        System.out.println("Welcome to Deal or No Deal");
        System.out.println("Pick one case and keep until the end (1 to 26).");
        int playerCase = askForCase(input, opened, -1);
        System.out.println("You chose case #" + playerCase + " to keep.");
        System.out.println();

        //cases to open each round
        int[] rounds = {6, 5, 4, 3, 2, 1, 1, 1, 1};

        for (int round = 0; round < rounds.length; round++) {
            int toOpen = rounds[round];
            System.out.println("Round " + (round + 1) + " - Open " + toOpen + " Cases.");
            showCases(opened, playerCase);

            for (int i = 0; i < toOpen; i++) {
                int pick = askForCase(input, opened, playerCase);
                opened[pick - 1] = true;
                double value = shuffledValues.get(pick - 1);
                System.out.printf("Case #%d Contained $%.2f%n%n", pick, value);

                if (remainingCases(opened) == 1) break;
            }


            if (remainingCases(opened) > 1) {
                double offer = bankerOffer(shuffledValues, opened);
                System.out.printf("Banker offers: $%.2f%n", offer);
                System.out.print("Deal or No Deal? (deal/no): ");
                String choice = input.nextLine().trim().toLowerCase();

                if (choice.startsWith("d")) {
                    System.out.printf("You accepted the deal for $%.2f%n", offer);
                    revealPlayerCase(shuffledValues, playerCase);
                    System.out.println("Final Winnings: $" + offer);
                    return;
                }
                System.out.println("No Deal!\n");
            } else break;
        }


        int otherCase = findLastCase(opened, playerCase);
        System.out.println("Final two cases: #" + playerCase + " (yours) and #" + otherCase);
        double finalOffer = bankerOffer(shuffledValues, opened);
        System.out.printf("Final banker offer: $%.2f%n", finalOffer);
        System.out.print("Do you take the final deal? (yes/no): ");
        String finalDeal = input.nextLine().trim().toLowerCase();

        if (finalDeal.startsWith("y")) {
            System.out.printf("You accepted the final offer of $%.2f%n", finalOffer);
            revealPlayerCase(shuffledValues, playerCase);
            System.out.printf("You walk away with $%.2f%n", finalOffer);
        } else {
            System.out.print("Do you want to swap your case? (yes/no): ");
            String swap = input.nextLine().trim().toLowerCase();
            boolean swapCase = swap.startsWith("y");
            int finalCase = swapCase ? otherCase : playerCase;

            System.out.printf("You %s your case.%n", swapCase ? "swapped" : "kept");
            double finalValue = shuffledValues.get(finalCase - 1);
            System.out.printf("Your final case contained $%.2f%n", finalValue);
            System.out.println("Congratulations! You won $" + finalValue);
        }
    }
        //These @ symbols appeared typing this
    // Ask player for a case number
    public static int askForCase(Scanner input, boolean[] opened, int playerCase) {
        int pick;
        while (true) {
            System.out.print("Pick a case (1–26): ");
            String line = input.nextLine();
            try {
                pick = Integer.parseInt(line);
                if (pick < 1 || pick > 26) {
                    System.out.println("Choose between 1 and 26.");
                } else if (opened[pick - 1]) {
                    System.out.println("That case is already opened.");
                } else if (pick == playerCase) {
                    System.out.println("You can’t open your own case yet.");
                } else {
                    return pick;
                }
            } catch (Exception e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    // Display unopened cases
    public static void showCases(boolean[] opened, int playerCase) {
        System.out.println("Cases left:");
        for (int i = 1; i <= 26; i++) {
            if (i == playerCase) System.out.print("[#" + i + " (YOURS)] ");
            else if (!opened[i - 1]) System.out.print("[#" + i + "] ");
            else System.out.print("[--] ");
            if (i % 6 == 0) System.out.println();
        }
        System.out.println();
    }

    // Calculate banker offer (simple average of remaining)
    public static double bankerOffer(ArrayList<Double> values, boolean[] opened) {
        double sum = 0;
        int count = 0;
        for (int i = 0; i < values.size(); i++) {
            if (!opened[i]) {
                sum += values.get(i);
                count++;
            }
        }
        return sum / count;
    }

    // Count unopened cases
    public static int remainingCases(boolean[] opened) {
        int count = 0;
        for (boolean b : opened) if (!b) count++;
        return count;
    }

    // Find last unopened case other than player's
    public static int findLastCase(boolean[] opened, int playerCase) {
        for (int i = 0; i < opened.length; i++) {
            if (!opened[i] && (i + 1) != playerCase) return i + 1;
        }
        return -1;
    }

    // Reveal what was in player's case
    public static void revealPlayerCase(ArrayList<Double> values, int playerCase) {
        double value = values.get(playerCase - 1);
        System.out.printf("Your case (#%d) contained $%.2f%n", playerCase, value);


            }

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.


    }