package s1_t4_l2_ex6;


public class ThrowException {
    private int[] numberArray ={10, 50, 100};

    public int getNumber(int index) throws IndexOutOfBoundsException {
        return numberArray[index];
    }
}
