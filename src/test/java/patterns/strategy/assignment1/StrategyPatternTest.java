package patterns.strategy.assignment1;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class StrategyPatternTest {

    // Captures whatever gets printed to System.out during a block
    private String captureOutput(Runnable block) {
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(buf));
        try {
            block.run();
        } finally {
            System.setOut(original);
        }
        return buf.toString().trim();
    }

    @Test
    void mallardFliesWithWings() {
        Duck duck = new MallardDuck();
        String output = captureOutput(duck::performFly);
        assertEquals("I'm flying with wings!", output);
    }

    @Test
    void mallardQuacks() {
        Duck duck = new MallardDuck();
        String output = captureOutput(duck::performQuack);
        assertEquals("Quack!", output);
    }

    @Test
    void rubberDuckCannotFly() {
        Duck duck = new RubberDuck();
        String output = captureOutput(duck::performFly);
        assertEquals("I can't fly.", output);
    }

    @Test
    void rubberDuckIsSilent() {
        Duck duck = new RubberDuck();
        String output = captureOutput(duck::performQuack);
        assertEquals("<< Silence >>", output);
    }

    @Test
    void runtimeBehaviorSwap() {
        // The whole point of Strategy: swap behavior at runtime
        Duck mallard = new MallardDuck();

        // starts flying with wings
        String before = captureOutput(mallard::performFly);
        assertEquals("I'm flying with wings!", before);

        // swap to FlyNoWay at runtime
        mallard.setFlyBehavior(new FlyNoWay());

        String after = captureOutput(mallard::performFly);
        assertEquals("I can't fly.", after);
    }

    @Test
    void behaviorsAreInterchangeable() {
        // Any FlyBehavior can be assigned to any Duck — they're just interface references
        Duck rubber = new RubberDuck();
        rubber.setFlyBehavior(new FlyWithWings());  // give a rubber duck wings!

        String output = captureOutput(rubber::performFly);
        assertEquals("I'm flying with wings!", output);
    }
}
