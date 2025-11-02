package lotto.View;

import static camp.nextstep.edu.missionutils.Console.readLine;
import java.util.ArrayList;
import java.util.List;

public class LottoInput {
    public String readPurchasePrice(){
        System.out.println("구입급액을 입력해주세요.");

        return readLine();
    }

    public List<String> readLottoNums(int purchaseNum){
        System.out.println(purchaseNum+"개를 구매했습니다.");
        List<String> input = new ArrayList<String>();

        for(int i = 0; i < purchaseNum; i++){
            input.add(readLine());
        }

        return input;
    }
}
