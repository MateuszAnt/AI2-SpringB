package LAB_B.Classes;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class WeatherForecast {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;

    private LocalDateTime timestamp;
    private Double  temperature;
    private Double humidity;
    private Double pressure;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    public WeatherForecast() {}

    public WeatherForecast(LocalDateTime timestamp, Double temperature,  Double humidity, Double pressure, Location location) {
        this.timestamp = timestamp;
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getHumidity() {
        return humidity;
    }

    public void setHumidity(Double humidity) {
        this.humidity = humidity;
    }

    public Double getPressure() {
        return pressure;
    }

    public void setPressure(Double pressure) {
        this.pressure = pressure;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

}


