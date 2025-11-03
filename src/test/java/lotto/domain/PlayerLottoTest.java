package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

import static org.assertj.core.api.Assertions.assertThat;

public class PlayerLottoTest {
    @Test
    void 구입금액에_따른_로또_갯수_일치_확인() {
        PlayerLotto playerLotto = new PlayerLotto(8);
        assertThat(playerLotto.size())
                .isEqualTo(8);
    }

    @Test
    void 구입_금액에_따른_로또_생성_정상작동_확인() {
        PlayerLotto playerLotto = new PlayerLotto(1);
        Lotto lotto = playerLotto.getLotto(0);
        StringTokenizer tokenizer = new StringTokenizer(lotto.toString(), ", ");
        List<Integer> lottoResult = new ArrayList<>();
        while (tokenizer.hasMoreTokens()) {
            int num = Integer.parseInt(tokenizer.nextToken());
            lottoResult.add(num);
        }
        assertThat(lottoResult).doesNotHaveDuplicates();
        assertThat(lottoResult).allMatch(n -> n > 0 && n <= 45);
    }
}
