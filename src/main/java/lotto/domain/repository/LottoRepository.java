package lotto.domain.repository;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.model.Lotto;
import lotto.domain.model.RankCount;
import lotto.domain.model.RankRule;
import lotto.presentation.dto.LottoNumbersDTO;
import lotto.presentation.dto.PurchaseAmountDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LottoRepository {

    // 싱글톤화를 위한 유일한 인스턴스 repository 생성
    private static final LottoRepository INSTANCE = new LottoRepository();

    // 유일한 인스턴스에 접근해주는 함수
    public static LottoRepository getInstance() {
        return INSTANCE;
    }

    // 사용자가 구입한 로또를 List로 저장
    private final List<Lotto> storedLotto = new ArrayList<>();




    // 티켓 수 만큼 랜덤으로 로또 번호를 뽑는 메서드
    public void saveLottoNumbers(int ticketCount){
        for (int i = 0; i < ticketCount; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            Lotto lotto = new Lotto(numbers);
            storedLotto.add(lotto);
        }

    }

    // 내가 산 로또의 번호 리스트를 반환하는 메서드
    public List<Lotto> getStoredLotto() {
        return storedLotto;
    }

    // 내가 로또를 몇 개 샀는지 반환하는 메서드
    public int getStoredLottoSize(){
        return storedLotto.size();
    }


    public RankCount countMatchLotto(LottoNumbersDTO lottoNumbersDTO, RankRule rankRule){
        List<Integer> winningNumbers = lottoNumbersDTO.winningNumbers();
        int bonusNumber = lottoNumbersDTO.bonusNumber();

        int count = 0;

        for (Lotto lotto : storedLotto) {
            List<Integer> numbers = lotto.getNumbers();

            // 당첨 번호와 일치 개수 계산
            int matchCount = 0;
            for (int number : numbers) {
                if (winningNumbers.contains(number)) {
                    matchCount++;
                }
            }

            boolean hasBonus = numbers.contains(bonusNumber);

            if (matchCount == rankRule.getMatchCount()) {
                if (rankRule == RankRule.THIRD && hasBonus) continue;
                count++;
            }
        }

        return new RankCount(rankRule, count);
    }

    public RankCount countMatchLottoWithBonus(LottoNumbersDTO lottoNumbersDTO, RankRule rankRule){
        List<Integer> winningNumbers = lottoNumbersDTO.winningNumbers();
        int bonusNumber = lottoNumbersDTO.bonusNumber();

        int count = 0;

        for (Lotto lotto : storedLotto) {
            List<Integer> numbers = lotto.getNumbers();

            // 당첨 번호와 일치 개수 계산
            int matchCount = 0;
            for (int number : numbers) {
                if (winningNumbers.contains(number)) {
                    matchCount++;
                }
            }

            // 보너스 번호 여부 검사
            boolean hasBonus = numbers.contains(bonusNumber);

            if (matchCount == rankRule.getMatchCount() && hasBonus) {
                count++;
            }
        }

        return new RankCount(rankRule, count);
    }



}
