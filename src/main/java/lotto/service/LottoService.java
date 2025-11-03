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


    public List<Lotto> createLottos(int amount) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < getQuantity(amount); i++) {
            lottos.add(createLotto(pickNumbers()));
        }
        return lottos;
    }

    public Lotto createLotto(List<Integer> numbers) {
        return new Lotto(numbers);
    }

    public int getQuantity(int amount) {
        validateAmount(amount);
        return amount / Constant.MIN_AMOUNT;
    }

    public void validateBonus(Lotto lotto, int bonus) {
        validator.checkDuplication(lotto.sort(), bonus);
        validator.checkBallNumber(bonus);
    }

    public void validateAmount(int amount) {
        validator.checkAmountUnits(amount);
        validator.checkSizeOfAmount(amount);
    }

    public void validateLotto(List<Integer> numbers) {
        validator.checkBallCount(numbers);
        validator.checkDuplication(numbers);
        validator.checkBallNumber(numbers);
    }

    private List<Integer> pickNumbers() {
        return Randoms.pickUniqueNumbersInRange(Constant.MIN_BALL_NUMBER, Constant.MAX_BALL_NUMBER,
                Constant.BALL_COUNT);
    }


}
