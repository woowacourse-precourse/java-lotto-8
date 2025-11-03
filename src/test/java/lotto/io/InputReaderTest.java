package lotto.io;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class InputReaderTest extends NsTest {
    private final InputReader reader = new InputReader();

    @Test
    void 유효한_구입_금액을_읽어서_DTO로_변환한다() {
        assertSimpleTest(() -> {
            run("5000");
            PurchaseAmountDto dto = reader.readPurchaseAmount();
            assertThat(dto.getAmount()).isEqualTo(5000);
        });
    }

    @Test
    void 유효하지_않은_구입_금액은_예외가_발생한다() {
        assertSimpleTest(() -> {
            runException("1500");
            assertThat(output()).contains("[ERROR]");
        });
        assertSimpleTest(() -> {
            runException("abc");
            assertThat(output()).contains("[ERROR]");
        });
    }

    @Test
    void 유효한_당첨_번호를_읽어서_DTO로_변환한다() {
        assertSimpleTest(() -> {
            run("1,2,3,4,5,6");
            WinningNumbersDto dto = reader.readWinningNumbers();
            assertThat(dto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
        });
    }

    @Test
    void 유효하지_않은_당첨_번호는_예외가_발생한다() {
        assertSimpleTest(() -> {
            runException("1,2,3,4,5");
            assertThat(output()).contains("[ERROR]");
        });
    }

    @Test
    void 유효한_보너스_번호를_읽어서_DTO로_변환한다() {
        assertSimpleTest(() -> {
            run("7");
            WinningNumbersDto winningNumbersDto = new WinningNumbersDto(java.util.List.of(1, 2, 3, 4, 5, 6));
            BonusNumberDto dto = reader.readBonusNumber(winningNumbersDto);
            assertThat(dto.getNumber()).isEqualTo(7);
        });
    }

    @Test
    void 유효하지_않은_보너스_번호는_예외가_발생한다() {
        assertSimpleTest(() -> {
            runException("6");
            assertThat(output()).contains("[ERROR]");
        });
    }

    @Override
    public void runMain() {
        PurchaseAmountDto dto = reader.readPurchaseAmount();
    }
}
