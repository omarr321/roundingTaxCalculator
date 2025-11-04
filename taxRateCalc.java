import java.util.Scanner;

public class taxRateCalc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double taxRate, price, upperPrice, lowerPrice;
        int userInt;

        ToolBox.printByChar("Welcome to Tax Calculator!\n");
        taxRate = ToolBox.getDoubleInput(input, "What is the tax rate you would like to use?");

        while(true) {
            price = ToolBox.getDoubleInput(input, "What price do you want to check?");

            upperPrice = PriceCalc.getUpperPrice(price, taxRate);
            lowerPrice = PriceCalc.getLowerPrice(price, taxRate);

            ToolBox.printByChar("Original Price: " + price + "$\nUpper Price: " + upperPrice + "$\nLower Price: " + lowerPrice + "$\n");

            userInt = ToolBox.getIntInput(input, "\nWould you like to check a new price?\n1 | Yes\n2 | No", 1, 2);
            if (userInt == 2) {
                break;
            }
        }

        ToolBox.waitForUser(input, "Press any button to quit...");
        input.close();
    }
}
