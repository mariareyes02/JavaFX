package com.example;

public class Calcu {
    private double total;

    public void Addition(double numbero) {
        this.total += numbero;
    }

    public double Total() {
        return this.total;
    }

    public void Subtraction(double numbero) {
        this.total -= numbero;
    }
    
    public void Multiplication(double numbero) {
        this.total *= numbero;
    }

    public void Division(double numbero) {
        if (numbero != 0) {
            this.total /= numbero;
        }
        else {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
    }

    public void Modulus(double numbero) {
        if (numbero != 0) {
            this.total %= numbero;
        }
        else {
            throw new ArithmeticException("Modulus by zero is not allowed.");
        }
    }
}
