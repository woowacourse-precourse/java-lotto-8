package lotto.global.mapper;

import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.global.dto.LottoDto;

public class LottoMapper {

    public static LottoDto toDto(Lotto lotto) {
        return new LottoDto(lotto.getNumbers());
    }

    public static List<LottoDto> toDtoList(List<Lotto> lottos) {
        return lottos.stream()
                .map(LottoMapper::toDto)
                .collect(Collectors.toList());
    }
}
