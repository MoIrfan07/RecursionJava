public class DigitsSum {
    public static void main(String[] args) {
        int ans = SumOfDigits(10);
        System.out.println(ans);
    }
    static int SumOfDigits(int n){
        if(n < 10){
            return n;
        }
        return (n % 10) + SumOfDigits(n / 10);
    }
}
