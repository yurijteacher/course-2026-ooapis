package ua.com.kneu.unit10.behavioral.strategy;

public class StrategyAdd implements Strategy{
    @Override
    public double execute(double a, double b) {
        return a+b;
    }
}
