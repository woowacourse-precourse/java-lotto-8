package lotto.Input;

public class BudgetStrategy implements InputStrategy<Integer>{

    @Override
    public Integer parseInput(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 숫자 형태여야합니다.");
        }
    }

    @Override
    public void validate(Integer budget) {
        if (budget <= 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 0원보다 커야합니다.");
        }
        if(budget % 1000 != 0){
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1000원 단위여야 합니다.");
        }
    }
}
