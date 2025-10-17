public class DigitCount {
    public static void main(String[] args) {
        System.out.println(count(2029200029));
    }
    static int count(int n){
        return helper(n, 0);
    }
    private static int helper(int n, int c){
        if (n == 0){
            return c;
        }
        int rem = n % 10;
        if(rem == 0){
            return helper(n/10, ++c); //if we add c++ it won't work.
        }
        return helper(n/10, c);
    }
}
