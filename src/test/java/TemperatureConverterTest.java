import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TemperatureConverterTest {

    private static final double TOLERANCE = 0.001;

    @Test
    void convertsFreezingPointToFahrenheit() {
        assertEquals(32.0, TemperatureConverter.convertCelsiusToFahrenheit(0), TOLERANCE);
    }

    @Test
    void convertsBoilingPointToFahrenheit() {
        assertEquals(200.0, TemperatureConverter.convertCelsiusToFahrenheit(100), TOLERANCE);
    }

    @Test
    void convertsFreezingPointToCelsius() {
        assertEquals(0.0, TemperatureConverter.convertFahrenheitToCelsius(32), TOLERANCE);
    }

    @Test
    void convertsBoilingPointToCelsius() {
        assertEquals(100.0, TemperatureConverter.convertFahrenheitToCelsius(212), TOLERANCE);
    }

    @Test
    void convertsFreezingPointToKelvin() {
        assertEquals(273.15, TemperatureConverter.convertCelsiusToKelvin(0), TOLERANCE);
    }

    @Test
    void convertsBoilingPointToKelvin() {
        assertEquals(373.15, TemperatureConverter.convertCelsiusToKelvin(100), TOLERANCE);
    }

    @Test
    void convertsNegativeCelsiusToFahrenheit() {
        assertEquals(14.0, TemperatureConverter.convertCelsiusToFahrenheit(-10), TOLERANCE);
    }

    @Test
    void convertsAbsoluteZeroToKelvin() {
        assertEquals(0.0, TemperatureConverter.convertCelsiusToKelvin(-273.15), TOLERANCE);
    }

    @Test
    void convertsMinusFortyWhereCelsiusEqualsFahrenheit() {
        assertEquals(-40.0, TemperatureConverter.convertCelsiusToFahrenheit(-40), TOLERANCE);
    }
}
