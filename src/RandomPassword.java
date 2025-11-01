import java.util.*;
public class RandomPassword {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rnd = new Random();
        System.out.println("===Simple Password Generator===");
        System.out.println("Enter Your Name:");
        String name = input.nextLine();
        if (name.isEmpty()) {
            name = "user";
        }
        System.out.println("Enter Your Password Length:");
        String text = input.nextLine();
        int length;
        if (text.isEmpty()) {
            length = 12;
        } else  {
            length = Integer.parseInt(text);
        }
        String letters = "abcdefghijklmnoöprsştuüvwxyz0123456789";
        String password = "";

        password += name.charAt(0);

        for (int i = 0; i < length -2; i++) {
            int r = rnd.nextInt(letters.length());
            password += letters.charAt(r);
        }
        if (password.length() > 8) {
            int pos = rnd.nextInt(password.length()-1);
            password = password.substring(0, pos) + "." + password.substring(pos);
        }
        System.out.println("Your Password: " + password);
    }
}