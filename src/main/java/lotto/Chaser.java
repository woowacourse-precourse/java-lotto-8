package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;


//로또 구매자
public class Chaser {


    //구매자가 구매한 로또들
    private final List<Lotto> purchasedLotto;

    public Chaser() {
        this.purchasedLotto = new ArrayList<>();
    }

    // 로또 구매하는 함수
    public int purchaseLotto(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);

        System.out.println();
        System.out.println(purchaseAmount / 1000 + "개를 구매했습니다.");

        return purchaseAmount / 1000;
    }


    // 구매한 로또 각각에 번호를 입력하는 함수
    public void tryToLotto(int count) {
        for (int i = 0; i < count; i++) {
            List<Integer> numbers = pickLottoNumbers();
            Lotto lotto = new Lotto(numbers);
            purchasedLotto.add(lotto);
            printLotto(numbers);
        }
    }

    // 로또 한장의 번호를 고르는 함수
    private List<Integer> pickLottoNumbers() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }

    // 로또 번호 출력 함수
    private void printLotto(List<Integer> numbers) {
        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        sortedNumbers.sort(Integer::compareTo);
        System.out.println(sortedNumbers);
    }


    // 당첨 확인 함수
    public List<LottoResult> compareWith(WinningLotto winningLotto) {
        List<LottoResult> results = new ArrayList<>();

        for (Lotto myLotto : purchasedLotto) {
            LottoResult result = winningLotto.determineRank(myLotto);
            if (result != null) {
                results.add(result);
            }
        }

        return results;
    }

    //----------------- 계산 관련 함수 -----------------

    // 수익률 계산 함수
    public double calculateReturnRate(List<LottoResult> results, int purchaseAmount) {
        int totalPrize = calculateTotalPrize(results);
        return Math.round((double) totalPrize / purchaseAmount * 1000) / 10.0;
    }

    // 총 당첨금 계산 (private 헬퍼 메서드)
    private int calculateTotalPrize(List<LottoResult> results) {
        int total = 0;
        for (LottoResult result : results) {
            total += result.getPrize();
        }
        return total;
    }


    //금액 유효성 검사
    private void validatePurchaseAmount(int purchaseAmount) {
        if (purchaseAmount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    // 테스트용 getter
    public List<Lotto> getPurchasedLotto() {
        return purchasedLotto;
    }

}