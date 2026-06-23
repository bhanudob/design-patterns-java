package patterns.strategy.assignment1;

// TODO: implement QuackBehavior
public class MuteQuack    implements QuackBehavior               {
    @Override
    public void quack() {
        System.out.println("<< Silence >>");
    }

    // TODO: implement quack() — print "<< Silence >>"

}
