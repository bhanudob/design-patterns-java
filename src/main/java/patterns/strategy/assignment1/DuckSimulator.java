package patterns.strategy.assignment1;

public class DuckSimulator {

    public static void main(String[] args) {

        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performFly();
        mallard.performQuack();

        System.out.println("---");

        Duck rubber = new RubberDuck();
        rubber.display();
        rubber.performFly();
        rubber.performQuack();

        System.out.println("---");

        // BONUS: swap behavior at runtime — no subclass change needed
        // TODO: call mallard.setFlyBehavior(new FlyNoWay())
        // TODO: call mallard.performFly() — behavior changed at runtime!
    }
}

/*
 * Expected output:
 *
 * I'm a real Mallard duck.
 * I'm flying with wings!
 * Quack!
 * ---
 * I'm a rubber duck.
 * I can't fly.
 * << Silence >>
 * ---
 * I can't fly.
 */
