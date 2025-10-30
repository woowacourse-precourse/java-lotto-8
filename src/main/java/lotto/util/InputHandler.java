package lotto.util;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;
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

	public static Lotto getWinningNumbers(){
		while(true){
			try{
				String input = Console.readLine();
				Lotto numbers = new Lotto(parseCsvToInts(input));
				return numbers;
			} catch (NumberFormatException e) {
				System.out.println("[ERROR] 숫자만 입력해주세요. 예) 1,2,3,4,5,6");
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	public static int getBonusNumber(Lotto winningNumbers){
		while(true){
			try{
				String input = Console.readLine();
				int bonusNumber = Integer.parseInt(input);
				LottoValidator.validateBonusNumber(bonusNumber, winningNumbers);
				return bonusNumber;
			} catch (NumberFormatException e) {
				System.out.println("[ERROR] 보너스 번호는 숫자로 입력해주세요.");
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}

	}
	private static List<Integer> parseCsvToInts(String input){
		return Arrays.stream(input.split(","))
			.map(String::trim)
			.map(Integer::parseInt)
			.collect(Collectors.toList());
	}
}
