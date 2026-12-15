public class IntReverser {

    public static int reverse(int num) {
        int inverted = 0;
        while (num != 0) {
            // At every iteration take the last digit with % 10 and add to inverted * 10.
            inverted = inverted * 10 + num % 10;
            // Discard the last digit using / 10.
            num = num / 10;
        }
        return inverted;
    