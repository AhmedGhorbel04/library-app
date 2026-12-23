package tn.iit.library.loan.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "book-service", url = "${book-service.url}")
public interface BookClient {
    @GetMapping("/api/books/{id}")
    BookInfo getBook(@PathVariable("id") Long id);
}