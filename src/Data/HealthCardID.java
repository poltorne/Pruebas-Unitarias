package Data;

//Aquesta classe representa el número de la tarjeta sanitària (26 caràcter alfanumèrics)
//S'utilitza per recuperar la història clínica i la prescripció mèdica d'un pacient i per a validar
//la informació del pacient un cop actualitzada i també per a l'agenda de visites

//es final perque un cop crees la instancia no la pots canviar
final public class HealthCardID {
    //Atributs necessaris
    private final String personalID;
    //Constructor
    public HealthCardID(String code) throws ConstructorParameterIsNullException, WrongFormatException{
        this.personalID = code;
        //Comprobar que el id no sea null
        if (code == null){
            throw new ConstructorParameterIsNullException("El id no puede ser NULL");
        }

        if (code.length() != 16){
            throw new WrongFormatException("El id tiene que tener exactamente 16 caracteres");
        }
        //Esto lo ha hecho la IA que indica como tiene que ser el formato (letras min y mayus de la a a la z y 16 caracteres)
        //if (!code.matches("[a-zA-Z0-9]{16}")) {
        //    throw new WrongFormatException("El id debe tener 16 caracteres alfanuméricos");
        //}
    }

    //Getter del id
    public String getPersonalID() { return personalID; }

    //No es posa @Override per què hi hagi una intefície sino perquè heretem aquests mètodes de la classe pare Object
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        //Convertim o en tipus HealthCardID per saber si son iguals o no
        HealthCardID hcardID = (HealthCardID) o;
        return personalID.equals(hcardID.personalID);
    }
    @Override
    public int hashCode() { return personalID.hashCode(); }

    @Override
    public String toString() {
        return "HealthCardID{" + "personal code='" + personalID + '\'' + '}';
    }
}