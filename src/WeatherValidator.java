public class WeatherValidator {

    public boolean esCodigoExitoso(int codigoHttp) {
        return codigoHttp == 200;
    }

    public boolean esCodigoNoEncontrado(int codigoHttp) {
        return codigoHttp == 404;
    }

    public boolean esCiudadValida(String ciudad) {
        return ciudad != null && !ciudad.trim().isEmpty();
    }

    public boolean esApiKeyValida(String apiKey) {
        return apiKey != null && !apiKey.trim().isEmpty();
    }

    public boolean esTiempoRespuestaAceptable(long tiempoMs) {
        return tiempoMs > 0 && tiempoMs < 1000;
    }
}