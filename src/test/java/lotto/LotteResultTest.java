package lotto;

import data.LottoResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.provider.ArgumentsSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

public class LotteResultTest {

    // 출처 : https://www.baeldung.com/parameterized-tests-junit-5#8-custom-argument-provider
    // https://docs.junit.org/current/user-guide/#writing-tests-parameterized-tests-sources-ArgumentsSource
    @ParameterizedTest
    @DisplayName("LottoResult의 getResult 테스트")
    @ArgumentsSource(LottoResultArgumentProvider.class)
    public void getResultTest(int matchCount, int bonusMatchCount, LottoResult expected) {
        assertThat(expected == LottoResult.getResult(matchCount, bonusMatchCount))
                .isEqualTo(true);
    }
}

class LottoResultArgumentProvider implements ArgumentsProvider {
    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {
        return Stream.of(
                Arguments.of(6, 0, LottoResult.FIRST_PLACE),
                Arguments.of(6, 0, LottoResult.FIRST_PLACE),
                Arguments.of(6, 1, LottoResult.FIRST_PLACE),
                Arguments.of(5, 1, LottoResult.SECOND_PLACE),
                Arguments.of(5, 0, LottoResult.THIRD_PLACE),
                Arguments.of(4, 0, LottoResult.FOURTH_PLACE),
                Arguments.of(4, 1, LottoResult.FOURTH_PLACE),
                Arguments.of(3, 0, LottoResult.FIFTH_PLACE),
                Arguments.of(3, 1, LottoResult.FIFTH_PLACE),
                Arguments.of(1, 1, LottoResult.NO_WIN)
        );
    }
}


