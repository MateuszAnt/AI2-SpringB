package LAB_B.Classes;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.time.LocalDateTime;

@RepositoryRestResource(collectionResourceRel = "weatherData", path = "weather-data")
public interface WeatherForecastRepository extends JpaRepository<WeatherForecast, Integer> {
    Page<WeatherForecast> findByTimestampAndLocation(LocalDateTime timestamp, Location location, Pageable pageable);
}
