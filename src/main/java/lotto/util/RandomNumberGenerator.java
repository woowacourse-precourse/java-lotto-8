package lotto.util;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class RandomNumberGenerator {
    public static List<Integer> pickTicketNumbers(int min, int max, int n){
        List<Integer> ticketNumbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(min, max, n));
        ticketNumbers.sort(null);
        return ticketNumbers;
    }
}
