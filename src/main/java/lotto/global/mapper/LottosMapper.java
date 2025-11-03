package lotto.global.mapper;

import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.global.dto.LottoDto;
import lotto.global.dto.LottosDto;

public class LottosMapper {

    public static Lottos toDomain(LottosDto dto) {
        List<Lotto> lottos;
        lottos = dto.lottos().stream()
                .map(lottoDto -> new Lotto(lottoDto.numbers()))  // LottoDto → Lotto
                .collect(Collectors.toList());
        return new Lottos(lottos);
    }

    // Domain → DTO 변환
    public static LottosDto toDto(Lottos lottos) {
        List<LottoDto> lottoDtos = lottos.getLottos().stream()
                .map(lotto -> new LottoDto(lotto.getNumbers()))
                .collect(Collectors.toList());
        return new LottosDto(lottoDtos);
    }
}
