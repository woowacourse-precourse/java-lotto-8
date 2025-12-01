package controller;

import lotto.Lotto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class InputHandlerTest {
    @BeforeEach
    public void setUp() {

    }

    InputHandler inputHandler = new InputHandler();

    @DisplayName("입력된 로또 구입 금액에 문자가 섞여있을때")
    @Test
    void validateMoneyNotOnlyNumberTest() {
        // given
        String money = "1000a";

        // then
        assertThatThrownBy(() -> inputHandler.validateMoneyOnlyNumber(money))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 숫자만 입력해 주세요.");
    }

    @DisplayName("입력된 로또 구입 금액이 숫자만으로 구성되어 있을때")
    @Test
    void validateMoneyOnlyNumberTest() {
        // given
        String money = "1000";

        // then
        assertThat(inputHandler.validateMoneyOnlyNumber(money)).isEqualTo(1000);
    }

    @DisplayName("입력된 로또 구입 금액이 1000 단위가 아닐 때")
    @Test
    void validateMoneyAmountUnitTest() throws Exception{ // 리플렉션 때문에 예외 NoSuchMethodException을 위한 예외 처리 필요
        // given
        int money = 10020;

        // reflection
        Method method = InputHandler.class.getDeclaredMethod("validateMoneyAmount", int.class);
        method.setAccessible(true);

        // then
        assertThatThrownBy(() -> method.invoke(inputHandler, money))
                .hasRootCauseInstanceOf(IllegalArgumentException.class)
                .hasRootCauseMessage("[ERROR] 구입 금액은 1,000원 단위의 양수여야 합니다.");
        //리플렉션으로 인해 예외가 감싸지기 때문에 원인이 되는 root 예외를 검사
    }

    @DisplayName("입력된 로또 구입 금액이 양수가 아닐 때")
    @Test
    void validateMoneyAmountNegativeTest() throws Exception{
        // given
        int money = -20;

        //reflection
        Method method = InputHandler.class.getDeclaredMethod("validateMoneyAmount", int.class);
        method.setAccessible(true);

        // then
        assertThatThrownBy(() -> method.invoke(inputHandler, money))
                .hasRootCauseInstanceOf(IllegalArgumentException.class)
                .hasRootCauseMessage("[ERROR] 구입 금액은 1,000원 단위의 양수여야 합니다.");
    }

    @DisplayName("validateMoney : 입력된 로또 구입 금액에 문자열 포함")
    @Test
    void validateMoneyTest(){
        // given
        String money = "1000a";

        //then
        assertThatThrownBy(() -> inputHandler.validateMoney(money))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 숫자만 입력해 주세요.");
    }

    @DisplayName("validateMoney : 입력된 로또 구입 금액 단위가 안 맞는 경우")
    @Test
    void validateMoneyUnitTest(){
        // given
        String money = "100";

        //then
        assertThatThrownBy(() -> inputHandler.validateMoney(money))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 1,000원 단위의 양수여야 합니다.");
    }

    @DisplayName("validateMoney : 입력된 로또 구입 금액이 음수인 경우")
    @Test
    void validateMoneyNegativeTest(){
        // given
        String money = "-1000";

        //then
        assertThatThrownBy(() -> inputHandler.validateMoney(money))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 1,000원 단위의 양수여야 합니다.");
    }

    @DisplayName("로또 번호 입력에 번호와 쉼표로 구성되어 있지 않은 경우")
    @Test
    void validateLottoNumberFormatFailTest(){
        // given
        String lottoNumber = "1, 2, 3, 4, 5, a";

        //then
        assertThatThrownBy(() -> inputHandler.validateLottoNumberFormat(lottoNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호 입력시 숫자와 쉼표로 구성되어야 합니다.");
    }

    @DisplayName("로또 번호 입력에 아무것도 입력 안 하거나 공백일시")
    @Test
    void validateLottoNumberBlankTest(){
        // given
        String lottoNumber = " ";

        //then
        assertThatThrownBy(() -> inputHandler.validateLottoNumberBlank(lottoNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 입력값을 입력하셔야 합니다.");
    }

    @DisplayName("validateNumberCount : 로또 번호 입력의 숫자가 6개 초과인 경우")
    @Test
    void validateNumberCountOverTest(){
        // given
        String lottoNumber = "1, 2, 3, 4, 5, 6, 7";

        //then
        assertThatThrownBy(() -> inputHandler.validateNumberCount(lottoNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호 입력시 숫자는 6개로 구성되어야 합니다.");
    }

    @DisplayName("validateNumberRange : 로또 번호 입력의 숫자가 1~45 범위에 포함되지 않은 경우")
    @Test
    void validateNumberRangeTest(){
        // given
        String lottoNumber = "1, 2, 3, 46, 5, 6";
        List<Integer> lottoNumberList = inputHandler.validateNumberCount(lottoNumber);

        //then
        assertThatThrownBy(() -> inputHandler.validateNumberRange(lottoNumberList))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호는 1~45 범위의 숫자여야 합니다.");
    }

    @DisplayName("validateNumberDuplicate : 로또 번호 입력의 숫자가 중복된 경우")
    @Test
    void validateNumberDuplicateTest(){
        // given
        String lottoNumber = "1, 2, 3, 4, 5, 1";
        List<Integer> lottoNumberList = inputHandler.validateNumberCount(lottoNumber);

        //then
        assertThatThrownBy(() -> inputHandler.validateNumberDuplicate(lottoNumberList))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호는 서로 다른 6개 숫자여야 합니다.");
    }

    @DisplayName("validateNumbers : 로또 번호 입력이 올바른 경우")
    @Test
    void validateNumbers(){
        // given
        String lottoNumber = "1, 2, 3, 4, 5, 6";

        //then
        assertThat(inputHandler.validateNumbers(lottoNumber))
                .isEqualTo(List.of(1, 2, 3, 4, 5, 6));
    }

    @DisplayName("validateNumbers : 로또 번호 입력 개수 초과")
    @Test
    void validateNumbersCountOver(){
        // given
        String lottoNumber = "1, 2, 3, 4, 5, 6, 11";

        //then
        assertThatThrownBy(() -> inputHandler.validateNumbers(lottoNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호 입력시 숫자는 6개로 구성되어야 합니다.");
    }

    @DisplayName("validateNumbers : 로또 번호 입력이 범위에서 벗어남")
    @Test
    void validateNumbersRangeOut(){
        // given
        String lottoNumber = "1, 2, 3, 50, 5, 8";

        //then
        assertThatThrownBy(() -> inputHandler.validateNumbers(lottoNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호는 1~45 범위의 숫자여야 합니다.");
    }

    @DisplayName("validateNumbers : 로또 번호 입력에 중복이 있는 경우")
    @Test
    void validateNumbersDuplicated(){
        // given
        String lottoNumber = "1, 2, 3, 4, 5, 1";

        //then
        assertThatThrownBy(() -> inputHandler.validateNumbers(lottoNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호는 서로 다른 6개 숫자여야 합니다.");
    }

    // 보너스 번호 검증 메소드 테스트

    @DisplayName("validateBonusOnlyOne : 보너스 번호 입력에 하나 이상의 숫자")
    @Test
    void validateBonusNotOnlyOneTest(){
        // given
        String BonusNumber = "1, 2";

        //then
        assertThatThrownBy(() -> inputHandler.validateBonusOnlyOne(BonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 숫자 하나만 입력해 주세요.");
    }

    @DisplayName("validateBonusOnlyOne : 보너스 번호 입력에 하나 이상의 숫자")
    @Test
    void validateBonusNotNumberTest(){
        // given
        String BonusNumber = "a";

        //then
        assertThatThrownBy(() -> inputHandler.validateBonusOnlyOne(BonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 숫자 하나만 입력해 주세요.");
    }

    @DisplayName("validateBonusOnlyOne : 보너스 번호 입력에 하나 이상의 숫자")
    @Test
    void validateBonusOnlyOneTest(){
        // given
        String BonusNumber = "41";

        //then
        assertThat(inputHandler.validateBonusOnlyOne(BonusNumber)).isEqualTo(41);
    }

    @DisplayName("validateBonusRange : 보너스 번호 입력이 1~45 범위에서 벗어났을 경우")
    @Test
    void validateBonusOutOfRangeTest(){
        // given
        int BonusNumber = 47;

        //then
        assertThatThrownBy(() -> inputHandler.validateBonusRange(BonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 1~45 범위의 숫자여야 합니다.");
    }

    @DisplayName("validateBonusNotDuplicateLottoNumbers : 보너스 번호 입력이 당첨 번호와 중복이 되었을때")
    @Test
    void validateBonusNotDuplicateLottoNumbersTest(){
        // given
        List<Integer> LottoNumbers = List.of(1, 2, 3, 4, 5, 6);
        int BonusNumber = 6;

        //then
        assertThatThrownBy(() -> inputHandler.validateBonusNotDuplicateLottoNumbers(BonusNumber, LottoNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호와 보너스 번호는 달라야 합니다.");
    }

    @DisplayName("validateBonus : 보너스 번호 입력에 하나 이상의 숫자")
    @Test
    void validateBonusWithNotNumberTest(){
        // given
        List<Integer> LottoNumbers = List.of(1, 2, 3, 4, 5, 6);
        String BonusNumber = "a";

        //then
        assertThatThrownBy(() -> inputHandler.validateBonus(BonusNumber, LottoNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 숫자 하나만 입력해 주세요.");
    }

    @DisplayName("validateBonus : 보너스 번호 입력이 1~45 범위에서 벗어났을 경우")
    @Test
    void validateBonusWithOutOfRangeTest(){
        // given
        List<Integer> LottoNumbers = List.of(1, 2, 3, 4, 5, 6);
        String BonusNumber = "47";

        //then
        assertThatThrownBy(() -> inputHandler.validateBonus(BonusNumber, LottoNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 1~45 범위의 숫자여야 합니다.");
    }

    @DisplayName("validateBonus : 보너스 번호 입력이 당첨 번호와 중복이 되었을때")
    @Test
    void validateBonusNotDuplicateTest(){
        // given
        List<Integer> LottoNumbers = List.of(1, 2, 3, 4, 5, 6);
        String BonusNumber = "3";

        //then
        assertThatThrownBy(() -> inputHandler.validateBonus(BonusNumber, LottoNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 당첨 번호와 보너스 번호는 달라야 합니다.");
    }

    @DisplayName("validateBonus : 보너스 번호 입력이 올바를 때")
    @Test
    void validateBonusTest(){
        // given
        List<Integer> LottoNumbers = List.of(1, 2, 3, 4, 5, 6);
        String BonusNumber = "40";

        //then
        assertThat(inputHandler.validateBonus(BonusNumber, LottoNumbers)).isEqualTo(40);
    }
}
