package lotto.util;

import lotto.exception.InputBlankException;
import lotto.exception.MoneyUnitDivideException;
import lotto.exception.MoneyZeroException;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class MoneyValidatorTest {

    @Test
    void 정상_입력_테스트(){
        //given
        String input = "10000";
        //when&then
        Assertions.assertThatNoException().isThrownBy(()->MoneyValidator.validateReadLine(input));
    }


    @Test
    void 입력금액이_공백일때_테스트(){
        //given
        String input = " ";
        //when&then
        Assertions.assertThatThrownBy(()-> MoneyValidator.validateReadLine(input))
                .isInstanceOf(InputBlankException.class);
    }

    @Test
    void 입력금액이_없을때_테스트(){
        //given
        String input = "";
        //when&then
        Assertions.assertThatThrownBy(()-> MoneyValidator.validateReadLine(input))
                .isInstanceOf(InputBlankException.class);
    }

    @Test
    void 정상_금액_테스트(){
        //given
        int input = 10000;
        //when&then
        Assertions.assertThatNoException().isThrownBy(()->MoneyValidator.validateMoney(input));
    }

    @Test
    void 금액이_1000원_단위가_아닐때(){
        //given
        int input = 10400;
        //when&then
        Assertions.assertThatThrownBy(()-> MoneyValidator.validateMoney(input))
                .isInstanceOf(MoneyUnitDivideException.class);
    }

    @Test
    void 금액이_0원일때(){
        //given
        int input = 0;
        //when&then
        Assertions.assertThatThrownBy(()-> MoneyValidator.validateMoney(input))
                .isInstanceOf(MoneyZeroException.class);
    }
}