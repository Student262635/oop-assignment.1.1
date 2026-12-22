import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LockerRoom room = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};
        for (int size : sizes) {
            try {
                room.addLocker(size);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }

        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] words = line.split("\\s+");
            String command = words[0];

            switch (command) {
                case "put" -> {
                    if (words.length != 3) {
                        System.out.println("Error: invalid put command");
                        break;
                    }
                    String name = words[1];
                    int size;
                    try {
                        size = Integer.parseInt(words[2]);
                    } catch (NumberFormatException e) {
                        System.out.println("Error: bag size must be an integer");
                        break;
                    }
                    try {
                        Student student = new Student(name, size);
                        System.out.println(room.put(student));
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "take" -> {
                    if (words.length != 2) {
                        System.out.println("Error: invalid take command");
                        break;
                    }
                    System.out.println(room.take(words[1]));
                }
                case "status" -> System.out.println(room.status());
                case "where" -> {
                    if (words.length != 2) {
                        System.out.println("Error: invalid where command");
                        break;
                    }
                    System.out.println(room.where(words[1]));
                }
                case "report" -> System.out.println(room.report());
                default -> System.out.println("Error: unknown command");
            }
        }
    }

}