package Data;

import java.util.Objects;

final public class ePrescripCode {
    //Paràmetres a utilitzar
    String ePrescripCode;

    //Constructor
    public ePrescripCode (String ePrescripCode){
        this.ePrescripCode = ePrescripCode;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ePrescripCode that = (ePrescripCode) o;
        return Objects.equals(ePrescripCode, that.ePrescripCode);
    }
}
