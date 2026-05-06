package models;

public class Student extends User {

    private String department;
    private int year;
    private int borrowingLimit;
    private int currentBorrowCount;

    public Student(String userId, String name,
                   String username, String password,
                   String department, int year) {
        super(userId, name, username, password, "STUDENT");
        this.department = department;
        this.year = year;
        this.borrowingLimit = 3;
        this.currentBorrowCount = 0;
    }

    public String getDepartment() { return department; }
    public int getYear() { return year; }
    public int getBorrowingLimit() { return borrowingLimit; }
    public int getCurrentBorrowCount() { return currentBorrowCount; }

    public boolean canBorrow() {
        return currentBorrowCount < borrowingLimit;
    }

    public void incrementBorrowCount() { currentBorrowCount++; }
    public void decrementBorrowCount() { currentBorrowCount--; }

    @Override
    public String toString() {
        return getName() + " | " + department +
                " | Year " + year +
                " | Books: " + currentBorrowCount +
                "/" + borrowingLimit;
    }
}