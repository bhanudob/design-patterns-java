package patterns.strategy.assignment1;

// TODO: extend Duck
public class MallardDuck   extends Duck             {

    public MallardDuck() {
        flyBehavior = new FlyWithWings();
        quackBehavior = new Quack();
        // TODO: assign flyBehavior  = new FlyWithWings()
        // TODO: assign quackBehavior = new Quack()

    }

    @Override
    public void display() {
        System.out.println("I'm a real Mallard duck.");
    }
}
