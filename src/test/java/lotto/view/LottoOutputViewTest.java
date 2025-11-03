package lotto.view;

import camp.nextstep.edu.missionutils.test.NsTest;
import lotto.Application;
import lotto.constants.LottoRank;
import lotto.domain.Lotto;
import lotto.dto.LottoResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoOutputViewTest extends NsTest {
    private LottoOutputView lottoOutputView;

    @BeforeEach
    void setUp() {
        lottoOutputView = new LottoOutputView();
    }

    @Test
    void 발행한_로또_수량_및_번호를_출력한다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(8, 21, 23, 41, 42, 43)),
                new Lotto(List.of(3, 5, 11, 16, 32, 38)),
                new Lotto(List.of(7, 11, 16, 35, 36, 44)),
                new Lotto(List.of(1, 8, 11, 31, 41, 42)),
                new Lotto(List.of(13, 14, 16, 38, 42, 45)),
                new Lotto(List.of(7, 11, 30, 40, 42, 43)),
                new Lotto(List.of(2, 13, 22, 32, 38, 45)),
                new Lotto(List.of(1, 3, 5, 14, 22, 45))
        );

        lottoOutputView.printLottos(lottos);

        assertThat(output()).contains(
                "8개를 구매했습니다.",
                "[8, 21, 23, 41, 42, 43]",
                "[3, 5, 11, 16, 32, 38]",
                "[7, 11, 16, 35, 36, 44]",
                "[1, 8, 11, 31, 41, 42]",
                "[13, 14, 16, 38, 42, 45]",
                "[7, 11, 30, 40, 42, 43]",
                "[2, 13, 22, 32, 38, 45]",
                "[1, 3, 5, 14, 22, 45]"
        );
    }

    @Test
    void 당첨_내역을_출력한다() {
        LottoResult lottoResult = new LottoResult(
                Map.of(
                        LottoRank.FIFTH, 1,
                        LottoRank.FOURTH, 0,
                        LottoRank.THIRD, 0,
                        LottoRank.SECOND, 0,
                        LottoRank.FIRST, 0
                ),
                BigDecimal.valueOf(62.5)
        );

        lottoOutputView.printLottoResult(lottoResult);

        assertThat(output()).contains(
                "3개 일치 (5,000원) - 1개",
                "4개 일치 (50,000원) - 0개",
                "5개 일치 (1,500,000원) - 0개",
                "5개 일치, 보너스 볼 일치 (30,000,000원) - 0개",
                "6개 일치 (2,000,000,000원) - 0개",
                "총 수익률은 62.5%입니다."
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
