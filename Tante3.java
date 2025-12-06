//6857
public class Tante3 {
    public static void main(String[] args) {
        long target = 600851475143L;
        int limit = (int) Math.sqrt(target) + 1;

        boolean[] isComposite = new boolean[limit];
        
        // Sieve of Eratosthenes
        for (int i = 2; i * i < limit; i++) {
            if (!isComposite[i]) {
                for (int j = i * i; j < limit; j += i) {
                    isComposite[j] = true;
                }
            }
        }

        int largestPrimeFactor = 0;
        // Loops backwards to get largest prime factor first
        for (int i = limit - 1; i >= 2; i--) {
            if (!isComposite[i] && target % i == 0) {
                largestPrimeFactor = i;
                break;
            }
        }

        System.out.println(largestPrimeFactor);
    }
}
