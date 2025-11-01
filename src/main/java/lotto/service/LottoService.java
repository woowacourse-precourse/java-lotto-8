    package lotto.service;

    import lotto.Lotto;
    import java.util.ArrayList;
    import java.util.Collections;
    import java.util.List;
    import java.util.function.Supplier;

    public class LottoService {

        private List<List<Integer>> randomNumbers = new ArrayList<>();
        private final WinningResult result;
        private final Lotto lotto;

        public void initWinning() {
            result.init();
        }


        public LottoService(Lotto lotto, WinningResult result) {
            this.lotto = lotto;
            this.result = result;
        }

        public void generateTickets(int count, Supplier<List<Integer>> generateNumber) {
            for (int i = 0; i < count; i++) {
                randomNumbers.add(generateNumber.get());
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


        public void print() {
            System.out.println(1);
            result.printResult();
        }


        public void evaluateWinningResults(int bonusNumber) {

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
