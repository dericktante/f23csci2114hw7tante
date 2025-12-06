//76576500
public class Tante12 {
    public static void main(String[] args) {
        int triangle = 0;
        int n = 0;
        int divisorCount = 0;

        while (divisorCount <= 500) {
            n++;
            triangle += n;
            divisorCount = 0;

            for (int j = 1; j * j <= triangle; j++) {
                if (triangle % j == 0) {
                    divisorCount += 2; 
                }
            }
        }

        System.out.println(triangle); 
    }
}
