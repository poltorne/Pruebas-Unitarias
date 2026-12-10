package Data;

import java.util.Objects;

final public class ProductID {
    //Paràmetres necessaris
    private final String productID;

    //Constructor
    public ProductID (String productID){
        this.productID= productID;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ProductID productID1 = (ProductID) o;
        return Objects.equals(productID, productID1.productID);
    }

}
