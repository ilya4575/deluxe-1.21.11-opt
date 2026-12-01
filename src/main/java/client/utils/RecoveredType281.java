package client.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RecoveredType281 {

    public List<RecoveredType38> field7591 = new ArrayList<>();

    public int field7592 = 64;

    public int field7593 = 64;

    private RecoveredType38 operation2669(String text1, RecoveredType38 value2) {
        if (value2.field1559.equals(text1)) {
            return value2;
        } else {
            for (RecoveredType38 value4 : value2.field1557) {
                RecoveredType38 value5 = this.operation2669(text1, value4);
                if (value5 != null) {
                    return value5;
                }
            }
            return null;
        }
    }

    public Optional<RecoveredType38> operation2670(String text1_2) {
        for (RecoveredType38 value3 : this.field7591) {
            RecoveredType38 value4_2 = this.operation2669(text1_2, value3);
            if (value4_2 != null) {
                return Optional.of(value4_2);
            }
        }
        return Optional.empty();
    }
}
