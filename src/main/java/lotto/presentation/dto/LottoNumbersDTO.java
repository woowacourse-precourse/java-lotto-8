package lotto.presentation.dto;

import lotto.application.message.ErrorMessage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public record LottoNumbersDTO(List<Integer> winningNumbers, int bonusNumber) {

    public LottoNumbersDTO{
        validateSize(winningNumbers);
        validateDuplication(winningNumbers);
        validateRange(winningNumbers);
        validateBonusNumberRange(bonusNumber);
        validateDuplicationBetweenTwo(winningNumbers, bonusNumber);
    }


    // 당첨 번호가 6개인지 검증하는 메서드
    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_WINNING_SIZE.getMessage());
        }
    }

    // 당첨 번호에 중복된 숫자가 있는지 검증하는 메서드
    private void validateDuplication(List<Integer> numbers) {
        Set<Integer> unique = new HashSet<>(numbers);
        if (unique.size() != numbers.size()) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATED_WINNING_NUMBER.getMessage());
        }
    }

    // 당첨 번호 숫자가 1부터 45임을 검증하는 메서드
    private void validateRange(List<Integer> numbers) {
        for (int number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_RANGE.getMessage());
            }
        }
    }

    // 보너스 번호가 1부터 45임을 검증하는 메서드
    private void validateBonusNumberRange(int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_BONUS_RANGE.getMessage());
        }
    }

    // 보너스 번호가 당첨번호와 겹치는 것을 검증하는 메서드
    private void validateDuplicationBetweenTwo(List<Integer> numbers, int bonusNumber) {

        if (numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATED_WITH_BONUS.getMessage());
        }
    }

}
