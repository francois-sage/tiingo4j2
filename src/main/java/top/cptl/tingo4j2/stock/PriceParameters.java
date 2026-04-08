package top.cptl.tingo4j2.stock;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class PriceParameters {

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE;

    private final Map<String, String> map = new HashMap<>();

    public PriceParameters startDate(final LocalDate startDate) {
        map.put("startDate", getMappedDate(startDate));
        return this;
    }

    public PriceParameters endDate(final LocalDate endDate) {
        map.put("endDate", getMappedDate(endDate));
        return this;
    }

    public PriceParameters resampleFrequency(final ResampleFrequency resampleFrequency) {
        map.put("resampleFreq", ResampleFrequencyMapper.map(resampleFrequency));
        return this;
    }

    public PriceParameters sort(final PriceSort priceSort) {
        map.put("sort", PriceSortMapper.map(priceSort));
        return this;
    }

    private String getMappedDate(final LocalDate date) {
        return date == null ? null : dateFormatter.format(date);
    }

    public String buildQueryString() {
        return map.entrySet()
                .stream()
                .filter(entry -> entry.getValue() != null)
                .map(entry -> entry.getKey() + "=" + URLEncoder.encode(entry.getValue(), StandardCharsets.UTF_8))
                .collect(Collectors.joining("&"));
    }
}
