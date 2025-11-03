package lotto.io;

import camp.nextstep.edu.missionutils.test.NsTest;
import lotto.domain.Lotto;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputReaderTest extends NsTest {
    private final InputReader reader = new InputReader();

    @Test
    void readPurchaseAmount_정상_케이스() {
        assertSimpleTest(() -> {
            run("5000");
            int amount = reader.readPurchaseAmount();
            assertThat(amount).isEqualTo(5000);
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
            Lotto lotto = reader.readWinningNumbers();
            assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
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
            Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
            int bonusNumber = reader.readBonusNumber(winningLotto);
            assertThat(bonusNumber).isEqualTo(7);
        });
    }

    @Test
    void readBonusNumber_에러_케이스() {
        assertSimpleTest(() -> {
            run("46");
            Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
            assertThatThrownBy(() -> reader.readBonusNumber(winningLotto))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        });

        assertSimpleTest(() -> {
            run("abc");
            Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
            assertThatThrownBy(() -> reader.readBonusNumber(winningLotto))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        });

        assertSimpleTest(() -> {
            run("6");
            Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
            assertThatThrownBy(() -> reader.readBonusNumber(winningLotto))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        });
    }

    @Override
    public void runMain() {
    }
}
