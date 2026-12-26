import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.time.temporal.ValueRange;
import java.util.LinkedHashMap;
import java.util.Map;

public class TemporalInspector {

    public Map<ChronoField, Long> inspect(TemporalAccessor temporal) {


        Map<ChronoField, Long> supportedFields = new LinkedHashMap<>();
        for (ChronoField field : ChronoField.values()) {
            if (temporal.isSupported(field)) {
                supportedFields.put(field, temporal.getLong(field));
            }
        }
        return supportedFields;
    }

    public boolean canReadAsInt(TemporalAccessor temporal, ChronoField field){
        ValueRange range = temporal.range(field);

        return range.isIntValue();
    }

}
