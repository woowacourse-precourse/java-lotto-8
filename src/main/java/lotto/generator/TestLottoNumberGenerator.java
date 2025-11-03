package lotto.generator;

import java.util.List;

public class TestLottoNumberGenerator implements LottoNumberGenerator{

    private final List<Integer> testNumbers;

    public TestLottoNumberGenerator(List<Integer> testNumbers){
        this.testNumbers = testNumbers;
    }

    @Override
    public List<Integer> generateLottoNumbers() {
        return testNumbers;
    }
}
