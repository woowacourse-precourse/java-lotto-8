package lotto.controller;

import camp.nextstep.edu.missionutils.Console;
import lotto.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoGame {
    private final LottoService lottoService;
    private final OutputView outputView;

    public LottoGame() {
        this.lottoService = new LottoService();
        this.outputView = new OutputView();
    }

    // Application.main()에서 호출되어 게임을 시작하는 메서드
    public void start() {
        long purchaseAmount = readPurchaseAmount();
        int lottoCount = (int) (purchaseAmount / 1000);

        List<Lotto> purchasedLottos = lottoService.buyLottos(lottoCount);
        outputView.printLottos(purchasedLottos);

        WinningLotto winningLotto = readWinningLotto();

        Map<LottoRank, Integer> result = lottoService.calculateResult(purchasedLottos, winningLotto);
        outputView.printStatistics(result);

        double profitRate = lottoService.calculateProfitRate(result, purchaseAmount);
        outputView.printProfitRate(profitRate);
    }

    // --- 입력 메서드 (재입력 처리 및 indent depth 2 준수) ---

    // 구매 금액 입력 및 유효성 검증 반복
    private long readPurchaseAmount() {
        while (true) {
            try {
                outputView.printInputPurchaseAmount();
                String input = Console.readLine();
                return lottoService.validateAndParseAmount(input);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    // 당첨 로또 정보 입력 및 WinningLotto 객체 생성 반복
    private WinningLotto readWinningLotto() {
        while (true) {
            try {
                List<Integer> winningNumbers = readWinningNumbersSafely();
                int bonusNumber = readBonusNumberSafely();

                // Lotto 객체와 WinningLotto 객체 생성 시 유효성 검증이 최종적으로 완료됨.
                return new WinningLotto(new Lotto(winningNumbers), bonusNumber);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    // 당첨 번호 입력 (WinningNumbers)
    private List<Integer> readWinningNumbersSafely() {
        while (true) {
            try {
                outputView.printInputWinningNumbers();
                String input = Console.readLine();
                // Service에 파싱 및 기본적인 유효성 검증 위임
                return lottoService.parseWinningNumbers(input);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    // 보너스 번호 입력
    private int readBonusNumberSafely() {
        while (true) {
            try {
                outputView.printInputBonusNumber();
                String input = Console.readLine();
                // Service에 파싱 및 기본적인 유효성 검증 위임
                return lottoService.parseBonusNumber(input);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }
}