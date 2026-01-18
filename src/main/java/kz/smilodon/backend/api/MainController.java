package kz.smilodon.backend.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

    @GetMapping("/fibonacci")
    public Long generateWord(@RequestParam Integer n) {
        long start = System.currentTimeMillis();

        long result = fibonacci(n);

        long end = System.currentTimeMillis();
        System.out.printf("Fuggh time: %dms%n", end - start);

        return result;
    }

    private static long fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

}
