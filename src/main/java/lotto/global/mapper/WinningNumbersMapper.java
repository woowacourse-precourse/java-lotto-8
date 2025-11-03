package lotto.global.mapper;

import lotto.domain.WinningNumbers;
import lotto.global.dto.WinningNumbersDto;

public class WinningNumbersMapper {

    public static WinningNumbersDto toDto(WinningNumbers winningNumbers) {
        return new WinningNumbersDto(
                winningNumbers.getNumbers(),  // 리스트
                winningNumbers.getBonusNumber() // 보너스 번호
        );
    }

    public static WinningNumbers toDomain(WinningNumbersDto dto) {
        return new WinningNumbers(dto.winningNumbers(), dto.bonusNumber());
    }
}
