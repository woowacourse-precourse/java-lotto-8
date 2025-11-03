package lotto.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lotto.domain.IssuedLotto;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoNumber;
import lotto.domain.PurchaseAmount;
import lotto.dto.LottoDto;
import lotto.util.Configs;
import lotto.util.ExceptionMessages;
import lotto.util.InputValidator;

public class LottoService {

    public int calculateLottoQuantity(PurchaseAmount purchaseAmount) {
        return purchaseAmount.getValue() / Configs.PURCHASE_AMOUNT_UNIT.get();
    }

    public IssuedLotto issueLotto(int quantity) {
        LottoMachine lottoMachine = new LottoMachine();
        List<Lotto> issuedLotto = new ArrayList<>();

        for (int i = 0; i < quantity; i++) {
            Lotto lotto = lottoMachine.issueOneSetOfLotto();
            issuedLotto.add(lotto);
        }
        return new IssuedLotto(issuedLotto);
    }

    public Lotto createWinningLotto(String input) {
        InputValidator.validateCommaSeparatedNumbers(input);
        List<Integer> lottoNumbers = parseToLottoNumbers(input);
        return new Lotto(lottoNumbers);
    }

    public LottoNumber createBonusNumber(String input, Lotto winningLotto) {
        InputValidator.validateNumeric(input);
        LottoNumber bonusNumber = new LottoNumber(input);

        if (winningLotto.getNumbers().contains(bonusNumber.getNumber())) {
            throw new IllegalArgumentException(ExceptionMessages.BONUS_NUMBER_DUPLICATED.get());
        }
        return bonusNumber;
    }

    public double calculateProfitRate(long totalPrize, PurchaseAmount purchaseAmount) {
        return ((double) totalPrize / purchaseAmount.getValue()) * 100.0;
    }

    private List<Integer> parseToLottoNumbers(String input) {
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(LottoNumber::new)
                    .map(LottoNumber::getNumber).toList();
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }

}

