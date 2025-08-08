package org.example.elkapp;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@Component
@RestController("/test")
public class Test {

    @GetMapping("/get")
    public ResponseEntity<?> get(HttpServletRequest request) {
        try {
            log.info("GET METHOD => " +
                    "REMOTE ADDRESS => " + request.getRemoteAddr() +
                    " REMOTE HOST => " + request.getRemoteHost() +
                    " LOCAL PORT => " + request.getLocalPort() +
                    " LOCAL ADDRESS => " + request.getLocalAddr());

            return ResponseEntity.ok(3 / 0); // Bu joyda ArithmeticException bo‘ladi
        } catch (Exception e) {
            log.error("Xatolik yuz berdi: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Xatolik yuz berdi");
        }
    }


    @GetMapping("/getAll")
    public ResponseEntity<?> getAll() {
        log.info("GET ALL METHOD");
        return ResponseEntity.ok("Hello World");
    }
}
