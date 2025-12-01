package gr.aueb.cf.cf9.exercises;

public class Askisi5_2 {
    public static void main(String[] args) {
       double FarenheitTemperature = convertToFarenheit(32);

    }

    public static double convertToFarenheit(double temperature){
        double tempFarenheit = 0;
        tempFarenheit =  (9.0/5.0)*temperature + 32.0;
        double checkCelsius = (tempFarenheit - 32.0) * 5.0 / 9.0;
        if (Math.abs(checkCelsius - temperature) > 1e-9) {
            System.out.println("Conversion check failed!");
            return -1d;
        }
        else{
            System.out.println("Conversion succeeded...");
            return temperature;
        }
    }
}
