package jar.dto;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/factorial")
    public FactorialResponse factorial(@RequestParam int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return new FactorialResponse(n, fact);
    }

    @GetMapping("/sumOfNaturals")
    public SumOfNaturalsResponse sumOfNaturals(@RequestParam int n) {
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        return new SumOfNaturalsResponse(n, sum);
    }
}