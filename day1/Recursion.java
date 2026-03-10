public class Recursion {
    public static void main(String[] args){
        System.out.println(factR(5));
        System.out.println(fibR(4));
        System.out.println(tribR(5));
    }
    static int factR(int n) {
        if (n == 1) {
            return 1;
        }
        return n * factR(n - 1);
    }
    static int fibR(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        return fibR(n - 1) + fibR(n - 2);
    }
    static int tribR(int n) {
        if (n == 0)
            return 0;
        if (n == 1 || n == 2)
            return 1;
        return tribR(n - 1) + tribR(n - 2) + tribR(n - 3);
    }

}