import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class WeatherValidatorTest {

    private WeatherValidator validator;

    @Before
    public void setUp() {
        validator = new WeatherValidator();
    }

    @Test
    public void testCodigoHttp200EsExitoso() {
        assertTrue(
            "El código HTTP 200 debería considerarse exitoso",
            validator.esCodigoExitoso(200)
        );
    }

    @Test
    public void testCodigoHttp404NoEncontrado() {
        assertTrue(
            "El código HTTP 404 debería identificarse como no encontrado",
            validator.esCodigoNoEncontrado(404)
        );
    }

    @Test
    public void testCiudadValida() {
        assertTrue(
            "La ciudad Madrid debería considerarse válida",
            validator.esCiudadValida("Madrid")
        );
    }

    @Test
    public void testApiKeyVaciaNoEsValida() {
        assertFalse(
            "Una API key vacía no debería ser válida",
            validator.esApiKeyValida("")
        );
    }

    @Test
    public void testTiempoRespuestaAceptable() {
        assertTrue(
            "Un tiempo de respuesta de 500 ms debería considerarse aceptable",
            validator.esTiempoRespuestaAceptable(500)
        );
    }
}