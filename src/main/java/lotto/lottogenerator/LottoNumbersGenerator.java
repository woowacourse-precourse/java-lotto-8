package lotto.lottogenerator;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.randomnumbergenerator.RandomNumberGenerator;

import java.util.*;

/**
 * 무상태로 설계
 * 오름차순으로 정렬된 로또 번호를 반환하는 역할
 */
public class LottoNumbersGenerator {

    private final static int START = 1;
    private final static int END = 45;
    private final RandomNumberGenerator randomNumberGenerator;

    public LottoNumbersGenerator(RandomNumberGenerator randomNumberGenerator) {
        this.randomNumberGenerator = randomNumberGenerator;
    }

    public int generateSingleLottoNumber(int start, int end) {
        return randomNumberGenerator.generateRandomNumberInRange(start, end);
    }

    public List<Integer> initializeLottoNumbers() {
        final Set<Integer> lottoNumbers = new HashSet<>();
        while (lottoNumbers.size() < 6)
            lottoNumbers.add(generateSingleLottoNumber(START, END));
        return getSortedLottoNumbersASC(lottoNumbers);
    }

    public List<Integer> getSortedLottoNumbersASC(Set<Integer> lottoNumbers){
        List<Integer> sortedLottoNumbers = new ArrayList<>(lottoNumbers);
        Collections.sort(sortedLottoNumbers);
        return sortedLottoNumbers;
    }

}
