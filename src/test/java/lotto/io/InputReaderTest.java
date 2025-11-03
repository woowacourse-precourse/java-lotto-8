package lotto.io;

import camp.nextstep.edu.missionutils.test.NsTest;
import lotto.domain.dto.BonusNumberDto;
import lotto.domain.dto.PurchaseAmountDto;
import lotto.domain.dto.WinningNumbersDto;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputReaderTest extends NsTest {
    private final InputReader reader = new InputReader();

    @Test
    void readPurchaseAmount_정상_케이스() {
        assertSimpleTest(() -> {
            run("5000");
            PurchaseAmountDto dto = reader.readPurchaseAmount();
            assertThat(dto.getAmount()).isEqualTo(5000);
            assertThat(dto.getCount()).isEqualTo(5);
        });
    }

    @Test
    void readPurchaseAmount_에러_케이스() {
        assertSimpleTest(() -> {
            run("1500");
            assertThatThrownBy(() -> reader.readPurchaseAmount())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        });

        assertSimpleTest(() -> {
            run("abc");
            assertThatThrownBy(() -> reader.readPurchaseAmount())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        });
    }

    @Test
    void readWinningNumbers_정상_케이스() {
        assertSimpleTest(() -> {
            run("1,2,3,4,5,6");
            WinningNumbersDto dto = reader.readWinningNumbers();
            assertThat(dto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
        });
    }

    @Test
    void readWinningNumbers_에러_케이스() {
        assertSimpleTest(() -> {
            run("1,2,3,4,5");
            assertThatThrownBy(() -> reader.readWinningNumbers())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        });

        assertSimpleTest(() -> {
            run("1,2,3,4,5,5");
            assertThatThrownBy(() -> reader.readWinningNumbers())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        });

        assertSimpleTest(() -> {
            run("1,2,3,4,5,a");
            assertThatThrownBy(() -> reader.readWinningNumbers())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        });
    }

    @Test
    void readBonusNumber_정상_케이스() {
        assertSimpleTest(() -> {
            run("7");
            BonusNumberDto dto = reader.readBonusNumber();
            assertThat(dto.getBonusNumber()).isEqualTo(7);
        });
    }

    @Test
    void readBonusNumber_에러_케이스() {
        assertSimpleTest(() -> {
            run("46");
            assertThatThrownBy(() -> reader.readBonusNumber())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        });

        assertSimpleTest(() -> {
            run("abc");
            assertThatThrownBy(() -> reader.readBonusNumber())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        });
    }

    @Override
    public void runMain() {
    }
}
