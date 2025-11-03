package lotto.controller;

import static lotto.domain.LottoValidator.SEPERATOR;

import java.util.*;
import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.domain.LottoValidator;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private List<Lotto> lottos;
    private Lotto winningNumber;
    private int bonusNumber;
    private final LottoValidator validator;
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputview, OutputView outputView) {
        this.validator = new LottoValidator();
        this.inputView = inputview;
        this.outputView = outputView;
    }

    public void getLottos(int num) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            lottos.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }
        this.lottos = lottos;
    }

    public void getWinningNumber(String s) {
        List<Integer> numbers = new ArrayList<>();
        String[] split = s.split(SEPERATOR);
        for (String string : split) {
            numbers.add(Integer.parseInt(string));
        }
        this.winningNumber = new Lotto(numbers);
    }


    public void play() {
        String purchaseAmount = inputView.getPurchaseAmount();
        try {
            validator.isValidatePurchaseAmount(purchaseAmount);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        getLottos(Integer.parseInt(purchaseAmount) / 1000);
        outputView.displayPurchaseDetails(lottos);

        String winningNumber = inputView.getWinningNumber();
        try {
            validator.isValidateWinningNumber(winningNumber);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        getWinningNumber(winningNumber);

        this.bonusNumber = Integer.parseInt(inputView.getBonusNumber());
    }
}
