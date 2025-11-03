package lotto.mapper;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;
import lotto.dto.LottoDto;
import lotto.dto.LottoResultDto;

import java.util.List;
import java.util.stream.Collectors;

public class LottoMapper {

    public static LottoDto toResponse(Lotto lotto) {
        List<Integer> numbers = lotto.toNumbers();
        return new LottoDto(numbers);
    }

    public static List<LottoDto> toResponse(List<Lotto> lottos) {
        List<LottoDto> lottoDtos = lottos.stream()
                .map(LottoMapper::toResponse)
                .collect(Collectors.toList());
        return lottoDtos;
    }

    public static List<LottoResultDto> toResponse(LottoResult lottoResult) {
        List<LottoResultDto> rankResults = List.of(Rank.values()).stream()
                .map(rank -> new LottoResultDto(
                        rank.matchCount(),
                        rank.prizeMoney(),
                        lottoResult.getCount(rank),
                        rank.isRequiresBonus()
                ))
                .collect(Collectors.toList());

        return rankResults;
    }

}
