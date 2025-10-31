    package service;

    import camp.nextstep.edu.missionutils.Randoms;
    import lotto.Lotto;
    import java.util.ArrayList;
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

        public List<Integer> makeWinningNumbers(Supplier<List<Integer>> numberGenerator) {
            return numberGenerator.get();
        }


        public void makeAllNumbers(int count) {
            for (int i = 0; i < count; i++) {
                randomNumbers.add(makeWinningNumbers(
                        () -> Randoms.pickUniqueNumbersInRange(1, 45, 6))
                );
            }
        }


        public void print() {
            System.out.println(1);
            result.printResult();
        }


        public void countMatchingNumber(int bonusNumber) {

            for (List<Integer> randomNumber : randomNumbers) {
                long count = lotto.countMatchNumbers(randomNumber);

                if (count < 3) continue;
                if (count == 5) {
                    result.addWinning(WinningRank.findWinningRank(count, isBonus(bonusNumber, randomNumber)).name());
                }
                result.addWinning(WinningRank.findWinningRank(count, false).name());
            }
        }

        private boolean isBonus(int bonusNumber, List<Integer> randomNumber) {
            return randomNumber.contains(bonusNumber);
        }





    }
