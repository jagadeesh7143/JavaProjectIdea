import org.junit.Test;
import java.util.Scanner;

public class GameTest {
    @Test
    public void testStartWithQuit() {
        Scanner scanner = new Scanner("4\n");
        Game g = new Game("Tester", "Warrior", 100, 10, 5, scanner);
        g.start(); // should exit without exception
    }
}