    package lotto.service;

    import lotto.Lotto;
    import java.util.ArrayList;
    import java.util.Collections;
    import java.util.List;
    import java.util.function.Supplier;

    public class LottoService {

        private List<List<Integer>> randomNumbers = new ArrayList<>();
        private final WinningResult result;

        public void initWinning() {
            result.init();
        }


        public LottoService(WinningResult result) {
            this.result = result;
        }

        public void generateTickets(int count, Supplier<List<Integer>> generateNumber) {
            for (int i = 0; i < count; i++) {
                randomNumbers.add(new ArrayList<>(generateNumber.get()));
            }
            showRandomNumbers();
        }

        public void showRandomNumbers() {
            randomNumbers.stream()
                    .forEach(randomNumbers -> {
                        sortRandomNumbers(randomNumbers);
                        System.out.println(randomNumbers);
                    });
        }

        public void sortRandomNumbers(List<Integer> numbers) {
            Collections.sort(numbers);
        }

        public void calculateEarningRate(int totalPrice) {
            int winningAmount = result.getWinningAmount();

            double rate = winningAmount / (double) totalPrice * 100;
            System.out.println("총 수익률은 " + String.format("%.1f", rate) + "%입니다.");
        }


        public void print(int totalPrice) {
            result.printResult();
            calculateEarningRate(totalPrice);
        }


        public void evaluateWinningResults(int bonusNumber, Lotto lotto) {

            for (List<Integer> randomNumber : randomNumbers) {
                long count = lotto.countMatchNumbers(randomNumber);

                if (count < 3) continue;
                if (count == 5) {
                    result.addWinning(WinningRank.findWinningRank(count, isBonus(bonusNumber, randomNumber)).name());
                    continue;
                }
                result.addWinning(WinningRank.findWinningRank(count, false).name());
            }
        }

        private boolean isBonus(int bonusNumber, List<Integer> randomNumber) {
            return randomNumber.contains(bonusNumber);
        }





    }
