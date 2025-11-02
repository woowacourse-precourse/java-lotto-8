package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.LottoResult;
import lotto.domain.LottoWinningNumbers;
import lotto.ui.InputView;
import lotto.ui.OutputView;

import java.util.*;

public class LottoGame {
    public static final int PRICE_PER_TICKET = 1000;
    private final LottoGenerator generator = new LottoGenerator();

    public void run() {
        int purchaseAmount = readPurchaseAmount();
        int count = purchaseAmount / PRICE_PER_TICKET;

        List<Lotto> tickets = generator.generateMany(count);
        OutputView.printPurchasedCount(count);
        OutputView.printLottos(tickets);

        LottoWinningNumbers winning = readWinningNumbers();

        LottoResult result = judge(tickets, winning);

        OutputView.printStatisticsHeader();
        OutputView.printStatistics(result.getCounts());
        OutputView.printProfitRate(result.profitRate(purchaseAmount));
    }

    public LottoResult evaluate(List<Lotto> tickets, LottoWinningNumbers winningNumbers) {
        return judge(tickets, winningNumbers);
    }

    public double calculateProfitRate(LottoResult result, long purchaseAmount) {
        return result.profitRate(purchaseAmount);
    }

    private int readPurchaseAmount() {
        while (true) {
            try {
                String raw = InputView.inputPurchaseAmount();
                if (raw == null || raw.trim().isEmpty()) {
                    throw new IllegalArgumentException("[ERROR] 구입 금액이 입력되지 않았습니다.");
                }
                int amount = Integer.parseInt(raw.trim());
                if (amount <= 0) {
                    throw new IllegalArgumentException("[ERROR] 구입 금액은 양수이어야 합니다.");
                }
                if (amount % PRICE_PER_TICKET != 0) {
                    throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위이어야 합니다.");
                }
                return amount;
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private LottoWinningNumbers readWinningNumbers() {
        List<Integer> winList = readWinList();
        int bonus = readBonusNumber();
        validateBonus(winList, bonus);
        return new LottoWinningNumbers(winList, bonus);
    }

    private List<Integer> readWinList() {
        while (true) {
            try {
                String raw = InputView.inputWinningNumbers();
                List<Integer> nums = parseCommaNumbers(raw);
                if (nums.size() != 6) {
                    throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개이어야 합니다.");
                }
                HashSet<Integer> uniq = new HashSet<>(nums);
                if (uniq.size() != 6) {
                    throw new IllegalArgumentException("[ERROR] 중복된 당첨 번호가 있습니다.");
                }
                for (int i = 0; i < nums.size(); i++) {
                    validateRange(nums.get(i));
                }
                return nums;
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private int readBonusNumber() {
        while (true) {
            try {
                String raw = InputView.inputBonusNumber();
                if (raw == null || raw.trim().isEmpty()) {
                    throw new IllegalArgumentException("[ERROR] 보너스 번호가 입력되지 않았습니다.");
                }
                int n = Integer.parseInt(raw.trim());
                validateRange(n);
                return n;
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    private void validateBonus(List<Integer> winList, int bonus) {
        for (int i = 0; i < winList.size(); i++) {
            if (winList.get(i) == bonus) {
                throw new IllegalArgumentException("[ERROR] 보너스 번호가 당첨 번호와 중복됩니다.");
            }
        }
    }

    private List<Integer> parseCommaNumbers(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("[ERROR] 입력된 번호가 없습니다.");
        }
        String[] tokens = raw.split(",");
        List<Integer> nums = new ArrayList<>();
        for (int i = 0; i < tokens.length; i++) {
            String t = tokens[i].trim();
            if (t.isEmpty()) {
                throw new IllegalArgumentException("[ERROR] 잘못된 입력입니다.");
            }
            nums.add(Integer.parseInt(t));
        }
        return nums;
    }

    private void validateRange(int n) {
        if (n < 1 || n > 45) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이이어야 합니다.");
        }
    }

    public List<Lotto> purchase(int purchaseAmount, LottoGenerator generator) {
        int count = purchaseAmount / PRICE_PER_TICKET;
        return generator.generateMany(count);
    }

    public LottoResult judge(List<Lotto> tickets, LottoWinningNumbers winningNumbers) {
        LottoResult result = new LottoResult();
        for (int i = 0; i < tickets.size(); i++) {
            Lotto t = tickets.get(i);
            int match = winningNumbers.countMatch(t);
            boolean bonus = winningNumbers.isBonusMatch(t);
            result.record(LottoRank.from(match, bonus));
        }
        return result;
    }
}