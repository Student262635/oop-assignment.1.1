public class LockerRoom {
    private final Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Error: capacity must be at least 1");
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }

    public int getCount() {
        return count;
    }

    public void addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalStateException("Error: locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public String put(Student student) {
        if (student == null) {
            return "Error: invalid student";
        }
        if (findLockerByStudentName(student.getName()) != null) {
            return "Error: " + student.getName() + " already has a locker";
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                if (best == null
                        || current.getSize() < best.getSize()
                        || (current.getSize() == best.getSize() && current.getNumber() < best.getNumber())) {
                    best = current;
                }
            }
        }

        if (best == null) {
            return "Error: no free locker for " + student.getName();
        }

        best.put(student);
        return student.getName() + " -> locker " + best.getNumber() + " (" + best.getSize() + "l)";
    }

    public String take(String name) {
        Locker locker = findLockerByStudentName(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        int lockerNumber = locker.getNumber();
        locker.take();
        return name + " took the bag from locker " + lockerNumber;
    }

    public Locker findLockerByStudentName(String name) {
        if (name == null) {
            return null;
        }
        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();
            if (owner != null && owner.getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public String status() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree()) {
                sb.append("Locker ").append(l.getNumber())
                        .append(" (").append(l.getSize()).append("l): free");
            } else {
                sb.append("Locker ").append(l.getNumber())
                        .append(" (").append(l.getSize()).append("l): ")
                        .append(l.getOwner().getName()).append(", bag ")
                        .append(l.getOwner().getBagSize()).append("l");
            }
            if (i < count - 1) {
                sb.append(System.lineSeparator());
            }
        }
        return sb.toString();
    }
    public String where(String name) {
        Locker locker = findLockerByStudentName(name);
        if (locker == null) {
            return "Error: " + name + " has no locker";
        }
        return name + ": locker " + locker.getNumber();
    }

    public String report() {
        StringBuilder sb = new StringBuilder();
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyInOccupied = 0;

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree()) {
                sb.append("Locker ").append(l.getNumber())
                        .append(" (").append(l.getSize()).append("l): free");
                freeVolume += l.getSize();
            } else {
                int bag = l.getOwner().getBagSize();
                int empty = l.getEmptySpace();
                sb.append("Locker ").append(l.getNumber())
                        .append(" (").append(l.getSize()).append("l): ")
                        .append(l.getOwner().getName()).append(", bag ")
                        .append(bag).append("l, empty ")
                        .append(empty).append("l");
                occupiedCount++;
                occupiedVolume += l.getSize();
                bagsVolume += bag;
                emptyInOccupied += empty;
            }
            sb.append(System.lineSeparator());
        }

        sb.append(System.lineSeparator());
        sb.append("Occupied lockers: ").append(occupiedCount).append(" of ").append(count)
                .append(System.lineSeparator());
        sb.append("Free volume: ").append(freeVolume).append("l")
                .append(System.lineSeparator());
        sb.append("Occupied volume: ").append(occupiedVolume).append("l (bags ")
                .append(bagsVolume).append("l, empty ").append(emptyInOccupied).append("l)");

        return sb.toString();
    }
}