public class ClimbingStairs {

    public static void main(String[] args) {

        System.out.println(climbingStairs(8));
    }

    public static int climbingStairs(int n) {

        int a = 1;
        int b = 1;
        int c = b;

        for(int i = 1; i < n; i++) {
            b += a;
            a = c;
            c = b;
        }
        return b;
    }
}