public class Locker {
    private final int number;
    private final int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("Error: locker number must be positive");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Error: a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        this.owner = null;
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

    public boolean isFree() {
        return owner == null;
    }

    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Error: invalid student");
        }
        if (!isFree()) {
            throw new IllegalStateException("Error: locker " + number + " is already occupied");
        }
        if (size < student.getBagSize()) {
            throw new IllegalArgumentException("Error: bag does not fit in locker " + number);
        }
        this.owner = student;
    }

    public Student take() {
        if (isFree()) {
            throw new IllegalStateException("Error: locker " + number + " is already free");
        }
        Student previous = this.owner;
        this.owner = null;
        return previous;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }
}