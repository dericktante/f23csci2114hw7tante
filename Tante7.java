//104743
public class Tante7 {
        public static void main(String[] args) {
            int target = 10001;  
            int count = 1;        
            int number = 2;
    
            while (count < target) {
                number++;
                if (isPrime(number)) {
                    count++;
                }
            }
    
            System.out.println(number); 
        }
        public static boolean isPrime(int n) {
            if (n < 2) 
                return false;
            if (n == 2) 
                return true;
            if (n % 2 == 0) 
                return false;
            
            for (int i = 3; i * i <= n; i += 2) {
                if (n % i == 0) {
                    return false;
                }
            }
            return true;
        }
    }  

