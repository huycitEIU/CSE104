public class Test {
    public static void main(String[] args) {
        Integer m1 = 100;
        Integer n1 = 100;
        Integer m2 = 200;
        Integer n2 = 200;
        System.out.println(m2);
        System.out.println(n2);
    }
    private static long nThFibonacci(int n) {
        long f0 = 0;
        long f1 = 1;
        long f2 = 1;
        for (int i = 3; i <= n; i++) {
            f0 = f1;
            f1 = f2;
            f2 = f1 + f0;
        }
        return f2;
    }
}
// 1 1 2 3 5 8 13 ...
