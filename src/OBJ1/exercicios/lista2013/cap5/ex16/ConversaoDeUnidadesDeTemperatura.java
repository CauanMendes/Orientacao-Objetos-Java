package exercicios.lista2013.cap5.ex16;

public class ConversaoDeUnidadesDeTemperatura {
    
    private ConversaoDeUnidadesDeTemperatura(){}
    
    public static double celsiusForFahrenheit(double c){
        return 9 * c / 5 + 32;
    }
    public static double fahrenheitForCelsius(double f){
        return (f - 32) * (5.0 / 9.0);
    }
    public static double celsiusForKelvin(double c){
        return c + 273.15;
    }
    
    public static double kelvinForCelsius(double k){
        return k - 273.15;
    }
    
    public static double celsiusForReaumur(double c){
        return c * 4.0/5.0;
    }
    
    public static double reaumurForCelsius(double r){
        return r * 5.0/4.0;
    }
    
    public static double kelvinForRankine(double k){
        return k * 1.8;
    }
    
    public static double rankineForKelvin(double r){
        return r /1.8;
    }
    
     public static double fahrenheitForKelvin(double f) {
        return celsiusForKelvin(fahrenheitForCelsius(f));
    }

    public static double kelvinForFahrenheit(double k) {
        return celsiusForFahrenheit(kelvinForCelsius(k));
    }

    public static double fahrenheitForReaumur(double f) {
        return celsiusForReaumur(fahrenheitForCelsius(f));
    }

    public static double reaumurForFahrenheit(double r) {
        return celsiusForFahrenheit(reaumurForCelsius(r));
    }

    public static double rankineForFahrenheit(double r) {
        return celsiusForFahrenheit(rankineForCelsius(r));
    }

    public static double fahrenheitForRankine(double f) {
        return kelvinForRankine(fahrenheitForKelvin(f));
    }

    public static double kelvinForReaumur(double k) {
        return celsiusForReaumur(kelvinForCelsius(k));
    }

    public static double reaumurForKelvin(double r) {
        return celsiusForKelvin(reaumurForCelsius(r));
    }

    public static double celsiusForRankine(double c) {
        return kelvinForRankine(celsiusForKelvin(c));
    }

    public static double rankineForCelsius(double r) {
        return kelvinForCelsius(rankineForKelvin(r));
    }

    public static double rankineForReaumur(double r) {
        return celsiusForReaumur(rankineForCelsius(r));
    }

    public static double reaumurForRankine(double r) {
        return kelvinForRankine(celsiusForKelvin(reaumurForCelsius(r)));
    }
}
