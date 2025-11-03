package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

public class LottoController {

    private static final int LOTTO_PRICE = 1000;
    private final LottoView view = new LottoView();
    private final MoneyParser moneyParser = new MoneyParser();
    private final WinningNumberParser winningNumberParser = new WinningNumberParser();
    private final LottoWinCalculator lottoWinCalculator = new LottoWinCalculator();

    public void run() {
        int ticketCount = calculateTicketCount();
        List<Lotto> purchasedLottos = makeLottos(ticketCount);
        view.printPurchasedLottos(ticketCount, purchasedLottos);
        Lotto WinningLotto = calculateWinningLotto();
        int BonusNumber = PromptAndVerifyBonusNumber(WinningLotto);
        EnumMap<Rank, Integer> winStatistics =
                lottoWinCalculator.calculateStatistics(purchasedLottos, WinningLotto, BonusNumber);
        view.printWinStatistics(winStatistics);
        Double profitRate = calculateProfitRate(winStatistics, ticketCount * LOTTO_PRICE);
        view.printProfitRate(profitRate);
    }

    private int calculateTicketCount() {
        while (true) {
            try {
                String input = view.promptPurchaseAmount();
                int money = moneyParser.parseMoney(input);
                return money / LOTTO_PRICE;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Lotto> makeLottos(int ticketCount) {
        List<Lotto> purchasedLottos = new ArrayList<>();

        while (ticketCount-- > 0) {
            purchasedLottos.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }
        return purchasedLottos;
    }

    private Lotto calculateWinningLotto() {
        while (true) {
            try {
                String input = view.promptWinningNumber();
                List<Integer> winningLottoNumbers = winningNumberParser.parseWinningNumber(input);
                return new Lotto(winningLottoNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] 당첨 번호는 1~45 범위의 중복되지 않는 6개 숫자여야 합니다.");
            }
        }
    }

    private int PromptAndVerifyBonusNumber(Lotto winningLotto) {
        while (true) {
            try {
                String input = view.promptBonusNumber();
                int bonusNumber = winningNumberParser.parseBonusNumber(input);

                if (winningLotto.contains(bonusNumber)) {
                    System.out.println("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
                    continue;
                }
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private double calculateProfitRate(EnumMap<Rank, Integer> winStatistics, int totalPurchaseMoney) {
        long profit = 0;
        for (Rank rank : Rank.values()) {
            profit += rank.getPrize() * winStatistics.get(rank);
        }
        return (double) profit / totalPurchaseMoney * 100;
    }
}