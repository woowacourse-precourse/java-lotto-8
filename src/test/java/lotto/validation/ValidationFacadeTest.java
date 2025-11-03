package lotto.validation;

import lotto.error.ErrorMessages;
import lotto.model.Money;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ValidationFacadeTest {

    private final ValidationFacade facade = new ValidationFacade();

    // 당첨 번호 파싱 + 검증

    @Test
    @DisplayName("당첨 번호: 정상 입력은 리스트로 반환된다")
    void parseAndValidateLottoNumbers_success() {
        List<Integer> nums = facade.parseAndValidateLottoNumbers("1, 2, 3, 4, 5, 6");
        assertEquals(List.of(1,2,3,4,5,6), nums);
    }

    @Test
    @DisplayName("당첨 번호: 개수가 6개가 아니면 예외")
    void parseAndValidateLottoNumbers_sizeError() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> facade.parseAndValidateLottoNumbers("1,2,3,4,5")
        );
        assertTrue(ex.getMessage().contains(ErrorMessages.INVALID_LOTTO_NUMBER_COUNT));
    }

    @Test
    @DisplayName("당첨 번호: 범위를 벗어나면 예외(0 또는 46 등)")
    void parseAndValidateLottoNumbers_rangeError() {
        IllegalArgumentException ex1 = assertThrows(
                IllegalArgumentException.class,
                () -> facade.parseAndValidateLottoNumbers("0,2,3,4,5,6")
        );
        assertTrue(ex1.getMessage().contains(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE));

        IllegalArgumentException ex2 = assertThrows(
                IllegalArgumentException.class,
                () -> facade.parseAndValidateLottoNumbers("1,2,3,4,5,46")
        );
        assertTrue(ex2.getMessage().contains(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE));
    }

    @Test
    @DisplayName("당첨 번호: 중복이 있으면 예외")
    void parseAndValidateLottoNumbers_dupError() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> facade.parseAndValidateLottoNumbers("1,1,2,3,4,5")
        );
        assertTrue(ex.getMessage().contains(ErrorMessages.DUPLICATE_LOTTO_NUMBER));
    }

    @Test
    @DisplayName("당첨 번호: 숫자 이외 문자가 포함되면 예외")
    void parseAndValidateLottoNumbers_formatError() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> facade.parseAndValidateLottoNumbers("1,2,3,a,5,6")
        );
        assertTrue(ex.getMessage().contains(ErrorMessages.INVALID_NUMBER_INPUT));
    }

    // 보너스 번호 파싱 + 검증

    @Test
    @DisplayName("보너스 번호: 정상 입력은 정수로 반환된다")
    void parseAndValidateBonusNumber_success() {
        int bonus = facade.parseAndValidateBonusNumber("7");
        assertEquals(7, bonus);
    }

    @Test
    @DisplayName("보너스 번호: 범위를 벗어나면 예외(0, 46 등)")
    void parseAndValidateBonusNumber_rangeError() {
        IllegalArgumentException ex1 = assertThrows(
                IllegalArgumentException.class,
                () -> facade.parseAndValidateBonusNumber("0")
        );
        assertTrue(ex1.getMessage().contains(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE));

        IllegalArgumentException ex2 = assertThrows(
                IllegalArgumentException.class,
                () -> facade.parseAndValidateBonusNumber("46")
        );
        assertTrue(ex2.getMessage().contains(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE));
    }

    @Test
    @DisplayName("보너스 번호: 숫자 이외 형식이면 예외")
    void parseAndValidateBonusNumber_formatError() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> facade.parseAndValidateBonusNumber("7a")
        );
        assertTrue(ex.getMessage().contains(ErrorMessages.INVALID_NUMBER_INPUT));
    }

    // 구입 금액 파싱 + 도메인 검증

    @Test
    @DisplayName("구입 금액: 정상 숫자 입력은 Money로 반환되고 금액/티켓수 일치")
    void parseAndValidatePurchaseAmount_success() {
        Money money = facade.parseAndValidatePurchaseAmount("8000");
        assertEquals(8000, money.amount());
        assertEquals(8, money.ticketCount());
    }

    @Test
    @DisplayName("구입 금액: 숫자 형식이 아니면 예외(입력 검증 단계)")
    void parseAndValidatePurchaseAmount_formatError() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> facade.parseAndValidatePurchaseAmount("1000j")
        );
        assertTrue(ex.getMessage().contains(ErrorMessages.INVALID_AMOUNT_FORMAT));
    }

    @Test
    @DisplayName("구입 금액: 1000단위 아님/0/음수는 Money.of에서 예외(도메인 검증 단계)")
    void parseAndValidatePurchaseAmount_domainError() {
        IllegalArgumentException ex1 = assertThrows(
                IllegalArgumentException.class,
                () -> facade.parseAndValidatePurchaseAmount("8500")
        );
        assertTrue(ex1.getMessage().contains(ErrorMessages.INVALID_PURCHASE_AMOUNT));

        IllegalArgumentException ex2 = assertThrows(
                IllegalArgumentException.class,
                () -> facade.parseAndValidatePurchaseAmount("0")
        );
        assertTrue(ex2.getMessage().contains(ErrorMessages.INVALID_PURCHASE_AMOUNT));

        IllegalArgumentException ex3 = assertThrows(
                IllegalArgumentException.class,
                () -> facade.parseAndValidatePurchaseAmount("-1000")
        );
        assertTrue(ex3.getMessage().contains(ErrorMessages.INVALID_PURCHASE_AMOUNT));
    }
}
