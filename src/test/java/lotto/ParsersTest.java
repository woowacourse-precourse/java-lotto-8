package lotto;

import lotto.util.Parsers;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;
import java.util.Set;

class ParsersTest {
    @Test void money_valid() {
        assertThat(Parsers.parseMoney("8000")).isEqualTo(8000);
    }
    @Test void money_not_unit_1000() {
        assertThatThrownBy(() -> Parsers.parseMoney("8500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }
    @Test void winning_parse_ok() {
        Set<Integer> s = Parsers.parseNumbers("1,2,3,4,5,6");
        assertThat(s).hasSize(6).contains(1,2,3,4,5,6);
    }
    @Test void winning_has_duplicate() {
        assertThatThrownBy(() -> Parsers.parseNumbers("1,1,3,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }
    @Test void bonus_out_of_range() {
        assertThatThrownBy(() -> Parsers.parseBonus("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }
}
