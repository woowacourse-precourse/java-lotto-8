package lotto.Controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange;
import static lotto.Controller.PrintController.printLottoNumberList;
import static lotto.LottoNumber.getLottoNumber;
import static lotto.LottoNumber.setPickUpNumbers;

public class LottoRandomNumberDraw {

    public static void pickUpNumber() {
        int[][] temList = new int[getLottoNumber()][6];
        for (int i = 0; i < getLottoNumber(); i++) {
            List<Integer> list = new ArrayList<>(pickUniqueNumbersInRange(1, 45, 6));
            Collections.sort(list);
            temList[i] = list.stream().mapToInt(Integer::intValue).toArray();
        }
        setPickUpNumbers(temList);
        printLottoNumberList();
    }

}
