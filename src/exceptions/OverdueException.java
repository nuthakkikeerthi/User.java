package exceptions;

public class OverdueException extends Exception {

    private long daysOverdue;
    private double fineAmount;

    public OverdueException(long daysOverdue, double fineAmount) {
        super("Book returned " + daysOverdue +
                " days late! Fine amount: Rs." + fineAmount);
        this.daysOverdue = daysOverdue;
        this.fineAmount = fineAmount;
    }

    public long getDaysOverdue() { return daysOverdue; }
    public double getFineAmount() { return fineAmount; }
}