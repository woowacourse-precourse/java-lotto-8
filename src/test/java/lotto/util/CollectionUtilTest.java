package lotto.util;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CollectionUtilTest {

    @Test
    void Set변환() {
        List<Integer> integers = List.of(1, 2);

        Set<Integer> set = CollectionUtil.toSet(integers);

        assertThat(set).isEqualTo(Set.of(1, 2));
    }
}