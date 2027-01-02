import java.util.Scanner;

public class RecursiveRemoveCharacter {
    static void remove(String s, char target, int index,
                       StringBuilder result) {
        if (index == s.length()) {
            return;
        }
        if (s.charAt(index) != target) {
            result.append(s.charAt(index));
        }
        remove(s, target, index + 1, result);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String target = sc.nextLine();
        if (s.length() > 500 || target.length() != 1) {
            System.out.println("Invalid input");
            return;
        }

        StringBuilder result = new StringBuilder();
        remove(s, target.charAt(0), 0, result);
        System.out.println(result);
    }
}
