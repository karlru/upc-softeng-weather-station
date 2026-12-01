public class TemperatureStatistics implements WeatherObserver {
    private double minimumTemperature;
    private double maximumTemperature;
    private double averageTemperature;
    private int numberOfMeasurements;

    private void updateValues(double newTemperature) {
        if (numberOfMeasurements == 0 || newTemperature < minimumTemperature) {
            minimumTemperature = newTemperature;
        }
        if (numberOfMeasurements == 0 || newTemperature > maximumTemperature) {
            maximumTemperature = newTemperature;
        }
        averageTemperature += (newTemperature - averageTemperature) / (numberOfMeasurements + 1);
        numberOfMeasurements += 1;
    }

    private void displayValues() {
        System.out.println("Temperature statistics:");
        System.out.println("Minimum temperature: " + minimumTemperature);
        System.out.println("Maximum temperature: " + maximumTemperature);
        System.out.println("Average temperature: " + averageTemperature);
        System.out.println("Number of measurements received: " + numberOfMeasurements);
    }

    @Override
    public void update(double temperature, double humidity, double pressure) {
        updateValues(temperature);
        displayValues();
    }

    public void reset() {
        minimumTemperature = 0;
        maximumTemperature = 0;
        averageTemperature = 0;
        numberOfMeasurements = 0;
    }
}
