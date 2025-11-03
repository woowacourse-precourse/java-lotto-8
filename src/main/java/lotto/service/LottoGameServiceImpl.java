package lotto.service;

import java.util.List;
import java.util.stream.Stream;
import lotto.enums.LottoGameConstants;
import lotto.enums.LottoRank;
import lotto.generator.LottoNumberGenerator;
import lotto.model.Lotto;
import lotto.model.LottoResult;
import lotto.model.WinningNumbers;
import lotto.parser.NumberExtractor;

public class LottoGameServiceImpl implements LottoGameService {
    private final LottoNumberGenerator lottoNumberGenerator;
    private final NumberExtractor numberExtractor;

    public LottoGameServiceImpl(LottoNumberGenerator lottoNumberGenerator, NumberExtractor numberExtractor) {
        this.lottoNumberGenerator = lottoNumberGenerator;
        this.numberExtractor = numberExtractor;
    }

    @Override
    public List<Lotto> buyLottoTicket(final Long amount) {
        Long ticketCount = calculateTicketCount(amount);
        return generateTickets(ticketCount);
    }

    @Override
    public WinningNumbers generateWinningNumbers(final String winningInput, final String bonusInput) {
        List<Integer> winningNumbers = numberExtractor.extract(winningInput);
        int bonusNumber = extractBonusNumber(bonusInput);
        return WinningNumbers.of(winningNumbers, bonusNumber);
    }

    @Override
    public LottoResult checkLottoTickets(final List<Lotto> lottoTickets, final WinningNumbers winningNumbers) {
        List<LottoRank> ranks = matchTickets(lottoTickets, winningNumbers);
        return LottoResult.from(ranks);
    }

    @Override
    public double calculateRateOfReturn(final Long amount, final Long totalPrize) {
        double rate = (double) totalPrize / amount * LottoGameConstants.RATE_MULTIPLIER;
        return (double) Math.round(rate * LottoGameConstants.RATE_DECIMAL_SCALE) / LottoGameConstants.RATE_DECIMAL_SCALE;
    }

    private List<Lotto> generateTickets(final Long ticketCount) {
        return Stream.generate(lottoNumberGenerator::generate)
                .limit(ticketCount)
                .map(Lotto::of)
                .toList();
    }

    private List<LottoRank> matchTickets(final List<Lotto> lottoTickets, final WinningNumbers winningNumbers) {
        return lottoTickets.stream()
                .map(ticket -> matchTicket(ticket, winningNumbers))
                .toList();
    }

    private LottoRank matchTicket(final Lotto lottoTicket, final WinningNumbers winningNumbers) {
        return lottoTicket.matchingRank(winningNumbers.getNumbers(), winningNumbers.getBonusNumber());
    }

    private int extractBonusNumber(final String bonusNumber) {
        List<Integer> extracted = numberExtractor.extract(bonusNumber);
        return extracted.getFirst();
    }

    private Long calculateTicketCount(final Long amount) {
        return amount / LottoGameConstants.TICKET_PRICE;
    }
}