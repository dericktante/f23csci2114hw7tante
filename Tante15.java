//137846528820
public class Tante15 {
    public static void main(String[] args) {
        long result = 1;
        int n = 40;
        int k = 20;

        for (int i = 1; i <= k; i++) {
            result = result * (n - k + i) / i;
        }

        System.out.println(result); 
    }
}
