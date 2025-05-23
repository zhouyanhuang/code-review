package org.zyh.codecheckzyh;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CodeCheckZyhApplication {

    private static final Logger log = LoggerFactory.getLogger(CodeCheckZyhApplication.class);

    public static void main(String[] args) {
        log.info("CodeCheckZyhApplication start...");
        SpringApplication.run(CodeCheckZyhApplication.class, args);
        log.info("CodeCheckZyhApplication start success...");
    }

}
