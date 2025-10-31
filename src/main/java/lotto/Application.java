package lotto;

import static camp.nextstep.edu.missionutils.Console.readLine;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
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
        int bonus=readBonus();
        ArrayList<Lotto> lottoTickets = new ArrayList<>();
        //롯또 만들기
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
        //당첨 비율
        double rate= Math.round(sum/money*100)*100;
        System.out.println("총 수익률은 "+rate+"%입니다.");
    }
    //당첨 통계 출력 함수
    private static void printWinningDetails(ArrayList<LottoRank> result){
        Map<LottoRank, Long> resultMap= result.stream()
            .collect(Collectors.groupingBy(
                    Function.identity(),
                    Collectors.counting()
                )
            );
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
            System.out.println(key.getDescription()+"-"+resultMap.get(key)+"개");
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
            return Arrays.stream(input.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toCollection(ArrayList::new));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력 가능합니다. (입력 예: 1,2,3,4,5,6)");
        }
    }
    //보너스 번호 받기 함수
    private static int readBonus() {
        while (true) {
            System.out.println("보너스 번호를 입력해 주세요.");
            try {
                return Integer.parseInt(readLine());
            }catch (IllegalArgumentException e) {
                System.out.println("[ERROR] 보너스 숫자는 숫자여야 합니다");
            }
        }
    }

}
