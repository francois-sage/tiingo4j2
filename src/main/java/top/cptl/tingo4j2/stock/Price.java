package top.cptl.tingo4j2.stock;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

/**
 * Record representing stock price data from Tiingo.
 *
 * @param date        The date this data pertains to.
 * @param open        The opening price for the asset on the given date.
 * @param high        The high price for the asset on the given date.
 * @param low         The low price for the asset on the given date.
 * @param close       The closing price for the asset on the given date.
 * @param volume      The number of shares traded for the asset.
 * @param adjOpen     The adjusted opening price for the asset on the given date.
 * @param adjHigh     The adjusted high price for the asset on the given date.
 * @param adjLow      The adjusted low price for the asset on the given date.
 * @param adjClose    The adjusted closing price for the asset on the given date.
 * @param adjVolume   The number of shares traded for the asset (adjusted).
 * @param divCash     The dividend paid out on "date" (note that "date" will be the "exDate" for the dividend).
 * @param splitFactor The factor used to adjust prices when a company splits, reverse splits, or pays a distribution.
 */
public record Price(
        OffsetDateTime date,
        BigDecimal close,
        BigDecimal high,
        BigDecimal low,
        BigDecimal open,
        long volume,
        BigDecimal adjClose,
        BigDecimal adjHigh,
        BigDecimal adjLow,
        BigDecimal adjOpen,
        long adjVolume,
        BigDecimal divCash,
        BigDecimal splitFactor
) {
}
