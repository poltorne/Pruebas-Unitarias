package Data;

import java.util.Objects;

final public class ProductID {
    //Paràmetres necessaris
    private final String productID;

    //Constructor
    public ProductID (String productID) throws WrongFormatException, ConstructorParameterIsNullException{
        this.productID= productID;

        //Excepcions de format: reutilitzem les Excepcions que hem usat en HealthCardID respectant el principi DRY (Don't Repeat Yourself)
        if (!productID.matches("a-zA-Z0-9{16}")){
            throw new WrongFormatException("El formato del codigo es incorrecto");
        }
    }

    public String getProductID() {
        return productID;
    }

    @Override
    public int hashCode() {
        return productID.hashCode();
    }

    @Override
    public String toString() {
        return "ProductID{" + "productID='" + productID + '\'' + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ProductID productID1 = (ProductID) o;
        return Objects.equals(productID, productID1.productID);
    }
}
