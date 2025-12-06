//837799
public class Tante14 {
    public static void main(String[] args) {
        int bestStart = 0;      
        int longestChain = 0;   

        for (int i = 1_000_000; i > 500_000; i--) {
            int chainLength = 1;
            long current = i;

            while (current > 1) {
                if (current % 2 == 0) {
                    current = current / 2;
                } else {
                    current = 3 * current + 1;
                }
                chainLength++;
            }

            if (chainLength > longestChain) {
                longestChain = chainLength;
                bestStart = i;
            }
        }

        System.out.println(bestStart); 
    }
}
