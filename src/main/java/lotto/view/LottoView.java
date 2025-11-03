package lotto.view;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import lotto.domain.LottoPrize;
import lotto.domain.WinningNumbers;
import lotto.dto.LottoResult;
import lotto.dto.Lottos;
import lotto.view.failHandler.FailHandler;
import lotto.view.io.IOHandler;

public class LottoView {

    private final static String WINNING_NUMBER_DELIMITER = ",";

    private final IOHandler ioHandler;
    private final LottoInputValidator lottoInputValidator;

    private final FailHandler failHandler;

    public LottoView(IOHandler ioHandler, LottoInputValidator lottoInputValidator,
        FailHandler failHandler) {
        this.ioHandler = ioHandler;
        this.lottoInputValidator = lottoInputValidator;
        this.failHandler = failHandler;
    }

    public int getAmount(){
        return failHandler.handle(this::getAmountLogic);
    }

    public void renderLottos(Lottos lottos){
        ioHandler.renderLottos(lottos);
    }

    public WinningNumbers getWinningNumbers(){
        return getWinningNumbersLogic();
    }

    public void renderLottoResult(LottoResult lottoResult, int amount){
        StringBuilder stringBuilder = new StringBuilder("\n당첨 통계\n---\n");
        stringBuilder.append("3개 일치 (" + LottoPrize.FIFTH.getFormattedPrice() + "원) - " + lottoResult.prizeCount(LottoPrize.FIFTH) + "개\n")
            .append("4개 일치 (" + LottoPrize.FOURTH.getFormattedPrice() + "원) - " + lottoResult.prizeCount(LottoPrize.FOURTH) + "개\n")
            .append("5개 일치 (" + LottoPrize.THIRD.getFormattedPrice() + "원) - " + lottoResult.prizeCount(LottoPrize.THIRD) + "개\n")
            .append("5개 일치, 보너스 볼 일치 (" + LottoPrize.SECOND.getFormattedPrice() + "원) - " + lottoResult.prizeCount(LottoPrize.SECOND) + "개\n")
            .append("6개 일치 (" + LottoPrize.FIRST.getFormattedPrice() + "원) - " + lottoResult.prizeCount(LottoPrize.FIRST) + "개\n")
            .append(String.format("총 수익률은 %.1f%%입니다.", lottoResult.rateOfReturn(amount)));
        System.out.println(stringBuilder);
    }

    private WinningNumbers getWinningNumbersLogic(){
        Set<Integer> mainWinningNumbers = failHandler.handle(this::getMainWinningNumbers);
        int bonusWinningNumber = failHandler.handle(() -> getBonusWinningNumber(mainWinningNumbers));
        return WinningNumbers.create(mainWinningNumbers, bonusWinningNumber);
    }

    private Set<Integer> getMainWinningNumbers(){
        String line = ioHandler.getMainWinningNumbers();
        Set<Integer> numbers = Arrays.stream(line.split(WINNING_NUMBER_DELIMITER))
            .map(String::trim)
            .map(Integer::parseInt)
            .collect(Collectors.toSet());
        lottoInputValidator.validateMainWinningNumber(numbers);
        return numbers;
    }

    private int getBonusWinningNumber(Set<Integer> mainWinningNumbers){
        int bonusWinningNumber = ioHandler.getBonusWinningNumber();
        lottoInputValidator.validateBonusWinningNumber(mainWinningNumbers, bonusWinningNumber);
        return bonusWinningNumber;
    }

    private int getAmountLogic(){
        int amount = ioHandler.getAmount();
        lottoInputValidator.validateAmount(amount);
        return amount;
    }

}
