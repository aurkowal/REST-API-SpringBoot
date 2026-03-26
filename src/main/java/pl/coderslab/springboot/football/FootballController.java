package pl.coderslab.springboot.football;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;

@RestController
@RequestMapping("/football")
public class FootballController {

    private static final String API_KEY
            = "eee5028bd4f1a9645f0de3b18aa4c17c11a0eedd815aeaacf2cae4d5801e8969";
    private static final String API_URL
            = "https://apiv3.apifootball.com/?action=get_countries&APIkey={apiKey}";


    @GetMapping("/countries")
    public String getCountries() {
        RestTemplate restTemplate = new RestTemplate();
        CountryDTO[] forObject = restTemplate.getForObject(API_URL,
                CountryDTO[].class, API_KEY);


        return Arrays.toString(forObject);
    }
}