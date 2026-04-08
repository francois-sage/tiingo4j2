package top.cptl.tingo4j2.stock;

public final class PriceSortMapper {

    private PriceSortMapper() {
    }

    public static String map(final PriceSort priceSort) {
        return switch (priceSort) {
            case null -> null;
            case DATE -> "date";
            case DATE_DESC -> "-date";
            case OPEN -> "open";
            case OPEN_DESC -> "-open";
            case HIGH -> "high";
            case HIGH_DESC -> "-high";
            case LOW -> "low";
            case LOW_DESC -> "-low";
            case CLOSE -> "close";
            case CLOSE_DESC -> "-close";
            case VOLUME -> "volume";
            case VOLUME_DESC -> "-volume";
            case ADJ_OPEN -> "adjOpen";
            case ADJ_OPEN_DESC -> "-adjOpen";
            case ADJ_HIGH -> "adjHigh";
            case ADJ_HIGH_DESC -> "-adjHigh";
            case ADJ_LOW -> "adjLow";
            case ADJ_LOW_DESC -> "-adjLow";
            case ADJ_CLOSE -> "adjClose";
            case ADJ_CLOSE_DESC -> "-adjClose";
            case ADJ_VOLUME -> "adjVolume";
            case ADJ_VOLUME_DESC -> "-adjVolume";
            case DIVIDEND -> "divCash";
            case DIVIDEND_DESC -> "-divCash";
            case SPLIT -> "splitFactor";
            case SPLIT_DESC -> "-splitFactor";
        };
    }
}
