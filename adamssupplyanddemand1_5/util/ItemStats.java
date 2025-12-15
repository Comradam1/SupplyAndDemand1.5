package me.comradam.adamssupplyanddemand1_5.util;

import net.minecraft.world.item.Item;

public class ItemStats {
    private int count;
    private double intercept;
    private final Item item;
    private double price;
    private final double initPrice;
    private final double slope;

    public ItemStats(Item item, double slope, double intercept) {
        count = 0;
        this.intercept = 64 * intercept;
        this.item = item;
        this.price = this.intercept;
        initPrice = this.price;
        this.slope = 64 * -slope;
    }

    public void increaseCount(int n) {
        count += n;
    }

    public void setCount(int n) {
        count = n;
    }

    public int getCount() {
        return count;
    }

    public double getIntercept() {
        return intercept;
    }

    public void setIntercept(double n) {
        intercept = n;
    }

    public void shiftIntercept(double n) {
        intercept += n;
    }

    public Item getItem() {
        return item;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double n) {
        price = n;
    }

    public double getInitPrice() {
        return initPrice;
    }

    public double getSlope() {
        return slope;
    }
}
