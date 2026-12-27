import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalField;
import java.time.temporal.TemporalUnit;
import java.util.ArrayList;
import java.util.List;

public class TemporalCalculator {

    public List<ChronoUnit> supportedUnits(Temporal temporal) {

        List<ChronoUnit> supported = new ArrayList<>();

        for (ChronoUnit value : ChronoUnit.values()) {
            if (temporal.isSupported(value)) {
                supported.add(value);
            }
        }

        return supported;
    }

    public Temporal add(Temporal temporal, long amount, TemporalUnit unit) {

        return temporal.plus(amount, unit);
    }

    public Temporal subtract(
            Temporal temporal,
            long amount,
            TemporalUnit unit
    ) {
        return temporal.minus(amount, unit);

    }


    public long distance(
            Temporal start,
            Temporal end,
            TemporalUnit unit
    ) {

        return start.until(end, unit);
    }

    public Temporal replaceField(Temporal temporal, TemporalField field, long newValue) {

        return temporal.with(field, newValue);
    }

}
