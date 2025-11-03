package lotto.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Lottos;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.dto.LottoDTO;
import lotto.dto.LottosDTO;
import lotto.dto.StatisticsDTO;
import lotto.dto.StatisticsRowDTO;
import lotto.service.InputParser;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final InputParser inputParser;
    private final lotto.domain.LottoStore lottoStore;

    public LottoController(InputView inputView, OutputView outputView, InputParser inputParser, lotto.domain.LottoStore lottoStore) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.inputParser = inputParser;
        this.lottoStore = lottoStore;
    }

    public void run() {
        try {
            int purchaseAmount = readPurchaseAmount();
            Lottos lottos = purchaseLotto(purchaseAmount);
            printPurchasedLotto(lottos);

            WinningLotto winningLotto = readWinningLotto();
            showStatistics(lottos, winningLotto, purchaseAmount);

        } catch (IllegalArgumentException e) {
            outputView.printError(e.getMessage());
        }
    }

    private int readPurchaseAmount() {
        String input = inputView.readPurchaseAmount();
        return inputParser.parsePurchaseAmount(input);
    }

    private Lottos purchaseLotto(int purchaseAmount) {
        return lottoStore.purchaseLotto(purchaseAmount);
    }

    private void printPurchasedLotto(Lottos lottos) {
        LottosDTO lottosDTO = convertToLottosDTO(lottos);
        outputView.printPurchasedLottos(lottosDTO);
    }

    private WinningLotto readWinningLotto() {
        Lotto winningNumbers = readWinningNumbers();
        int bonusNumber = readBonusNumber();
        return new WinningLotto(winningNumbers, bonusNumber);
    }

    private Lotto readWinningNumbers() {
        String input = inputView.readWinningNumbers();
        List<Integer> numbers = inputParser.parseWinningNumbers(input);
        return new Lotto(numbers);
    }

    private int readBonusNumber() {
        String input = inputView.readBonusNumber();
        return inputParser.parseBonusNumber(input);
    }

    private void showStatistics(Lottos lottos, WinningLotto winningLotto, int purchaseAmount) {
        LottoResult lottoResult = lottos.calculateStatistics(winningLotto);

        StatisticsDTO statisticsDTO = convertToStatisticsDTO(lottoResult, purchaseAmount);
        outputView.printStatistics(statisticsDTO);
    }

    // --- DTO 변환용 메소드 ---

    private LottosDTO convertToLottosDTO(Lottos lottos) {
        List<LottoDTO> lottoDTOs = lottos.getLottos().stream()
                .map(lotto -> new LottoDTO(lotto.getLotto())) // Lotto -> LottoDTO
                .collect(Collectors.toList());
        return new LottosDTO(lottos.getCount(), lottoDTOs);
    }

    private StatisticsDTO convertToStatisticsDTO(LottoResult lottoResult, int purchaseAmount) {
        // 5등부터 1등 순서대로 DTO Row 생성
        List<StatisticsRowDTO> rows = Stream.of(
                        Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST
                )
                .map(rank -> convertToStatisticsRowDTO(rank, lottoResult.getStatistics()))
                .collect(Collectors.toList());

        double profitRate = lottoResult.calculateProfitRate(purchaseAmount);
        return new StatisticsDTO(rows, profitRate);
    }

    private StatisticsRowDTO convertToStatisticsRowDTO(Rank rank, Map<Rank, Integer> statistics) {
        return new StatisticsRowDTO(
                rank.getMatchCount(),
                rank.getPrizeMoney(),
                rank == Rank.SECOND, // 보너스 여부
                statistics.getOrDefault(rank, 0)
        );
    }
}

