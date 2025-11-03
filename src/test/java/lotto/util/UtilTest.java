package lotto.util;

import lotto.domain.Lotto;
import lotto.exception.CustomException;
import lotto.util.Util;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class UtilTest {

    @Test
    @DisplayName("StringToInteger: 정상 변환")
    void stringToInteger_ValidString_ReturnsInteger() {
        // given
        String input = "12345";

        // when
        Integer result = Util.StringToInteger(input);

        // then
        assertEquals(12345, result);
    }

    @Test
    @DisplayName("StringToInteger: 숫자가 아닌 문자열 입력 시 예외 발생")
    void stringToInteger_InvalidString_ThrowsException() {
        // given
        String input = "abc";

        // when & then
        CustomException exception = assertThrows(CustomException.class, () -> {
            Util.StringToInteger(input);
        });

        assertEquals("[ERROR] 입력값이 숫자가 아닙니다.", exception.getMessage());
    }

    @Test
    @DisplayName("StringToSlitNumber: 정상 변환 및 정렬 확인")
    void stringToSlitNumber_ValidString_ReturnsSortedList() {
        // given
        String input = "6,5,4,3,2,1";
        List<Integer> expected = List.of(1, 2, 3, 4, 5, 6); // 정렬된 기대값

        // when
        List<Integer> result = Util.StringToSlitNumber(input);

        // then
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("StringToSlitNumber: 공백 포함 문자열 변환 및 정렬 확인")
    void stringToSlitNumber_WithSpaces_ReturnsSortedList() {
        // given
        String input = " 3, 1, 2 ";
        List<Integer> expected = List.of(1, 2, 3);

        // when
        List<Integer> result = Util.StringToSlitNumber(input);

        // then
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("StringToSlitNumber: 숫자가 아닌 값 포함 시 예외 발생")
    void stringToSlitNumber_InvalidInput_ThrowsException() {
        // given
        String input = "1,2,abc,4";

        // when & then
        CustomException exception = assertThrows(CustomException.class, () -> {
            Util.StringToSlitNumber(input);
        });

        assertEquals("[ERROR] 숫자가 아닌 값 포함되었습니다.", exception.getMessage());
    }

    @Test
    @DisplayName("getTickets: 구매 금액에 따른 티켓 수 계산")
    void getTickets_CalculatesCorrectly() {
        // given
        Integer money = 8000;

        // when
        Integer tickets = Util.getTickets(money);

        // then
        assertEquals(8, tickets);
    }

    @Test
    @DisplayName("getTickets: 1000원 미만 금액 계산 (자투리)")
    void getTickets_WithRemainder_CalculatesCorrectly() {
        // given
        Integer money = 1900;

        // when
        Integer tickets = Util.getTickets(money);

        // then
        assertEquals(1, tickets);
    }

    @Test
    @DisplayName("randomLottoNumbers: 요청한 개수, 범위, 중복 없음 확인")
    void randomLottoNumbers_GeneratesCorrectly() {
        // given
        int start = 1;
        int end = 45;
        int size = 6;

        // when
        List<Integer> numbers = Util.randomLottoNumbers(start, end, size);

        // then
        // 1. 개수 확인
        assertEquals(size, numbers.size());

        // 2. 중복 없음 확인
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        assertEquals(size, uniqueNumbers.size());

        // 3. 범위 확인
        boolean allInRange = numbers.stream().allMatch(n -> n >= start && n <= end);
        assertTrue(allInRange);
    }

    @Test
    @DisplayName("sortLottoNumbers: 리스트가 오름차순으로 정렬됨")
    void sortLottoNumbers_SortsList() {
        // given
        List<Integer> unsortedList = List.of(5, 1, 4, 2, 3);
        List<Integer> expected = List.of(1, 2, 3, 4, 5);

        // when
        List<Integer> sortedList = Util.sortLottoNumbers(unsortedList);

        // then
        assertEquals(expected, sortedList);
    }

    @Test
    @DisplayName("sortLottoNumbers: 원본 리스트를 변경하지 않음 (불변성)")
    void sortLottoNumbers_DoesNotMutateOriginal() {
        // given
        List<Integer> originalList = new ArrayList<>(List.of(3, 1, 2));
        List<Integer> originalCopy = new ArrayList<>(originalList);

        // when
        Util.sortLottoNumbers(originalList); // 정렬 수행

        // then
        assertEquals(originalCopy, originalList);
    }
}