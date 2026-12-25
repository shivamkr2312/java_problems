public class LargestOfThree {
    static int largest(int a, int b, int c) {
        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }
        return max;
    }

    public static void main(String[] args) {
        assert largest(7, 12, 9) == 12;
        assert largest(-5, -2, -8) == -2;
        assert largest(4, 4, 1) == 4;
        System.out.println(largest(7, 12, 9));
    }
}
