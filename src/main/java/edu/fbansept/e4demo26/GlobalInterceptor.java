package edu.fbansept.e4demo26;

import io.netty.resolver.dns.DnsErrorCauseException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalInterceptor {

    @ExceptionHandler(DnsErrorCauseException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE) // Code de retour
    @ResponseBody
    public Map<String, String> handleResponseStatusException(DnsErrorCauseException ex) {
        Map<String, String> body = new HashMap<>();
        body.put("message", "Unreachable tier service : " + ex.getMessage());
        return body;
    }


}
