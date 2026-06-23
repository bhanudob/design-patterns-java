package patterns.strategy.assignment1;

// TODO: extend Duck
public class RubberDuck  extends Duck              {

    public RubberDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new MuteQuack();
        // TODO: assign flyBehavior  = new FlyNoWay()
        // TODO: assign quackBehavior = new MuteQuack()
        //       (rubber ducks squeak but we haven't made Squeak yet — MuteQuack for now)

    }

    @Override
    public void display() {
        System.out.println("I'm a rubber duck.");
    }
}
