import static org.junit.Assert.*;
import org.junit.Test;

public class HelloWorldTest {

    @Test
    public void testGetGreeting() {
        String expected = "Hello, World!";
        String actual = HelloWorld.getGreeting();
        assertEquals(expected, actual);
    }
}
