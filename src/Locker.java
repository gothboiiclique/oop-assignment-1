public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("a locker number must be positive");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
    }

    public boolean isFree() {
        return owner == null;
    }

    public void put(Student student) {
        if (!isFree() || student.getBagSize() > size) {
            throw new IllegalArgumentException("the bag cannot be put here");
        }
        owner = student;
    }

    public void take() {
        if (isFree()) {
            throw new IllegalArgumentException("the locker is already free");
        }
        owner = null;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    public String getInfo() {
        if (isFree()) {
            return "Locker " + number + " (" + size + " l): free";
        }
        return "Locker " + number + " (" + size + " l): " + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }
}
