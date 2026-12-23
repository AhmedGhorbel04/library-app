package tn.iit.library.loan.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "member-service", url = "${member-service.url}")
public interface MemberClient {
    @GetMapping("/api/members/{id}")
    MemberInfo getMember(@PathVariable("id") Long id);
}