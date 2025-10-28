package Model;


import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import java.util.ArrayList;
import java.util.List;
import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class AmountTest {
    @DisplayName("1등 상금인 2,000,000,000원을 반환하는지 확인")
    @Test
    public void 등수가_1등일때_당첨금액_확인(){
        Lotto lotto = new Lotto(new ArrayList<Integer>(List.of(1,2,3,4,5,6)),1);
        assertThat(lotto.amount()).isEqualTo(2_000_000_000);
    }

    @DisplayName("2등 상금인 30,000,000원을 반환하는지 확인")
    @Test
    public void 등수가_2등일때_당첨금액_확인(){
        Lotto lotto = new Lotto(new ArrayList<Integer>(List.of(1,2,3,4,5,6)),2);
        assertThat(lotto.amount()).isEqualTo(30_000_000);
    }

    @DisplayName("3등 상금인 1,500,000원을 반환하는지 확인")
    @Test
    public void 등수가_3등일때_당첨금액_확인(){
        Lotto lotto = new Lotto(new ArrayList<Integer>(List.of(1,2,3,4,5,6)),3);
        assertThat(lotto.amount()).isEqualTo(1_500_000);
    }

    @DisplayName("4등 상금인 50,000원을 반환하는지 확인")
    @Test
    public void 등수가_4등일때_당첨금액_확인(){
        Lotto lotto = new Lotto(new ArrayList<Integer>(List.of(1,2,3,4,5,6)),4);
        assertThat(lotto.amount()).isEqualTo(50_000);
    }

    @DisplayName("5등 상금인 5,000원을 반환하는지 확인")
    @Test
    public void 등수가_5등일때_당첨금액_확인(){
        Lotto lotto = new Lotto(new ArrayList<Integer>(List.of(1,2,3,4,5,6)),5);
        assertThat(lotto.amount()).isEqualTo(5_000);
    }

    @DisplayName("꽝일 때 상금 0원을 반환하는지 확인")
    @Test
    public void 꽝일때_당첨금액_확인(){
        Lotto lotto = new Lotto(new ArrayList<Integer>(List.of(1,2,3,4,5,6)),6);
        assertThat(lotto.amount()).isEqualTo(0);
    }
}
