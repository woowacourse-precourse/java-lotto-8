package lotto.Service;

public class Validator {
    public static int validatePrice(String input){
        int purchase;

        try{
            purchase = Integer.parseInt(input);
        }catch(NumberFormatException e){
            throw new IllegalArgumentException("[ERROR] 올바른 숫자값이어야 합니다.");
        }

        return purchase;
    }

    public static int validateAmount(int price){
        if(price % 1000 != 0){
            throw new IllegalArgumentException("[ERROR] 1000 단위로만 구매해야 합니다.");
        }

        return price / 1000;
    }
}
