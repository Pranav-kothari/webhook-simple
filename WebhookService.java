@Service
public class WebhookService {
    private final RestTemplate restTemplate = new RestTemplate();

    public void generateAndProcess() throws Exception {
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
        Map<String, String> body = Map.of(
            "name", "John Doe",
            "regNo", "REG12347",
            "email", "john@example.com"
        );
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);
        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

        String webhookUrl = (String) response.getBody().get("webhook");
        String accessToken = (String) response.getBody().get("accessToken");

        String solution = solveSqlChallenge();
        sendSolution(webhookUrl, accessToken, solution);
    }

    private String solveSqlChallenge() {
        return "SELECT * FROM users WHERE active = 1;";
    }

    private void sendSolution(String webhookUrl, String accessToken, String solution) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(accessToken);

        Map<String, String> answer = Map.of("sql", solution);
        HttpEntity<Map<String, String>> entity = new HttpEntity<>(answer, headers);

        restTemplate.postForEntity(webhookUrl, entity, Void.class);
    }
}
