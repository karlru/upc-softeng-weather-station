import java.util.ArrayList;
import java.util.List;

public class WeatherStation {
    private final List<WeatherObserver> observers = new ArrayList<>();

    private double currentTemperature;
    private double currentHumidity;
    private double currentPressure;

    public void subscribe(WeatherObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(WeatherObserver observer) {
        observers.remove(observer);
    }

    public void setMeasurements(double temperature, double humidity, double pressure) {
        currentTemperature = temperature;
        currentHumidity = humidity;
        currentPressure = pressure;

        updateObservers();
    }

    private void updateObservers() {
        for (WeatherObserver observer : observers) {
            observer.update(currentTemperature, currentHumidity, currentPressure);
        }
    }
}
