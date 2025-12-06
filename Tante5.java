//232792560
public class Tante5 {
    public static void main(String[] args) {
        int number = 20; 

        while (true) {
            int count = 0;

            for (int i = 1; i <= 20; i++) {
                if (number % i == 0) {
                    count++;
                } else {
                    break; 
                }
            }

            if (count == 20) {
                System.out.println(number);
                break;
            }

            number++; 
        }
    }
}

