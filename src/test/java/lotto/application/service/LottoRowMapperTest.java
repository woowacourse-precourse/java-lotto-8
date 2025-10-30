package lotto.application.service;

import lotto.application.port.inbound.model.LottoRow;
import lotto.domain.lotto.Lotto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoRowMapperTest {
    private LottoRowMapper lottoRowMapper;

    @BeforeEach
    void init() {
        lottoRowMapper = new LottoRowMapper();
    }

    @Test
    @DisplayName("매핑 테스트")
    void 매핑_테스트() {
        // give
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when
        LottoRow row = lottoRowMapper.toRow(lotto);

        // then
        assertThat(row).isEqualTo(new LottoRow(List.of(1, 2, 3, 4, 5, 6)));

    }

}
