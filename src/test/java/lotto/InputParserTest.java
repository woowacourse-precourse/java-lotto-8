package lotto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    private final InputParser inputParser = new InputParser();

    @Test
    void 로또_금액이_음수면_IllegalArgumentException_발생() {
        assertThrows(IllegalArgumentException.class, () -> inputParser.parseAmountPaid("-1"));
    }

    @Test
    void 로또_금액이_숫자가_아니면_IllegalArgumentException_발생() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseAmountPaid("a")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseAmountPaid("/")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseAmountPaid("\n")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseAmountPaid(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseAmountPaid(" ")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseAmountPaid(""))
        );
    }

    @Test
    void 로또_금액이_양수면_금액_반환() {
        int parsed = assertDoesNotThrow(() -> inputParser.parseAmountPaid("1000"));
        assertEquals(1000, parsed);
    }

    @Test
    void 당첨_번호가_쉼표로_구분된_숫자가_아니면_IllegalArgumentException_발생() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseWinningNumbers("1,2.3,6,7")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseWinningNumbers("1,2,a")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseWinningNumbers("\n")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseWinningNumbers(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseWinningNumbers("")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseWinningNumbers(" "))
        );
    }

    @Test
    void 당첨_번호가_쉼표로_구분된_숫자면_숫자_배열_반환() {
        int[] numbers = assertDoesNotThrow(() -> inputParser.parseWinningNumbers("1,2,3"));

        assertNotNull(numbers);
        assertArrayEquals(new int[]{1, 2, 3}, numbers);
    }

    @Test
    void 보너스_번호가_숫자가_아니면_IllegalArgumentException_발생() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseBonusNumber(",")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseBonusNumber("a")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseBonusNumber("")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseBonusNumber(" ")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseBonusNumber(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseBonusNumber("\n"))
        );
    }

    @Test
    void 보너스_번호가_숫자면_번호_반환() {
        int number = assertDoesNotThrow(() -> inputParser.parseBonusNumber("7"));

        assertEquals(7, number);
    }
}
