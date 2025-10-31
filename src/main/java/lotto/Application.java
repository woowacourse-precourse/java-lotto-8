package lotto;

import static camp.nextstep.edu.missionutils.Console.readLine;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        //돈 입력 받기
        int money= inputMoney();
        //당첨 번호 입력 받기
        List<Integer> winningNumbers= readWinningNumbers();
        //보너스 번호 입력 받기
        int bonus=readBonus(winningNumbers);
        ArrayList<Lotto> lottoTickets = new ArrayList<>();
        //롯또 만들기
        System.out.println(money/1000+"개를 구매했습니다.");
        for (int i=0; i<money/1000;i++){
            Lotto lotto=new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6));
            lotto.printNumbers();
            lottoTickets.add(lotto);
        }
        //당첨 체크-> 그냥 list로 받고-> 나중에 steam으로 count 하자
        ArrayList<LottoRank> result= new ArrayList<>();
        for (Lotto lotto:lottoTickets){
            result.add(lotto.checkNumber(winningNumbers,bonus));
        }
        //당첨 통계
        System.out.println("당첨 통계");
        System.out.println("---");
        printWinningDetails(result);
        printWinningRate(result,money);


    }
    //당첨 비율 출력 함수
    private static void printWinningRate(ArrayList<LottoRank> result,int money){
        Long sum=0L;
        for (LottoRank lotto:result){
            sum+=lotto.getReward();
        }
        System.out.println(sum);
        double rate = ((double) sum / (double) money) * 100;
        rate = Math.round(rate * 10) / 10.0;
        System.out.println("총 수익률은 "+rate+"%입니다.");
    }
    //당첨 통계 출력 함수
    private static void printWinningDetails(ArrayList<LottoRank> result){

        Map<LottoRank, Long> resultMap = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            resultMap.put(rank, 0L);
        }

        result.stream()
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            .forEach(resultMap::put);

        List<LottoRank> sortedKeys = new ArrayList<>(resultMap.keySet());
        sortedKeys.sort(
            Comparator
                .comparingInt(LottoRank::getMatchCount)
                .thenComparing(LottoRank::isBonus)
        );
        for (LottoRank key:sortedKeys){
            if(key.getReward()==0L){
                continue;
            }
            System.out.println(key.getDescription()+" - "+resultMap.get(key)+"개");
        }
    }
    //인풋 받기 함수
    private static int inputMoney(){
        while (true){
            System.out.println("구입금액을 입력해 주세요.");
            String input= readLine();
            try{
                return parseValidatedNumber(input);
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }
    //valid 함수
    private static int parseValidatedNumber(String input) {
        int number;
        try {
            number = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력 가능합니다.");
        }

        if (number % 1000 != 0) {
            throw new IllegalArgumentException("1000으로 나누어 떨어지는 숫자만 입력 가능합니다.");
        }
        return number;
    }
    //당첨 번호 받기 함수
    private static List<Integer> readWinningNumbers() {
        while (true) {
            System.out.println("당첨 번호를 입력해 주세요.");
            try {
                String input = readLine();
                return parseWinningNumbers(input);
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

    private static List<Integer> parseWinningNumbers(String input) {
        try {
            List<Integer> numbers = Arrays.stream(input.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toCollection(ArrayList::new));
            if (numbers.size() != 6) {
                throw new IllegalArgumentException("로또 번호는 6개여야 합니다. (입력 예: 1,2,3,4,5,6)");
            }
            // 중복 검증
            if (new HashSet<>(numbers).size() != 6) {
                throw new IllegalArgumentException("로또 번호는 중복될 수 없습니다.");
            }

            // 1~45 범위 검증
            boolean invalidRange = numbers.stream().anyMatch(n -> n < 1 || n > 45);
            if (invalidRange) {
                throw new IllegalArgumentException("로또 번호는 1~45 사이의 숫자여야 합니다.");
            }
            return numbers;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력 가능합니다. (입력 예: 1,2,3,4,5,6)");

        }
    }
    //보너스 번호 받기 함수
    private static int readBonus(List<Integer> winningNumbers) {
        while (true) {
            System.out.println("보너스 번호를 입력해 주세요.");
            try {
                int bonus= Integer.parseInt(readLine());

                // 범위 검사 (1~45)
                if (bonus < 1 || bonus > 45) {
                    throw new IllegalArgumentException("보너스 번호는 1~45 사이의 숫자여야 합니다.");
                }

                // 당첨번호와 중복 검사
                if (winningNumbers.contains(bonus)) {
                    throw new IllegalArgumentException("보너스 번호는 당첨 번호와 중복될 수 없습니다.");
                }

                return bonus;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 보너스 번호는 숫자여야 합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

}
