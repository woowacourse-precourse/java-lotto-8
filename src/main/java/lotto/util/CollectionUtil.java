package lotto.util;

import java.util.Collection;
import java.util.Set;

public class CollectionUtil {

    private CollectionUtil() {

    }

    public static <T> Set<T> toSet(Collection<T> numbers) {
        return Set.copyOf(numbers);
    }
}
