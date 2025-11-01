package lotto.service;

public class LottoService {

    public void validateCost(int cost){
        if(cost%1000 != 0){
            throw new IllegalArgumentException("1,000원 단위로 입력해주세요.");
        }
    }

}
