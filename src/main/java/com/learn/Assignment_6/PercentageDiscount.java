package com.learn.Assignment_6;

public class PercentageDiscount implements Discount {
    private double percentage;

    public PercentageDiscount(double percentage) {
        this.percentage = percentage;
    }

    public double apply(double totalAmount) {
        return totalAmount - (totalAmount * percentage / 100);
    }
}