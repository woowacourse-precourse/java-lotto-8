package lotto.view.Input;

import camp.nextstep.edu.missionutils.test.NsTest;
import lotto.model.Lotto;
import lotto.view.InputValidator;
import lotto.view.InputView;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class InputLottoTest extends NsTest {
    Lotto lotto;
    @Test
    void 당첨번호_정상처리(){
        assertSimpleTest(() ->{
            run("1,2,3,4,5,6");
            assertThat(output()).contains("당첨 번호를 입력해 주세요.");
            assertThat(lotto.getNumbers()).isEqualTo(
                    List.of(1,2,3,4,5,6));
        });
    }

    @Test
    void 당첨번호_개수_예외(){
        assertSimpleTest(() -> {
            run("1", "1,2,3,4,5,6");
            assertThat(output().contains("당첨 번호를 입력해 주세요."));
            assertThat(output().contains("[ERROR] 로또 번호는 6개여야 합니다."));
            assertThat(lotto.getNumbers()).isEqualTo(
                    List.of(1,2,3,4,5,6));
        });
    }

    @Test
    void 당첨번호_개수_예외2(){
        assertSimpleTest(() -> {
            run("1,2,3,4,5,6,7,8", "1,2,3,4,5,6");
            assertThat(output().contains("당첨 번호를 입력해 주세요."));
            assertThat(output().contains("[ERROR] 로또 번호는 6개여야 합니다."));
            assertThat(lotto.getNumbers()).isEqualTo(
                    List.of(1,2,3,4,5,6));
        });
    }

    @Test
    void 당첨번호_범위_예외(){
        assertSimpleTest(() -> {
            run("-1,2,3,4,5,6", "1,2,3,4,5,49", "1,2,3,4,5,6");
            assertThat(output().contains("당첨 번호를 입력해 주세요."));
            assertThat(output().contains("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."));
            assertThat(output().contains("당첨 번호를 입력해 주세요."));
            assertThat(output().contains("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."));
            assertThat(lotto.getNumbers()).isEqualTo(
                    List.of(1,2,3,4,5,6));
        });
    }

    @Test
    void 당첨번호_중복_예외(){
        assertSimpleTest(()->{
            run("1,1,1,1,1,1", "1,2,3,4,5,6");
            assertThat(output().contains("당첨 번호를 입력해 주세요."));
            assertThat(output().contains("[ERROR] 로또 번호에 중복된 숫자가 있습니다."));
            assertThat(lotto.getNumbers()).isEqualTo(
                    List.of(1,2,3,4,5,6));
        });
    }

    @Test
    void 번호_띄어쓰기_예외(){
        assertSimpleTest(()->{
            run(" 1, 2 ,3, 4,5 ,6 ");
            assertThat(output().contains("당첨 번호를 입력해 주세요."));
            assertThat(lotto.getNumbers()).isEqualTo(
                    List.of(1,2,3,4,5,6));
        });
    }

    @Test
    void 문자입력_예외(){
        assertSimpleTest(()->{
            run("a,2,3,4,5,6", "1,2,3,4,5,6");
            assertThat(output().contains("당첨 번호를 입력해 주세요."));
            assertThat(output().contains("[ERROR] 숫자만 입력 가능합니다."));
            assertThat(lotto.getNumbers()).isEqualTo(
                    List.of(1,2,3,4,5,6));
        });
    }

    @Override
    public void runMain() {
        InputView inputView = new InputView(new InputValidator());
        lotto = inputView.collectLotto();
    }
}
