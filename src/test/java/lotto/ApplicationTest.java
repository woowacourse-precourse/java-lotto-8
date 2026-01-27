package lotto;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class ApplicationTest extends NsTest {

    @Test
    @Disabled("Implementation pending")
    void basic_functionality_test() {
        assertSimpleTest(() -> {
            run("8000", "1,2,3,4,5,6", "7");
            assertThat(output()).contains(
                    "8" + "개를 구매했습니다.",
                    "3개 일치",
                    "4개 일치",
                    "5개 일치",
                    "5개 일치, 보너스 볼 일치",
                    "6개 일치",
                    "총 수익률은"
            );
        });
    }

    @Override
    protected void runMain() {
        Application.main(new String[]{});
    }
}