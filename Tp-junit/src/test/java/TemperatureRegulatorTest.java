import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TemperatureRegulatorTest {

    @Test
    void compute() {
        TemperatureRegulator TR=new TemperatureRegulator();
        TemperatureRegulator.Action result=TR.compute(24.0,22.0);
        assertEquals(TemperatureRegulator.Action.COOL, result);



    }
}