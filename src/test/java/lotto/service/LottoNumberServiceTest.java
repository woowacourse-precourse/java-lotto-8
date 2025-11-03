package lotto.service;

import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.exception.InvalidInputException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoNumberServiceTest {
    private static final int LOTTO_SIZE = 6;
    private static final int LOTTO_MIN_NUMBER = 1;
    private static final int LOTTO_MAX_NUMBER = 45;
    private static final int INDEX_OFFSET = 1;
    private static final int REPEAT_COUNT = 100;
    private static final int START_INDEX = 0;
    private static final int SINGLE_TICKET = 1;
    private static final Lotto WINNING_LOTTO = new Lotto(List.of(1, 2, 3, 4, 5, 6));
    private static final BonusNumber WINNING_BONUS = new BonusNumber(7);

    private final LottoNumberService service = new LottoNumberService();

    @ParameterizedTest()
    @ValueSource(ints = {1, 2, 5, 10})
    @DisplayName("요청한 개수만큼 로또 티켓이 생성된다")

    void tickets_whenCountGiven_returnsCorrectQuantity(int count) {
        // When
        LottoTickets tickets = service.generateRandomTickets(count);
        // Then
        assertThat(tickets.getTickets()).hasSize(count);
    }

    @ParameterizedTest()
    @ValueSource(ints = {1, 2, 5, 10})
    @DisplayName("생성된 각 로또 티켓이 유효한 규칙을 만족한다")
    void tickets_whenCountGiven_eachTicketValid(int count) {
        // When
        LottoTickets tickets = service.generateRandomTickets(count);
        // Then
        for (Lotto lotto : tickets.getTickets()) {
            assertLottoNumbersAreValid(lotto.getNumbers());
        }
    }

    @Test
    @DisplayName("여러 번 반복 호출하면 매번 유효한 규칙을 만족한다")
    void tickets_manyTimes_alwaysValid() {
        // When & Then
        for (int i = START_INDEX; i < REPEAT_COUNT; i++) {
            LottoTickets tickets = service.generateRandomTickets(SINGLE_TICKET);
            assertLottoNumbersAreValid(tickets.getTickets().get(START_INDEX).getNumbers());
        }
    }

    @ParameterizedTest()
    @ValueSource(ints = {1, 2, 5, 10})
    @DisplayName("생성된 로또 번호는 오름차순으로 정렬되어 있다")
    void numbers_whenGenerated_sortedAscending(int count) {
        // When
        LottoTickets tickets = service.generateRandomTickets(count);
        // Then
        for (Lotto lotto : tickets.getTickets()) {
            assertThat(lotto.getNumbers()).isSorted();
        }
    }

    @ParameterizedTest()
    @ValueSource(ints = {1, 2, 5, 10})
    @DisplayName("생성된 로또 번호는 모두 1~45 범위에 있다")
    void numbers_whenGenerated_inValidRange(int count) {
        // When
        LottoTickets tickets = service.generateRandomTickets(count);
        // Then
        for (Lotto lotto : tickets.getTickets()) {
            assertThat(lotto.getNumbers())
                    .allSatisfy(number -> assertThat(number)
                            .isBetween(LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER));
        }
    }

    @ParameterizedTest()
    @ValueSource(ints = {1, 2, 5, 10})
    @DisplayName("생성된 로또 번호 내에 중복이 없다")
    void numbers_whenGenerated_noDuplicates(int count) {
        // When
        LottoTickets tickets = service.generateRandomTickets(count);
        // Then
        for (Lotto lotto : tickets.getTickets()) {
            assertThat(lotto.getNumbers())
                    .hasSize(LOTTO_SIZE)
                    .doesNotHaveDuplicates();
        }
    }

    @ParameterizedTest()
    @MethodSource("provideValidWinningCases")
    @DisplayName("정상적인 당첨번호와 보너스로 WinningLotto를 생성한다")
    void winningLotto_withValidInputs_createdSuccessfully(List<Integer> winningNumbers, int bonus) {
        // When
        WinningLotto winningLotto = service.createWinningLotto(
                new Lotto(winningNumbers),
                new BonusNumber(bonus)
        );
        // Then
        assertThat(winningLotto).isNotNull();
        assertThat(winningLotto.getLotto().getNumbers())
                .containsExactlyElementsOf(winningNumbers);
        assertThat(winningLotto.getBonusNumber().getNumber()).isEqualTo(bonus);
    }

    @ParameterizedTest()
    @MethodSource("provideInvalidWinningNumbersCases")
    @DisplayName("유효하지 않은 당첨번호로는 WinningLotto 생성이 실패한다")
    void winningLotto_withInvalidNumbers_throwsException(String caseDescription, List<Integer> winningNumbers) {
        // When & Then
        assertThatThrownBy(() -> service.createWinningLotto(
                new Lotto(winningNumbers),
                WINNING_BONUS
        ))
                .isInstanceOf(InvalidInputException.class);
    }

    @ParameterizedTest()
    @MethodSource("provideDuplicatedBonusCases")
    @DisplayName("보너스 번호가 당첨번호와 중복되면 WinningLotto 생성이 실패한다")
    void winningLotto_withDuplicateBonus_throwsException(List<Integer> winningNumbers, int bonus) {
        // When & Then
        assertThatThrownBy(() -> service.createWinningLotto(
                new Lotto(winningNumbers),
                new BonusNumber(bonus)
        ))
                .isInstanceOf(InvalidInputException.class);
    }

    @ParameterizedTest()
    @MethodSource("provideRankCases")
    @DisplayName("모든 등급 판정이 정확하게 동작한다")
    void rank_withMatchedNumbers_calculatedCorrectly(
            Rank expectedRank, List<Integer> lottoNumbers, String rankDescription) {
        // Given
        WinningLotto winningLotto = service.createWinningLotto(
                WINNING_LOTTO,
                WINNING_BONUS
        );
        // When
        Rank rank = winningLotto.calculateRank(new Lotto(lottoNumbers));
        // Then
        assertThat(rank).as(rankDescription).isEqualTo(expectedRank);
    }

    private static Stream<Arguments> provideValidWinningCases() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), 7),
                Arguments.of(List.of(10, 11, 12, 13, 14, 15), 16),
                Arguments.of(List.of(40, 41, 42, 43, 44, 45), 39));
    }

    private static Stream<Arguments> provideInvalidWinningNumbersCases() {
        return Stream.of(
                Arguments.of("개수 부족 (5개)", List.of(1, 2, 3, 4, 5)),
                Arguments.of("개수 초과 (7개)", List.of(1, 2, 3, 4, 5, 6, 7)),
                Arguments.of("범위 밖 - 최소값 (0)", List.of(0, 2, 3, 4, 5, 6)),
                Arguments.of("범위 밖 - 최대값 (46)", List.of(1, 2, 3, 4, 5, 46)),
                Arguments.of("중복 번호 포함", List.of(1, 2, 3, 3, 5, 6)));
    }

    private static Stream<Arguments> provideDuplicatedBonusCases() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), 6),
                Arguments.of(List.of(10, 11, 12, 13, 14, 15), 15),
                Arguments.of(List.of(40, 41, 42, 43, 44, 45), 45));
    }

    private static Stream<Arguments> provideRankCases() {
        return Stream.of(
                Arguments.of(Rank.FIRST, List.of(1, 2, 3, 4, 5, 6), "6개 일치 → 1등(FIRST)"),
                Arguments.of(Rank.SECOND, List.of(1, 2, 3, 4, 5, 7), "5개 + 보너스 → 2등(SECOND)"),
                Arguments.of(Rank.THIRD, List.of(1, 2, 3, 4, 5, 45), "5개만 → 3등(THIRD)"),
                Arguments.of(Rank.FOURTH, List.of(1, 2, 3, 4, 44, 45), "4개 → 4등(FOURTH)"),
                Arguments.of(Rank.FIFTH, List.of(1, 2, 3, 43, 44, 45), "3개 → 5등(FIFTH)"),
                Arguments.of(Rank.MISS, List.of(1, 2, 42, 43, 44, 45), "2개 이하 → 미당첨(MISS)"));
    }

    private void assertLottoNumbersAreValid(List<Integer> numbers) {
        assertThat(numbers).as("로또 번호는 6개여야 함").hasSize(LOTTO_SIZE);
        assertThat(numbers).as("로또 번호는 1~45 범위여야 함")
                .allSatisfy(number -> assertThat(number)
                        .isBetween(LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER));
        assertThat(hasNoDuplicate(numbers)).as("로또 번호는 중복이 없어야 함").isTrue();
        assertThat(isSorted(numbers)).as("로또 번호는 오름차순으로 정렬되어야 함").isTrue();
    }

    private boolean hasNoDuplicate(List<Integer> numbers) {
        Set<Integer> unique = new HashSet<>(numbers);
        return unique.size() == numbers.size();
    }

    private boolean isSorted(List<Integer> numbers) {
        for (int i = INDEX_OFFSET; i < numbers.size(); i++) {
            int previous = numbers.get(i - INDEX_OFFSET);
            int current = numbers.get(i);
            if (previous > current) {
                return false;
            }
        }
        return true;
    }
}