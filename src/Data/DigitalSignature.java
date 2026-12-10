package Data;

import java.util.Arrays;
import java.util.Objects;

final public class DigitalSignature {
    //Paràmetres
    byte[] digitalSignature;

    //Constructor
    public DigitalSignature(byte[] digitalSignature){
        this.digitalSignature = digitalSignature;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DigitalSignature that = (DigitalSignature) o;
        return Objects.deepEquals(digitalSignature, that.digitalSignature);
    }

}
