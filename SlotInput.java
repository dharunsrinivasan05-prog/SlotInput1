package hidharun;
import java.util.Scanner;

public class SlotInput {
    public static int getUserSlot() {
        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }

    public static void main(String[] args) {
        int slot = getUserSlot();
        System.out.print(slot);
    }
}