import java.util.Scanner;
public class SafeInput {
    /**
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";  // Set this to zero length. Loop runs until it isn’t
        do {
            System.out.print("\n" + prompt + ": ");// show prompt add space
            retString = pipe.nextLine();
        } while (retString.length() == 0);
        return retString;

    }

    public static int getInt(Scanner pipe, String prompt) {
        System.out.print("\n" + prompt + ": ");
        while (!pipe.hasNextInt()) {
            pipe.next();
        }
        int checkInt = pipe.nextInt();
        return checkInt;
    }

    public static double getDouble(Scanner pipe, String prompt) {
        System.out.print("\n" + prompt + ": ");
        while (!pipe.hasNextDouble()) {
            pipe.next();
        }
        double checkDouble = pipe.nextDouble();
        return checkDouble;

    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        System.out.print("\n" + prompt + ": ");
        while (!pipe.hasNextInt()) {
            pipe.next();
        }
        int storedInt = pipe.nextInt();
        while (storedInt < low || storedInt > high) {
            while (!pipe.hasNextInt()) {
                pipe.next();
            }
            storedInt = pipe.nextInt();
        }
        return storedInt;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        System.out.print("\n" + prompt + ": ");
        while (!pipe.hasNextDouble()) {
            pipe.next();
        }
        double storedDouble = pipe.nextDouble();
        while (storedDouble < low || storedDouble > high) {
            while (!pipe.hasNextDouble()) {
                pipe.next();
            }
            storedDouble = pipe.nextDouble();
        }
        return storedDouble;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        System.out.println(prompt);
        String answer = pipe.next();
        boolean retVal = false;
        while (!answer.equalsIgnoreCase("n") && !answer.equalsIgnoreCase("no") && !answer.equalsIgnoreCase("y") && !answer.equalsIgnoreCase("yes")) {
            pipe.next();
        }
        if (answer.equalsIgnoreCase("yes") || answer.equalsIgnoreCase("y")) {
            retVal = true;
        } else if (answer.equalsIgnoreCase("n") || answer.equalsIgnoreCase("no")) {
            retVal = false;
        }
        return retVal;
    }
    public static String getRegExString(Scanner pipe, String prompt, String regEx){
        boolean correct = false;
        String input = "";
        while(!correct){
            System.out.println(prompt + ": ");
            input = pipe.nextLine();
            if(input.matches(regEx)){
                correct = true;
            }
            else{
                System.out.println("Incorrect. Try Again");

            }
        }
        return input;
    }
}