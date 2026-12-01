public class Main {
    public static void main(String[] args) throws InterruptedException {
        WeatherStation weatherStation = new WeatherStation();

        CurrentConditionsDisplay currentConditionsDisplay = new CurrentConditionsDisplay();
        TemperatureAlert temperatureAlert = new TemperatureAlert();
        TemperatureStatistics temperatureStatistics = new TemperatureStatistics();

        weatherStation.subscribe(currentConditionsDisplay);
        weatherStation.subscribe(temperatureAlert);
        weatherStation.subscribe(temperatureStatistics);

        System.out.println("Manual tests\n\n");

        weatherStation.setMeasurements(24.5, 65, 1013.2);
        weatherStation.setMeasurements(32.4, 52, 1008.7);

        weatherStation.unsubscribe(currentConditionsDisplay);

        weatherStation.setMeasurements(35.2, 48, 1005.3);

        weatherStation.subscribe(currentConditionsDisplay);

        System.out.println("\n\nAutomatic tests\n\n");

        WeatherDataGenerator weatherDataGenerator = new WeatherDataGenerator();

        temperatureStatistics.reset();

        for (int i = 0; i < 1000; i++) {
            double[] values = weatherDataGenerator.getValues();
            weatherStation.setMeasurements(values[0], values[1], values[2]);
            Thread.sleep(1000);
        }
    }
}
