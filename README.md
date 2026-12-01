# Weather station

A weather station implementation using the observer pattern.

![Class diagram](class-diagram.png)

## Structure

The `WeatherStation` class is an observable. Its responsibility is to keep track of the current weather information and update all subscribed observers when that information changes.

`CurrentConditionsDisplay`, `TemperatureAlert` and `TemperatureStatistics` are some example observers. Once subscribed, they get an update from the observable when new weather data arrives. They can then use that data however they want. In this case they display the new data, display an optional temperature alert and display temperature statistics respectively.

We achieve loose coupling thanks to clearly separated responsibilities. The observable (`WeatherStation`) only cares about the subscribed observers getting the new information. It doesn't care what the observers do with that information. To achieve that, the observers implement the `WeatherObserver` interface with a uniform `update(temperature, humidity, pressure)` method which the `WeatherStation` calls for each subscribed observer when new data arrives. On the other hand, the observers don't care how the observable itself works. They just know that data arrives through the `update` method that they have to implement and they can do whatever they want with that data.

It is easy to add new observers as they just have to implement the `WeatherObserver` interface with one required method (the `update`). The `WeatherStation` (observable) needs no changes. The new observer just has to subscribe to the station (eg in the `Main` class).

## Possible improvements 

Currently most of the classes need modifications if we want to introduce a new (or remove an old) weather measurement, e.g. precipitation. To fix that, we could create a record-like class to hold the weather measurements. In this case only the record class and observers which depend on the changed measurements have to be edited. To keep things simple, this is not done here.

It could also be possible to define a `WeatherObservable` (abstract) class so that different observables could be created, e.g. with different measurements etc. This class would handle the observers (including subscribing and unsubscribing) as well as sending the updates to them. 

## AI declaration

Absolutely no AI was used for this implementation.
