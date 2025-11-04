public class PriceCalc {
    /*
     * Returns the price adding up until the final price is a multiple of 5
     */
    public static double getUpperPrice(double price, double tax) {
        double finalPrice = price;
        while (true) {
            if ((calcPrice(finalPrice, tax) * 100.0) % 5 == 0) {
                break;
            } else {
                finalPrice += 0.01;
                finalPrice = Math.round(finalPrice * 100.0)/100.0;
            }
        }
        return finalPrice;
    }

    /*
     * Returns the price subtracting down until the final price is a multiple of 5
     */
    public static double getLowerPrice(double price, double tax) {
        double finalPrice = price;
        while (true) {
            if ((calcPrice(finalPrice, tax) * 100.0) % 5 == 0) {
                break;
            } else {
                finalPrice -= 0.01;
                finalPrice = Math.round(finalPrice * 100.0)/100.0;
            }
        }
        return finalPrice;
    }

    /*
     * Returns the price with the addition of the tax
     */
    private static double calcPrice(double price, double tax) {
        double finalPrice = price + (price * (tax/100.0));
        return Math.round(finalPrice * 100.0)/100.0;
    }
}
