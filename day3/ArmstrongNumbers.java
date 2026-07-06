public class ArmstrongNumbers {
    public static void main(String[] args) {

        for (int num = 1; num <= 10000; num++) {

            int original = num;
            int temp = num;
            int digits = 0;

            while (temp > 0) {
                digits++;
                temp /= 10;
            }

            temp = num;
            int sum = 0;

            while (temp > 0) {
                int digit = temp % 10;
                sum += (int) Math.pow(digit, digits);
                temp /= 10;
            }

            if (sum == original) {
                System.out.println(original);
            }
        }
    }
}