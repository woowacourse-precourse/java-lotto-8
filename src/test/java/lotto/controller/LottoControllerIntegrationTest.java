package lotto.controller;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

public class LottoControllerIntegrationTest extends NsTest {

    @DisplayName("올바른 입력으로 전체 흐름이 정상 실행된다.")
    @Test
    void 전체_흐름_정상_작동() {
        assertSimpleTest(() -> {
            run("8000", "1,2,3,4,5,6", "7");

            assertThat(output()).contains(
                    "8개를 구매했습니다.",
                    "당첨 통계",
                    "3개 일치",
                    "4개 일치",
                    "5개 일치",
                    "6개 일치",
                    "총 수익률"
            );
        });
    }

    @Override
    public void runMain() {
        new LottoController().run();
    }

}
