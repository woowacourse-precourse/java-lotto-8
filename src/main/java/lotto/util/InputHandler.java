package lotto.util;
import camp.nextstep.edu.missionutils.Randoms;
import camp.nextstep.edu.missionutils.Console;
import lotto.validator.LottoValidator;

public class InputHandler {

	public static int getMoney(){
		while(true){
			try{
				String input = Console.readLine();
				int money = Integer.parseInt(input);
				LottoValidator.validateMoney(money);
				return money;
			} catch(NumberFormatException e){
				System.out.println("[ERROR] 구입금액은 숫자로 입력해주세요.");
			} catch (IllegalArgumentException e){
				System.out.println(e.getMessage());
			}
		}

	}
}
