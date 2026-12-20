public class tempratureCo {


   //no parameter, no return type
    public void printTitle(){
        System.out.println("=======Tempreture Converter======");
    }

    public void printCelsius(double celsius){
        System.out.println("tempreture in clesius;"+celsius);

    }
    public double getFreezingPoint(){
        return 32.0;
    }
    public double toFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }
}