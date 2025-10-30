package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.constant.Constant;
import lotto.model.Lotto;
import lotto.validator.LottoValidator;

import java.util.ArrayList;
import java.util.List;

public class LottoService {
    private final LottoValidator validator;

    public LottoService(LottoValidator validator) {
        this.validator = validator;
    }


    public List<Lotto> createLottos(int amount, int bonus) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < purchase(amount); i++) {
            lottos.add(createLotto(pickNumbers()));
        }
        return lottos;
    }


    public Lotto createLotto(List<Integer> numbers, int bonus) {
        validateLotto(numbers, bonus);
        return new Lotto(numbers);
    }

    private Lotto createLotto(List<Integer> numbers) {
        return new Lotto(numbers);
    }

    private List<Integer> pickNumbers() {
        return Randoms.pickUniqueNumbersInRange(Constant.MIN_BALL_NUMBER, Constant.MAX_BALL_NUMBER,
                Constant.BALL_COUNT);
    }

    private int purchase(int amount) {
        validateAmount(amount);
        return amount / Constant.MIN_AMOUNT;
    }

    private void validateAmount(int amount) {
        validator.checkAmountUnits(amount);
        validator.checkSizeOfAmount(amount);
    }

    private void validateLotto(List<Integer> numbers, int bonus) {
        validator.checkBallCount(numbers);
        validator.checkDuplication(numbers, bonus);
        validator.checkBallNumber(numbers);
        validator.checkBallNumber(bonus);
    }
}
