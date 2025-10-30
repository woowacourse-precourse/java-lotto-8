package lotto;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        //돈 입력 받기
        int money= inputMoney();
        //당첨 번호 입력 받기
        ArrayList<Integer> winningNumbers= readWinningNumbers();
        //보너스 번호 입력 받기
        int bonus=readBonus();




    }
    //인풋 받기 함수
    private static int inputMoney(){
        while (true){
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
    private static ArrayList<Integer> readWinningNumbers() {
        while (true) {
            try {
                String input = readLine();
                return parseWinningNumbers(input);
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

    private static ArrayList<Integer> parseWinningNumbers(String input) {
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
            try {
                return Integer.parseInt(readLine());
            }catch (IllegalArgumentException e) {
                System.out.println("[ERROR] 보너스 숫자는 숫자여야 합니다");
            }
        }
    }

}
