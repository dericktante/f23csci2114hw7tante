//142913828922
public class Tante10 {
    public static void main(String[] args) {
        int limit = 2000000;
        long sum = 0;

        for (int n = 2; n < limit; n++) {
            if (isPrime(n)) {
                sum += n;
            }
        }

        System.out.println(sum); 
    }

    
    static boolean isPrime(int n) {
        if (n < 2) 
            return false;
        if (n == 2) 
            return true;
        if (n % 2 == 0) 
            return false;

        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) 
                return false;
        }
        return true;
    }
}
