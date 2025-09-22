package yevhen.config.db;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@PropertySource("classpath:application.properties")
@Getter
public class DBConfig {
    @Value("${database.url}")
    private  String dbUrl;
    @Value("${DB_USERNAME:${USERNAME_ENV:defaultUser}}")
    private String dbUserName;
    @Value("${DB_PASSWORD:${PASSWORD_ENV:defaultPassword}}")
    private String dbPassword;
    @Value("${database.driverJdbc}")
    private String dbDriver;
}
