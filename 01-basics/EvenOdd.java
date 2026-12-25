public class EvenOdd {
    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        assert isEven(0);
        assert isEven(12);
        assert isEven(-4);
        assert !isEven(-7);
        System.out.println(isEven(12) ? "Even" : "Odd");
    }
}
