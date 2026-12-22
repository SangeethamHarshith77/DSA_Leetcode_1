class Climbingstairs {
    public int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }

        int a = 1, b = 2;

        for (int i = 3; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }

        return b;
    }
}

public class Climbingstairs {
    public static void main(String[] args) {
        Climbingstairs obj = new Climbingstairs();

        System.out.println(obj.climbStairs(5));
    }
}




