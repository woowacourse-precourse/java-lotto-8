package lotto.lottogenerator;

import lotto.lottogenerator.randomnumbergenerator.RandomNumberGenerator;

import java.util.*;

/**
 * 무상태로 설계
 * 오름차순으로 정렬된 로또 번호를 반환하는 역할
 */
public class LottoNumbersGenerator {

    public final static int START = 1;
    public final static int END = 45;
    private final static int COUNT = 6;

    private final RandomNumberGenerator randomNumberGenerator;

    public LottoNumbersGenerator(RandomNumberGenerator randomNumberGenerator) {
        this.randomNumberGenerator = randomNumberGenerator;
    }

    public List<Integer> generateLottoNumbers() {
        return getSortedLottoNumbersASC(randomNumberGenerator.generateUniqueNumbersInRangeWithCount(START, END, COUNT));
    }

    private List<Integer> getSortedLottoNumbersASC(List<Integer> lottoNumbers) {
        List<Integer> sorted = new ArrayList<>(lottoNumbers);
        Collections.sort(sorted);
        return sorted;
    }

}
