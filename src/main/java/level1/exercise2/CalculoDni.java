package level1.exercise2;

public class CalculoDni {

    private final String letters = "TRWAGMYFPDXBNJZSQVHLCKE";

    public char calculateLetter(int dniNumber) {
        if (dniNumber < 0  || dniNumber > 99999999){
            throw new IllegalArgumentException(" Invalid DNI");
        }
        int position = dniNumber % 23;
        char dniLetter = letters.charAt(position);
        return dniLetter;
    }
}
