package ProductIDTest;

import Data.ConstructorParameterIsNullException;
import Data.ProductID;
import Data.WrongFormatException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductIDTest {

    @Test
    public void codeIsNullTest() {
        assertThrows(ConstructorParameterIsNullException.class, () -> new ProductID(null));
    }

    @Test
    public void codeIsOkayTest() {
        assertDoesNotThrow(() -> new ProductID("012345678901"));
    }

    @Test
    public void codeIsTooShortTest() {
        assertThrows(WrongFormatException.class, () -> new ProductID("12345678901"));
    }

    @Test
    public void codeIsTooLongTest() {
        assertThrows(WrongFormatException.class, () -> new ProductID("1234567890123"));
    }

    @Test
    public void codeContainsLetterTest() {
        assertThrows(WrongFormatException.class, () -> new ProductID("12345678901A"));
    }

    @Test
    public void codeContainsSymbolTest() {
        assertThrows(WrongFormatException.class, () -> new ProductID("12345678901!"));
    }
}