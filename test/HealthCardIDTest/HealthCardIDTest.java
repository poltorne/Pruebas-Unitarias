package HealthCardIDTest;

import Data.ConstructorParameterIsNullException;
import Data.HealthCardID;
import Data.WrongFormatException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HealthCardIDTest {

    @Test
    public void codeIsNullTest() throws ConstructorParameterIsNullException{
        assertThrows(ConstructorParameterIsNullException.class, ()-> new HealthCardID(null));
    }//Comprovem que salti l'excepció

    @Test
    public void codeIsOkayTest(){
        assertDoesNotThrow(() -> new HealthCardID("123456789abcdefg"));
    }//Només reb com a paràmetre una acció i identifica si tira alguna excepció o no

    @Test
    public void codeHasWrongFormatTest()throws WrongFormatException{
        assertThrows(WrongFormatException.class, () -> new HealthCardID("1234567890.;-!'¡"));
    }

    @Test
    public void codeIsTooShortTest(){
        assertThrows(WrongFormatException.class, () -> new HealthCardID("123456"));
    }

    @Test
    public void codeIsTooLongTest() {
        assertThrows(WrongFormatException.class, () -> new HealthCardID("1234567812345672345678"));
    }


}
