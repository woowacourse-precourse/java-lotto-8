package lotto.application.service;

import lotto.application.message.ErrorMessage;
import lotto.domain.model.Lotto;
import lotto.domain.model.PurchasedLotto;
import lotto.domain.repository.LottoRepository;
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


    // 구압한 금액 만큼 티켓 수를 반환해주는 메서드
    private int calculateTicketCount(int purchaseAmount) {
        if (purchaseAmount < 1000 || purchaseAmount % 1000 != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHASE_UNIT.getMessage());
        }
        return purchaseAmount / 1000;
    }
}
