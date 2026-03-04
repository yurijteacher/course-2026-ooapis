package ua.com.kneu.unit10.behavioral.strategy;

public class MAin {

    public static void main(String[] args) {

        StrategyAdd add = new StrategyAdd();

        ContextStrategy contextStrategy = new ContextStrategy(add);
        System.out.println(contextStrategy.execute(1, 2));

        StrategySub sub = new StrategySub();
        contextStrategy.setStrategy(sub);
        System.out.println(contextStrategy.execute(1, 2));

    }

}
