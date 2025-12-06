//906609
public class Tante4 {
    public static void main(String[] args) {
        int maxPal = 0;
        int factorA = 0;
        int factorB = 0;

        for (int i = 999; i >= 100; i--) {
            for (int j = i; j >= 100; j--) { 
                int product = i * j;

                if (product <= maxPal) {
                    break; 
                }

                if (isPalindrome(product)) {
                    maxPal = product;
                    factorA = i;
                    factorB = j;
                }
            }
        }

        System.out.println(maxPal);
    }

    private static boolean isPalindrome(int n) {
        int original = n;
        int reversed = 0;

        while (n > 0) {
            int digit = n % 10;          
            reversed = reversed * 10 + digit; 
            n /= 10;                     
        }
        return original == reversed;
    }
}
