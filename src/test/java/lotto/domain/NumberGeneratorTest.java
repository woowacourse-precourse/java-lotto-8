package lotto.domain;

import java.util.Set;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class NumberGeneratorTest {

    @Test
    void 여섯개_고유_번호_생성() {
        NumberGenerator g = new NumberGenerator();
        Set<Integer> set = g.generateSix();
        assertThat(set).hasSize(6);
        assertThat(set).doesNotHaveDuplicates();
        assertThat(set.stream().allMatch(n -> 1 <= n && n <= 45)).isTrue();
    }
}
