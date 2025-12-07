package s1_t4_l1_ex2;

public class IdCalculation {



    public char calculator(int idNumber) throws IllegalArgumentException {
        int module = 0;
        char validLetter = ' ';
        String idLetters = "TRWAGMYFPDXBNJZSQVHLCKE";

        module = idNumber % 23;
        validLetter = idLetters.charAt(module);

        return validLetter;
    }
}
