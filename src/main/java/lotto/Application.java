package lotto;

import lotto.reward.RewardCondition;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Application {
    public static void main(String[] args) {
        Money purchaseAmount = readPurchaseAmountWithRetry();
        User user = new User(purchaseAmount.getMoney());
        OutputView.printPurchasedLottos(user.getBoughtLotto());

        Lotto winningLotto = readWinningLottoWithRetry();
        readBonusNumberWithRetry(winningLotto);

        Map<RewardCondition, Integer> result = calculateResults(user.getBoughtLotto(), winningLotto);

        long totalWinnings = 0;
        for (Map.Entry<RewardCondition, Integer> entry : result.entrySet()) {
            if (entry.getKey() != RewardCondition.MISS) {
                totalWinnings += entry.getKey().getPrize() * entry.getValue();
            }
        }

        Money userMoney = user.getMoney();
        userMoney.addMoney(new Money(totalWinnings));

        double roi = userMoney.getRateOfReturn();

        OutputView.printStatistics(result, roi);
    }

    private static Money readPurchaseAmountWithRetry() {
        while (true) {
            try {
                return new Money(InputView.readPurchaseAmount());
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

    private static Lotto readWinningLottoWithRetry() {
        while (true) {
            try {
                return new Lotto(InputView.readWinningNumbers());
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

    private static void readBonusNumberWithRetry(Lotto winningLotto) {
        while (true) {
            try {
                winningLotto.addLottoNumber(new LottoNumber(LottoNumberType.BONUS_NUMBER, InputView.readBonusNumber()));
                return;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static Map<RewardCondition, Integer> calculateResults(List<Lotto> purchasedLottos, Lotto winningLotto) {
        Map<RewardCondition, Integer> result = new EnumMap<>(RewardCondition.class);
        for (RewardCondition condition : RewardCondition.values()) {
            result.put(condition, 0);
        }

        for (Lotto lotto : purchasedLottos) {
            int matchCount = lotto.getSameOrdinaryLottoNumberCount(winningLotto.getNumbers());
            boolean hasBonus = lotto.getSameBonusLottoNumberCount(winningLotto.getNumbers()) >= 1;
            RewardCondition reward = RewardCondition.valueOf(matchCount, hasBonus);
            result.put(reward, result.get(reward) + 1);
        }
        return result;
    }
}