package lotto.support;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.provider.Arguments;

public final class LottoTestCases {

    private LottoTestCases() {
    }

    public interface LottoCaseEntry {

        public String desc();
        public List<Integer> numbers();
    }

    public enum ValidCase implements LottoCaseEntry {
        LOTTO_NUMBERS_SIZE_IS_SIX_VALID("정상: 1~6 번호 6개", List.of(1, 2, 3, 4, 5, 6)),
        LOTTO_NUMBERS_IN_RANGE_ONE_TO_FORTYFIVE_VALID("정상: 1~45 범위 내 임의 번호", List.of(5, 10, 15, 20, 25, 30)),
        LOTTO_NUMBERS_UNSORTED_INPUT_VALID("정상: 정렬되지 않았지만 생성 시 정렬될 입력", List.of(5, 45, 10, 40, 20, 35));

        private final String desc;
        private final List<Integer> numbers;

        ValidCase(String desc, List<Integer> numbers) {
            this.desc = desc;
            this.numbers = numbers;
        }

        @Override
        public String desc() {
            return desc;
        }

        @Override
        public List<Integer> numbers() {
            return numbers;
        }
    }

    public enum InvalidCase implements LottoCaseEntry {
        LOTTO_NUMBERS_SIZE_IS_LESS_THAN_SIX_INVALID("예외: 개수가 6개 미만", List.of(1, 2, 3, 4, 5)),
        LOTTO_NUMBERS_SIZE_IS_GREATER_THAN_SIX_INVALID("예외: 개수가 6개 초과", List.of(1, 2, 3, 4, 5, 6, 7)),
        LOTTO_NUMBERS_DUPLICATED_INVALID("예외: 중복 번호 포함", List.of(1, 2, 3, 4, 5, 5)),
        LOTTO_NUMBERS_OUT_OF_RANGE_INVALID("예외: 1~45 범위를 벗어남", List.of(1, 2, 3, 4, 5, 46)),
        LOTTO_NUMBERS_HAS_NEGATIVE_INVALID("예외: 음수 포함", List.of(1, 2, 3, 4, -5, 6));

        private final String desc;
        private final List<Integer> numbers;

        InvalidCase(String desc, List<Integer> numbers) {
            this.desc = desc;
            this.numbers = numbers;
        }

        @Override
        public String desc() {
            return desc;
        }

        @Override
        public List<Integer> numbers() {
            return numbers;
        }
    }

    public static Stream<Arguments> isValidLottoNumbers() {
        return toArgumentsFromCases(ValidCase.values());
    }

    public static Stream<Arguments> isInvalidLottoNumbers() {
        return toArgumentsFromCases(InvalidCase.values());
    }

    private static <T extends Enum<T> & LottoCaseEntry> Stream<Arguments> toArgumentsFromCases(T[] values) {
        return Arrays.stream(values)
                .map(valuesCase -> Arguments.of(valuesCase.desc(), valuesCase.numbers()));
    }
}
