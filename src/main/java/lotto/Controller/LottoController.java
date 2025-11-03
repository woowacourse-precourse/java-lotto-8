package lotto.Controller;

import lotto.Model.*;
import lotto.Model.Result.LottoChecker;
import lotto.Model.Result.LottoResult;
import lotto.View.InputView;
import lotto.View.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView = new OutputView();

    private Lottos lottos = new Lottos();
    private WinningNumber winningNumber;
    private BonusNumber bonusNumber;

    public LottoController(InputView inputView){
        this.inputView = inputView;
    }

    public void startLotto(){

        inputView.inputLottoPrice();
        int lottoCount = inputView.getLottoCount();

        issueLotto(lottoCount);

        outputView.printLottoCount(lottos);

        inputWinningNumbers();
        inputBonusNumber();

        LottoResult lottoResult = new LottoResult();
        LottoChecker lottoChecker = new LottoChecker();
        lottoChecker.compareBetweenLottoNumbersAndWinningNumbers(lottos, winningNumber, bonusNumber, lottoResult);


        outputView.printResult(lottoResult, inputView.getLottoPrice());

    }

    private void issueLotto(int lottoCount) {
        for (int i = 0; i < lottoCount; i++) {
            Lotto lotto = new Lotto(NumberGenerator.generateNumbers());
            lottos.addLotto(lotto);
        }
    }

    private void inputWinningNumbers(){
        while (true) {
            try {
                String winningNumbers = inputView.pickWinningNumbers();
                this.winningNumber = new WinningNumber(winningNumbers);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void inputBonusNumber(){
        while (true) {
            try {
                String bonusNumber = inputView.pickBonusNumber();
                this.bonusNumber = new BonusNumber(bonusNumber);
                this.bonusNumber.validateIsDuplicatedWithWinningNumbers(winningNumber.getWinningNumbers());
                break;
            } catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }

}
