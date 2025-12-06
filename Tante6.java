//25164150
public class Tante6 {
    public static void main(String[] args) {
        int sum = 0;
        int squareOfSum = 0;
        int sumOfSquares = 0;
        for(int i = 1; i <= 100; i++){
            sum += i;
        }
        squareOfSum = square(sum);

        for(int j = 1; j <= 100; j++){
            sumOfSquares += square(j);
        }

        int finalResult = squareOfSum - sumOfSquares;
        System.out.println(finalResult);
       
    }

    public static  int square(int num){
        int result = num * num;
        return result;
    }
}
