package lotto.application.service;

import lotto.application.message.ErrorMessage;
import lotto.domain.model.*;
import lotto.domain.repository.LottoRepository;
import lotto.presentation.dto.LottoNumbersDTO;
import lotto.presentation.dto.PurchaseAmountDTO;

import java.util.ArrayList;
import java.util.List;

public class LottoService {

    private final LottoRepository lottoRepository = LottoRepository.getInstance();

    public void purchaseLotto(PurchaseAmountDTO purchaseAmountDTO) {

        int ticketCount = calculateTicketCount(purchaseAmountDTO.purchaseAmount());
        lottoRepository.saveLottoNumbers(ticketCount);

    }

    // 구입한 로또의 개수와 각 로또의 번호를 List 형태로 반환하는 메서드 입니다.
    public PurchasedLotto getPurChasedLotto(){

        int ticketCount = lottoRepository.getStoredLottoSize();

        List<List<Integer>> lottos = new ArrayList<>();
        for (Lotto lotto : lottoRepository.getStoredLotto()) {
            lottos.add(lotto.getNumbers());
        }

        return new PurchasedLotto(ticketCount, lottos);

    }


    public LottoResult getLottoResult(LottoNumbersDTO lottoNumbersDTO) {
        List<RankCount> rankCounts = getRankCount(lottoNumbersDTO);
        Long ticketCount = (long) lottoRepository.getStoredLottoSize();

        return new LottoResult(rankCounts, ticketCount);
    }

    // 5등부터(3개 일치 개수) 1등까지(6개 전부 일치) 각 RankCount를 반환한다.
    private List<RankCount> getRankCount(LottoNumbersDTO lottoNumbersDTO) {
        List<RankCount> results = new ArrayList<>();

        // 5등: 3개 일치
        results.add(lottoRepository.countMatchLotto(lottoNumbersDTO, RankRule.FIFTH));

        // 4등: 4개 일치
        results.add(lottoRepository.countMatchLotto(lottoNumbersDTO, RankRule.FOURTH));

        // 3등: 5개 일치 (보너스 제외)
        results.add(lottoRepository.countMatchLotto(lottoNumbersDTO, RankRule.THIRD));

        // 2등: 5개 + 보너스 포함
        results.add(lottoRepository.countMatchLottoWithBonus(lottoNumbersDTO, RankRule.SECOND));

        // 1등: 6개 전부 일치
        results.add(lottoRepository.countMatchLotto(lottoNumbersDTO, RankRule.FIRST));

        return results;
    }


    // 구압한 금액 만큼 티켓 수를 반환해주는 메서드
    private int calculateTicketCount(int purchaseAmount) {
        if (purchaseAmount < 1000 || purchaseAmount % 1000 != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_UNIT.getMessage());
        }
        return purchaseAmount / 1000;
    }
}
