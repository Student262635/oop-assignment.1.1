import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNext()) {
            return;
        }

        int n;
        try {
            n = Integer.parseInt(scanner.next());
        } catch (NumberFormatException e) {
            System.out.println("Error: number of lockers must be an integer");
            return;
        }

        if (n < 1) {
            System.out.println("Error: number of lockers must be positive");
            return;
        }

        Locker[] lockers = new Locker[n];
        for (int i = 0; i < n; i++) {
            if (!scanner.hasNext()) {
                System.out.println("Error: not enough locker sizes");
                return;
            }
            int size;
            try {
                size = Integer.parseInt(scanner.next());
            } catch (NumberFormatException e) {
                System.out.println("Error: a locker size must be an integer");
                return;
            }

            try {
                lockers[i] = new Locker(i + 1, size);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                return;
            }
        }

        for (Locker l : lockers) {
            if (l.isFree()) {
                System.out.println("Locker " + l.getNumber() + " (" + l.getSize() + "l): free");
            } else {
                System.out.println("Locker " + l.getNumber() + " (" + l.getSize() + "l): "
                        + l.getOwner().getName() + ", bag " + l.getOwner().getBagSize() + "l");
            }
        }
    }
}