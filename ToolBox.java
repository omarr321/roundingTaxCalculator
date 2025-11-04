import java.math.BigDecimal;
import java.util.Scanner;

public class ToolBox {
    public static void printByChar(String message) {
        printByChar(message, 50);
    }

    public static void printByChar(String message, int delay) {
        for (char c: message.toCharArray()) {
            System.out.print(c);
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static double getDoubleInput(Scanner input, String prompt) {
        printByChar(prompt + "\n>>>");
        String temp;
        double result;
        while (true) {
            temp = input.nextLine();
            try {
                result = Double.parseDouble(temp);
                if (BigDecimal.valueOf(result).scale() > 2) {
                    printByChar("Error: Number is not 2 decimal places!\n" + prompt + "\n>>>");
                } else {
                    break;
                }
            } catch (NumberFormatException ex) {
                printByChar("Error: Not a number!\n" + prompt + "\n>>>");
            }
        }
        return result;
    }

    public static int getIntInput(Scanner input, String prompt, int lowerNum, int upperNum) {
        printByChar(prompt+ "\n>>>");
        String temp;
        int result;
        while (true) {
            temp = input.nextLine();
            try {
                result = Integer.parseInt(temp);
                if (result >= lowerNum && result <= upperNum) {
                    break;
                } else {
                    printByChar("Error: Number is not in range!\n" + prompt + "\n>>>");
                }
            } catch (NumberFormatException ex) {
                printByChar("Error: Not a number!\n" + prompt + "\n>>>");
            }
        }
        return result;
    }

    public static void waitForUser(Scanner input, String prompt) {
        printByChar(prompt);
        input.next();
    }
}
