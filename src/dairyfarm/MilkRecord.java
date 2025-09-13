package dairyfarm;

import java.time.LocalDate;

public class MilkRecord {
    private int cattleId;
    private LocalDate date;
    private double quantity;

    public MilkRecord(int cattleId, LocalDate date, double quantity) {
        this.cattleId = cattleId;
        this.date = date;
        this.quantity = quantity;
    }

    public int getCattleId() { return cattleId; }
    public void setCattleId(int cattleId) { this.cattleId = cattleId; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public double getQuantity() { return quantity; }
    public void setQuantity(double quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return "Cattle ID: " + cattleId + ", Date: " + date + ", Quantity: " + quantity + " liters";
    }
} 