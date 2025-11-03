package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @DisplayName("구매할 돈 만큼 로또를 구매한다.")
    @ParameterizedTest
    @ValueSource(ints = {1_000, 18_000, 3_000})
    void buy_lotto_available(int initMoney) {
        User user = new User(initMoney);

        assertEquals(initMoney / Money.DIVIDE_STANDARD, user.getBoughtLotto().size());
    }

}