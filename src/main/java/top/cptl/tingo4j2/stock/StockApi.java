package top.cptl.tingo4j2.stock;

import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Optional;

public class StockApi {

    private final String apiKey;
    private final HttpClient httpClient;
    private final JsonMapper jsonMapper;

    public StockApi(
        final String apiKey,
        final HttpClient httpClient,
        final JsonMapper jsonMapper
    ) {
        this.apiKey = apiKey;
        this.httpClient = httpClient;
        this.jsonMapper = jsonMapper;
    }

    public Optional<Price> getLatest(final String ticker) throws URISyntaxException, IOException, InterruptedException {
        final var httpRequest = HttpRequest.newBuilder()
            .GET()
            .uri(createUri(ticker))
            .header("Content-type", "application/json")
            .header("Authorization", "Token " + apiKey)
            .build();

        final var response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

        final List<Price> priceList = jsonMapper.readValue(
            response.body(),
            jsonMapper.getTypeFactory().constructCollectionType(List.class, Price.class)
        );

        return priceList.isEmpty() ? Optional.empty() : Optional.of(priceList.getFirst());
    }

    private URI createUri(final String ticker) throws URISyntaxException {
        return new URI(
            String.format("https://api.tiingo.com/tiingo/daily/%s/prices", ticker)
        );
    }
}
