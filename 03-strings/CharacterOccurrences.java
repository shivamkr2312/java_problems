import java.util.Scanner;

public class CharacterOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String targetLine = sc.nextLine();

        if (targetLine.length() != 1) {
            System.out.println("Invalid target");
        } else {
            char target = targetLine.charAt(0);
            int count = 0;

            for (int i = 0; i < text.length(); i++) {
                if (text.charAt(i) == target) {
                    count++;
                }
            }
            System.out.println(count);
        }
        sc.close();
    }
}
