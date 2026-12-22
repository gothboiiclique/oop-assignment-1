public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1 || capacity > 1000) {
            throw new IllegalArgumentException("the number of lockers must be 1-1000");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalArgumentException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker put(Student student) {
        if (search(student.getName()) != null) {
            throw new IllegalArgumentException(student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree() && lockers[i].getSize() >= student.getBagSize()) {
                if (best == null || lockers[i].getSize() < best.getSize()) {
                    best = lockers[i];
                }
            }
        }
        if (best == null) {
            throw new IllegalArgumentException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    public Locker take(String name) {
        Locker locker = find(name);
        locker.take();
        return locker;
    }

    public Locker find(String name) {
        Locker locker = search(name);
        if (locker == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        return locker;
    }

    private Locker search(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public void printStatus() {
        for (int i = 0; i < count; i++) {
            System.out.println(lockers[i].getInfo());
        }
    }

    public void printReport() {
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int emptyVolume = 0;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (locker.isFree()) {
                System.out.println(locker.getInfo());
                freeVolume += locker.getSize();
            } else {
                System.out.println(locker.getInfo() + ", empty " + locker.getEmptySpace() + " l");
                occupied++;
                occupiedVolume += locker.getSize();
                emptyVolume += locker.getEmptySpace();
            }
        }
        System.out.println("Occupied lockers: " + occupied + " of " + count);
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume + " l (bags "
                + (occupiedVolume - emptyVolume) + " l, empty " + emptyVolume + " l)");
    }
}
