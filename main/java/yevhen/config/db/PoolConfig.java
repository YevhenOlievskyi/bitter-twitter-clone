package yevhen.config.db;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@PropertySource("classpath:application.properties")
@Getter
public class PoolConfig {
    @Value("${connection.pool.maxSize}")
    private int maxSizeConnectionPool;
    @Value("${connection.pool.minSize}")
    private int minSize;
    @Value("${connection.pool.maxLifeTime}")
    private int maxLifeTimeConnection;
}
