import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = null;

        while (room == null && scanner.hasNextLine()) {
            try {
                int n = Integer.parseInt(scanner.nextLine().trim());
                String[] sizes = scanner.nextLine().trim().split(" ");
                if (sizes.length != n) {
                    System.out.println("Error: wrong number of sizes");
                    continue;
                }
                LockerRoom newRoom = new LockerRoom(n);
                for (int i = 0; i < n; i++) {
                    newRoom.addLocker(Integer.parseInt(sizes[i]));
                }
                room = newRoom;
                room.printStatus();
            } catch (NumberFormatException e) {
                System.out.println("Error: a number was expected");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        while (scanner.hasNextLine()) {
            String[] words = scanner.nextLine().trim().split(" ");
            if (words[0].equals("exit")) {
                break;
            }
            if (words[0].equals("put") && words.length == 3) {
                put(room, words[1], words[2]);
            } else if (words[0].equals("take") && words.length == 2) {
                take(room, words[1]);
            } else if (words[0].equals("where") && words.length == 2) {
                where(room, words[1]);
            } else if (words[0].equals("status")) {
                room.printStatus();
            } else if (words[0].equals("report")) {
                room.printReport();
            } else if (words[0].equals("day") && words.length == 2) {
                day(words[1]);
            } else {
                System.out.println("Error: unknown command");
            }
        }
    }

    private static void put(LockerRoom room, String name, String size) {
        try {
            Locker locker = room.put(new Student(name, Integer.parseInt(size)));
            System.out.println(name + " -> locker " + locker.getNumber() + " (" + locker.getSize() + " l)");
        } catch (NumberFormatException e) {
            System.out.println("Error: a number was expected");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void take(LockerRoom room, String name) {
        try {
            Locker locker = room.take(name);
            System.out.println(name + " took the bag from locker " + locker.getNumber());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void where(LockerRoom room, String name) {
        try {
            System.out.println(name + ": locker " + room.find(name).getNumber());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void day(String barcode) {
        if (barcode.length() != 6) {
            System.out.println("Error: a barcode must have 6 digits");
            return;
        }
        for (int i = 0; i < 6; i++) {
            if (barcode.charAt(i) < '0' || barcode.charAt(i) > '9') {
                System.out.println("Error: a barcode must have 6 digits");
                return;
            }
        }
        LockerRoom room = new LockerRoom(6);
        int[] sizes = {10, 20, 20, 30, 50, 80};
        for (int i = 0; i < sizes.length; i++) {
            room.addLocker(sizes[i]);
        }
        for (int i = 0; i < 6; i++) {
            int digit = barcode.charAt(i) - '0';
            put(room, "S" + (i + 1), String.valueOf((digit + 1) * 5));
        }
        take(room, "S2");
        take(room, "S5");
        put(room, "S7", "40");
        put(room, "S8", "15");
        room.printReport();
    }
}
