public class tempratureCoApp {
    private static class TemperatureCo {
        public void printTitle() {
            System.out.println("Temperature Converter");
        }

        public void printCelsius(double celsius) {
            System.out.println("Temperature in Celsius: " + celsius + " °C");
        }

        public double getFreezingPoint() {
            return 32.0;
        }

        public double toFahrenheit(double celsius) {
            return celsius * 9.0 / 5.0 + 32.0;
        }
    }

    public static void main(String[] args) {
        TemperatureCo converter = new TemperatureCo();

        
        double testCelsius = 30.0;

        
        converter.printTitle();
        
        converter.printCelsius(testCelsius);
        
        double freezingPoint = converter.getFreezingPoint();
        System.out.println("Freezing point of water: " + freezingPoint + " °F");
        
        double convertedFahrenheit = converter.toFahrenheit(testCelsius);
        System.out.println(testCelsius + " °C is equal to " + convertedFahrenheit + " °F");
    }
}

    