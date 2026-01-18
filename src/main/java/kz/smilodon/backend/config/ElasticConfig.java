package kz.smilodon.backend.config;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.elasticsearch.client.ClientConfiguration;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchConfiguration;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Configuration
public class ElasticConfig extends ElasticsearchConfiguration {

    String host;

    public ElasticConfig(
            @Value("${app.elastic.host}")
            String host
    ) {
        this.host = host;
    }

    @Override
    public ClientConfiguration clientConfiguration() {

        return ClientConfiguration.builder()
                .connectedTo( host )
                .build();
    }

}
