package lotto.util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class SplitterTest {
    Splitter splitter = new Splitter();

    @Test
    void 쉼표기준_구분_테스트() {
        assertSimpleTest(() -> {
            List<String> result = splitter.splitNumbers("1,2,3,4,5,6");
            assertThat(result).containsExactly("1", "2", "3", "4", "5", "6");
        });
    }
}
