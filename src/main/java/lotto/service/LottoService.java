package lotto.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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

    public List<LottoDto> issueLotto(int quantity) {
        LottoMachine lottoMachine = new LottoMachine();
        List<LottoDto> issuedLottoDto = new ArrayList<>();

        for (int i = 0; i < quantity; i++) {
            Lotto lotto = lottoMachine.issueOneSetOfLotto();
            issuedLottoDto.add(lotto.toDto());
        }
        return issuedLottoDto;
    }

    public LottoDto enterWinningNumber(String input) {
        InputValidator.validateCommaSeparatedNumbers(input);
        List<Integer> lottoNumbers = parseToLottoNumbers(input);
        Lotto lotto = new Lotto(lottoNumbers);
        return lotto.toDto();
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

    private int checkBonusNumber(String input) {
        InputValidator.validateNumeric(input);
        LottoNumber bonusNumber = new LottoNumber(input);
        return bonusNumber.getNumber();
    }

    private void checkDuplicateWinningNumbers(LottoDto lottoDto, int bonusNumber) {
        List<Integer> winningNumbers = lottoDto.getNumbers();
        if(winningNumbers.contains(bonusNumber)){
            throw new IllegalArgumentException(ExceptionMessages.BONUS_NUMBER_DUPLICATED.get());
        }
    }

    public int enterBonusNumber(LottoDto lottoDto, String input){
        int bonusNumber = checkBonusNumber(input);
        checkDuplicateWinningNumbers(lottoDto, bonusNumber);
        return bonusNumber;
    }
}

