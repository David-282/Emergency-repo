package sevensegment;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestLedDisplay {

    SevenSegmentDisplay led;

    @BeforeEach
    public void startWithThis(){
        led = new SevenSegmentDisplay();
    }

    @Test
    public void testThatLedIsOffUponCreation(){

        assertFalse (led.getLedOnStatus());

    }

    @Test
    public void testThatTheLastDigitOnTheLed(){
        assertFalse (led.getLedOnStatus());

        led.showLedDisplay("01001101");
        assertTrue(led.getLedOnStatus());

        led.showLedDisplay("01001100");

        assertFalse (led.getLedOnStatus());

    }

    @Test
    public void testExceptionIsThrownIfInputIsLessOrGreaterThanEight(){

        assertFalse (led.getLedOnStatus());


        assertThrows(IllegalArgumentException.class, () -> led.showLedDisplay("0101101"));
        assertThrows(IllegalArgumentException.class, () -> led.showLedDisplay("010111101"));

    }

    @Test
    public void testThatAllInputMustBeZeroOrOne(){

        assertThrows(IllegalArgumentException.class, () -> led.showLedDisplay("10111210"));

    }

    @Test
    public void testThatNullInputThrowsException(){
        assertThrows(IllegalArgumentException.class, () -> led.showLedDisplay(null));
    }

    @Test
    public void testMultipleCallsUpdateStateCorrectly(){

        led.showLedDisplay("11111111");
        assertTrue(led.getLedOnStatus());

        led.showLedDisplay("00000000");
        assertFalse(led.getLedOnStatus());

        led.showLedDisplay("10101011");
        assertTrue(led.getLedOnStatus());
    }

    @Test
    public void testThatAlphabetInputThrowsException(){
        assertThrows(IllegalArgumentException.class, () -> led.showLedDisplay("ABCDEFGH"));
    }

}
