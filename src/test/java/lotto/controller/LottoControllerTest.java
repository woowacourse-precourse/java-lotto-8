package lotto.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import lotto.domain.Money;
import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoControllerTest {
  private PrintStream originalOut;
  private ByteArrayOutputStream outputStream;

  @BeforeEach
  void setUp() {
    originalOut = System.out;
    outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));
  }

  @AfterEach
  void tearDown() {
    System.setOut(originalOut);
  }

  @DisplayName("LottoController 생성 테스트")
  @Test
  void 로또_컨트롤러_생성_테스트() {
    // given & when & then
    assertThatCode(() -> new LottoController())
        .doesNotThrowAnyException();
  }

  @DisplayName("보너스 번호 검증 - 범위 벗어남")
  @Test
  void 보너스_번호_검증_범위_벗어남() {
    // given
    LottoController controller = new LottoController();
    List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

    // when & then
    assertThatCode(() -> controller.validateBonusNumberForTest(0, winningNumbers))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");

    assertThatCode(() -> controller.validateBonusNumberForTest(46, winningNumbers))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
  }

  @DisplayName("보너스 번호 검증 - 당첨 번호와 중복")
  @Test
  void 보너스_번호_검증_당첨_번호와_중복() {
    // given
    LottoController controller = new LottoController();
    List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

    // when & then
    assertThatCode(() -> controller.validateBonusNumberForTest(6, winningNumbers))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
  }

  @DisplayName("보너스 번호 검증 - 정상 입력")
  @Test
  void 보너스_번호_검증_정상_입력() {
    // given
    LottoController controller = new LottoController();
    List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

    // when & then
    assertThatCode(() -> controller.validateBonusNumberForTest(7, winningNumbers))
        .doesNotThrowAnyException();
  }

  @DisplayName("Money 객체 생성 테스트")
  @Test
  void Money_객체_생성_테스트() {
    // given & when
    Money money = new Money(8000);

    // then
    assertThat(money.getAmount()).isEqualTo(8000);
    assertThat(money.calculateLottoCount()).isEqualTo(8);
  }

  @DisplayName("WinningNumbers 객체 생성 테스트")
  @Test
  void WinningNumbers_객체_생성_테스트() {
    // given & when
    WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

    // then
    assertThat(winningNumbers).isNotNull();
  }

  @DisplayName("에러 메시지 형식 검증")
  @Test
  void 에러_메시지_형식_검증() {
    // given
    LottoController controller = new LottoController();
    List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);

    // when & then
    try {
      controller.validateBonusNumberForTest(0, winningNumbers);
    } catch (IllegalArgumentException e) {
      assertThat(e.getMessage()).startsWith("[ERROR]");
    }
  }
}