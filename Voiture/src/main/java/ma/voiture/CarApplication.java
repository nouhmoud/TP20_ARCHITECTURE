package ma.voiture;

import ma.voiture.Repository.CarRepository;
import ma.voiture.entities.Car;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@EnableDiscoveryClient
@EnableFeignClients
@SpringBootApplication
public class CarApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CarRepository carRepository) {
        return args -> {
            // Utilisation du constructeur (Solution 1) ou Builder (Solution 2)
            // Assurez-vous que l'ordre des arguments correspond à votre constructeur Car
            carRepository.save(new Car(null, "Toyota", "A-2536", "Yaris", 1L));
            carRepository.save(new Car(null, "Renault", "B-6548", "Clio", 2L));
            carRepository.save(new Car(null, "Ford", "C-9874", "Fiesta", 1L));

            System.out.println("Données insérées avec succès !");
        };
    }

    @Bean
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(5000);
        requestFactory.setReadTimeout(5000);
        restTemplate.setRequestFactory(requestFactory);
        return restTemplate;
    }
}