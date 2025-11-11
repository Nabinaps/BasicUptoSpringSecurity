package springboot_validation_relations_exception_dto.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/logtest")
public class LogTestController {
    private static final Logger logger = LoggerFactory.getLogger(LogTestController.class);

    @GetMapping
    public String testLogging() {
        logger.info("INFO: /logtest endpoint called");
        logger.debug("DEBUG: Inside testLogging() method");
        logger.warn("WARN: Just a test warning message");
        logger.error("ERROR: Example error message");
        return "Logging test successful!";
    }
}

