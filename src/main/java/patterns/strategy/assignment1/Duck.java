package patterns.strategy.assignment1;

public abstract class Duck {

    protected FlyBehavior flyBehavior;
    protected QuackBehavior quackBehavior;

    // TODO: declare two protected fields:
    //   flyBehavior   of type FlyBehavior
    //   quackBehavior of type QuackBehavior


    public void performFly() {
        // TODO: delegate to flyBehavior — call its fly() method
        flyBehavior.fly();

    }

    public void performQuack() {
        // TODO: delegate to quackBehavior — call its quack() method
         quackBehavior.quack();
    }



    // TODO: write method setFlyBehavior(FlyBehavior fb)
    //       assign the parameter to flyBehavior field

    public void setFlyBehavior(FlyBehavior flyBehavior) {
        this.flyBehavior = flyBehavior;
    }

    public void setQuackBehavior(QuackBehavior quackBehavior) {
        this.quackBehavior = quackBehavior;
    }

    // TODO: write method setQuackBehavior(QuackBehavior qb)
    //       assign the parameter to quackBehavior field


    // Every duck looks different — subclasses must implement this
    public abstract void display();

    public void swim() {
        System.out.println("All ducks float, even decoys!");
    }
}
