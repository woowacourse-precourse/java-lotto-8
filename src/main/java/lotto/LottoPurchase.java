package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class LottoPurchase {
    private static final int LOTTO_PRICE = 1000;
    private static final String ERROR_PREFIX = "[ERROR] ";

    // 금액 검증 및 개수 계산
    public int calculateLottoCount(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
        return purchaseAmount / LOTTO_PRICE;
    }

    private void validatePurchaseAmount(int purchaseAmount) {
        // 양수 및 1000원 단위 검사)
        if (purchaseAmount <= 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 양수여야 합니다.");
        }

        if (purchaseAmount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 " + LOTTO_PRICE + "원 단위로 입력해야 합니다.");
        }
    }

    /**
     * 구입 금액에 해당하는 만큼 Lotto 객체를 발행하여 반환합니다.
     */
    public List<Lotto> buyLottos(int purchaseAmount) {
        int count = calculateLottoCount(purchaseAmount); // 금액 검증 및 개수 계산
        List<Lotto> purchasedLottos = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            List<Integer> numbers = generateLottoNumbers();
            // Lotto 객체 생성 시 내부적으로 번호 유효성 검증
            purchasedLottos.add(new Lotto(numbers));
        }

        return purchasedLottos;
    }

    private List<Integer> generateLottoNumbers() {
        // Randoms API를 사용하여 중복 없는 6개의 번호 생성
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }
}