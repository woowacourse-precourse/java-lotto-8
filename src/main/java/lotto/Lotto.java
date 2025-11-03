package lotto;

import java.util.*;
import java.util.stream.Collectors;

public class Lotto {
    private final List<LottoNumber> numbers;

    public Lotto(List<Integer> numbers) {
        List<LottoNumber> mapNumbers = new ArrayList<>(numbers.stream().map(LottoNumber::new).toList());
        validate(mapNumbers);
        this.numbers = mapNumbers;
    }

    private void validate(List<LottoNumber> numbers) {
        validateNumbersSize(numbers);
        validateDuplicationNumbers(numbers);
    }

    private void validateNumbersSize(List<LottoNumber> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private void validateDuplicationNumbers(List<LottoNumber> numbers) {
        List<LottoNumber> combined = new ArrayList<>(numbers);

        if (this.numbers != null) {
            combined.addAll(this.numbers);
        }

        long distinctCount = combined.stream()
                .map(LottoNumber::getNumber)
                .distinct()
                .count();

        if (distinctCount != combined.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }
    public List<LottoNumber> getNumbers() {
        return this.numbers;
    }

    public void addLottoNumber(LottoNumber lottoNumber) {
        validateDuplicationNumbers(new ArrayList<>(List.of(lottoNumber)));
        numbers.add(lottoNumber);
    }

    public int getSameOrdinaryLottoNumberCount(List<LottoNumber> lottoNumbers) {
        List<Integer> numbers = this.numbers.stream()
                .map(LottoNumber::getNumber)
                .toList();

        long sameCount = lottoNumbers.stream()
                .map(LottoNumber::getNumber)
                .filter(numbers::contains)
                .count();

        return (int) sameCount;
    }

    public int getSameBonusLottoNumberCount(List<LottoNumber> lottoNumbers) {
        List<Integer> numbers = this.numbers.stream()
                .filter(lottoNumber -> lottoNumber.getType() == LottoNumberType.BONUS_NUMBER)
                .map(LottoNumber::getNumber)
                .toList();

        long sameCount = lottoNumbers.stream()
                .filter(lottoNumber -> lottoNumber.getType() == LottoNumberType.BONUS_NUMBER)
                .map(LottoNumber::getNumber)
                .filter(numbers::contains)
                .count();

        return (int) sameCount;
    }
}
