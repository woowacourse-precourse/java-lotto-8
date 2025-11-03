package lotto.Enum;

import java.util.ArrayList;
import java.util.List;

public enum LOTTO_WIN {
    LOTTO_PRICE(new long[]{2000000000, 30000000, 1500000, 50000, 5000});

    private final List<Long> value = new ArrayList<Long>();

    LOTTO_WIN(long[] value){
        for (long l : value) {
            this.value.add(l);
        }
    }

    public long getValue(int index){
        return value.get(index);
    }
}
