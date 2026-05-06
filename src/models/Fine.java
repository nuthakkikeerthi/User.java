package models;

public class Fine {

    private String fineId;
    private String transactionId;
    private String studentId;
    private long daysOverdue;
    private double fineAmount;
    private boolean isPaid;

    public static final double RATE_PER_DAY = 5.0;

    public Fine(String fineId, String transactionId,
                String studentId, long daysOverdue) {
        this.fineId = fineId;
        this.transactionId = transactionId;
        this.studentId = studentId;
        this.daysOverdue = daysOverdue;
        this.fineAmount = daysOverdue * RATE_PER_DAY;
        this.isPaid = false;
    }

    public String getFineId() { return fineId; }
    public String getTransactionId() { return transactionId; }
    public String getStudentId() { return studentId; }
    public long getDaysOverdue() { return daysOverdue; }
    public double getFineAmount() { return fineAmount; }
    public boolean isPaid() { return isPaid; }

    public void markAsPaid() { this.isPaid = true; }

    @Override
    public String toString() {
        return "Fine: Rs." + fineAmount +
                " for " + daysOverdue + " days overdue" +
                " | Paid: " + isPaid;
    }
}