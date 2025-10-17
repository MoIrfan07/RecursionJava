public class DigitsProduct {
    public static void main(String[] args) {
        int ans = ProductOfDigits(13);
        System.out.println(ans);
    }
    static int ProductOfDigits(int n){
        if(n < 10){
            return n;
        }
        return (n % 10) * ProductOfDigits(n / 10);
    }
}
