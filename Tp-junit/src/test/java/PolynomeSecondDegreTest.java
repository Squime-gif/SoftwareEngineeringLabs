import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PolynomeSecondDegreTest {

    @Test
    void computeRoots() {
        PolynomeSecondDegre p=new PolynomeSecondDegre(1,1,-2);
        assertArrayEquals(new double[]{-2,1},p.computeRoots());
    }
}