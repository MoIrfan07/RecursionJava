public class Factorial {
    public static void main(String[] args) {
//        funRev(5);
//        fun(5);
        System.out.println(fact(5));
    }
    static void fun(int n){
        if(n == 0){
            return;
        }
        System.out.println(n);
        fun(n-1);
        if (n == 1){
            return;
        }
        System.out.println(n);
    }
    static void funRev(int n){
        if(n == 0){
            return;
        }
        funRev(n-1);
        System.out.println(n);
    }
    static int fact(int n){
        if(n <= 1){
            return 1;
        }
        return n * fact(n - 1);
    }
    static void note(int n){
        if(n == 0){
            return;
        }
        note(--n);
        System.out.println(n);
    }
}
