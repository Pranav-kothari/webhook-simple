@SpringBootApplication
public class WebhookApp {
    public static void main(String[] args) {
        SpringApplication.run(WebhookApp.class, args);
    }

    @Bean
    CommandLineRunner run(WebhookService service) {
        return args -> service.generateAndProcess();
    }
}
