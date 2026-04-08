package top.cptl.tingo4j2.stock;

import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.http.HttpClient;

public class StockApiTest {

    @Test
    void latest() throws URISyntaxException, IOException, InterruptedException {
        final var stockApi = new StockApi(
            ""
            ,
            HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .build()
            ,
            JsonMapper.builder()
                .build()
        );

        final var aapl = stockApi.getLatest("AAPL");
        System.out.println(aapl);
    }
}
