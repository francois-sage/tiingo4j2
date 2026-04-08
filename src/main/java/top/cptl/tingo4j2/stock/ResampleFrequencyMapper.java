package top.cptl.tingo4j2.stock;

public final class ResampleFrequencyMapper {

    private ResampleFrequencyMapper() {
    }

    public static String map(final ResampleFrequency resampleFrequency) {
        return switch (resampleFrequency) {
            case null -> null;
            case DAILY -> "daily";
            case WEEKLY -> "weekly";
            case MONTHLY -> "monthly";
            case ANNUALLY -> "annually";
        };
    }
}
