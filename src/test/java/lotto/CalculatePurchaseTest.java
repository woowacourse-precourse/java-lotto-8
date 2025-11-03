package lotto;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import lotto.message.ErrorMessage;
import lotto.service.CalculatePurchase;

class CalculatePurchaseTest {

	@ParameterizedTest
	@ValueSource(ints = {8000, 2000, 1000, 5000})
	void 로또_구매_장_수_계산_성공(int inputs) {
		CalculatePurchase calculatePurchase = new CalculatePurchase();
		int buyLotto = calculatePurchase.buyLotto(inputs);
		assertThat(buyLotto).isEqualTo(inputs / 1000);
	}

	@Test
	void 로또_구매하지않는_경우(){
		int inputs = 0;
		CalculatePurchase calculatePurchase = new CalculatePurchase();
		assertThatThrownBy(() -> calculatePurchase.buyLotto(inputs))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessageContaining(ErrorMessage.IF_PURCHASE_IS_ZERO.toString());
	}

}

