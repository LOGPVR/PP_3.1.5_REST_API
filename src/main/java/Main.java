import model.User;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;


public class Main {
    private static final String BASE_URL = "http://94.198.50.185:7081";
    private static final String USERS_PATH = "/api/users";

    public static void main(String[] args) {
        RestTemplate restTemplate = new RestTemplate();
        StringBuilder builderResult = new StringBuilder();

        String getUrl = BASE_URL + USERS_PATH;
        ResponseEntity<String> getResponse = restTemplate.getForEntity(getUrl, String.class);
        String setCookie = getResponse.getHeaders().getFirst(HttpHeaders.SET_COOKIE);
        String cookie = setCookie.split(";", 2)[0].trim();



        String postUrl = BASE_URL + USERS_PATH;
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
        httpHeaders.add(HttpHeaders.COOKIE, cookie);
        User user = new User(3L, "James", "Brown", (byte) 25);
        HttpEntity<User> postEntity = new HttpEntity<>(user, httpHeaders);
        ResponseEntity<String> postRequest = restTemplate.exchange(postUrl, HttpMethod.POST, postEntity, String.class);
        builderResult.append(postRequest.getBody());



        String putUrl = BASE_URL + USERS_PATH;
        user.setName("Thomas");
        user.setLastName("Shelby");
        HttpEntity<User> putEntity = new HttpEntity<>(user, httpHeaders);
        ResponseEntity<String> putResponse = restTemplate.exchange(putUrl, HttpMethod.PUT, putEntity, String.class);
        builderResult.append(putResponse.getBody());


        String deleteUrl = BASE_URL + USERS_PATH + "/" + 3;
        HttpEntity<Void> deleteEntity = new HttpEntity<>(httpHeaders);
        ResponseEntity<String> deleteResponse = restTemplate.exchange(deleteUrl, HttpMethod.DELETE, deleteEntity, String.class);
        builderResult.append(deleteResponse.getBody());


        System.out.println("Результат: " + builderResult.toString() + "\nКоличество символов = " + builderResult.toString().length());

     }
}
