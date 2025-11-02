package lotto.view;

import lotto.dto.CategoryDTO;
import lotto.dto.ResultDTO;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 콘솔에 출력을 담당하는 클래스입니다.
 * 랜덤으로 발행된 로또, 당첨 통계, 수익률을 출력합니다.
 */
public class OutputView {
    private final String LOTTOS_HEADER = "%d개를 구매했습니다.\012";
    private final String RESULT_HEADER = "당첨 통계\012---";
    private final String RESULT_PROMPT_EXCEPT_2ND = "%d개 일치 (%,d원) - %d개\012";
    private final String RESULT_PROMPT_2ND = "%d개 일치, 보너스 볼 일치 (%,d원) - %d개\012";
    private final String TOTAL_PROFIT_PROMPT = "총 수익률은 %.1f%%입니다.";

    /**
     * 2등을 구분하기 위한 2등 당첨 금액입니다.
     * 2등의 경우 출력 문구가 달라지기 때문에, 이 상수를 통해 그 외 케이스들과 구분합니다.
     */
    private final int secondPrize = 30000000;

    public void printLottosHeader(int amount) {
        System.out.println();
        System.out.printf(LOTTOS_HEADER, amount);
    }

    public void printLottos(List<Set<Integer>> lottos) {
        lottos.forEach(this::printSingleLotto);
        System.out.println();
    }

    private void printSingleLotto(Set<Integer> lotto) {
        System.out.println(lotto.stream()
                .sorted()
                .collect(Collectors.toList()));
    }

    public void printResultHeader() {
        System.out.println();
        System.out.println(RESULT_HEADER);
    }

    /**
     * 당첨 결과를 출력합니다.
     * 상금을 기준으로 오름차순으로 정렬하여 출력합니다.
     *
     * @param categories 각 순위에 해당하는 일치 개수와 상금(DTO)
     * @param results    각 순위에 해당하는 상금과 해당 순위에 당첨된 횟수(DTO)
     */
    public void printLottosResults(List<CategoryDTO> categories, List<ResultDTO> results) {
        List<CategoryDTO> sortedCategories = sortCategories(categories);
        List<ResultDTO> sortedResults = sortResults(results);

        for (int i = 0; i < sortedCategories.size(); i++) {
            printSingleResult(sortedCategories.get(i), sortedResults.get(i));
        }
    }

    private List<CategoryDTO> sortCategories(List<CategoryDTO> categories) {
        return categories.stream()
                .sorted(Comparator.comparing(CategoryDTO::prize))
                .toList();
    }

    private List<ResultDTO> sortResults(List<ResultDTO> results) {
        return results.stream()
                .sorted(Comparator.comparing(ResultDTO::prize))
                .toList();
    }

    /**
     * 단일 로또의 당첨 결과를 포맷에 맞춰 출력합니다.
     * 2등인 경우는 분기 처리하여 별도의 포맷에 맞춥니다.
     *
     * @param category 일치 개수와 상금(DTO)
     * @param result   상금과 당첨 횟수(DTO)
     */
    private void printSingleResult(CategoryDTO category, ResultDTO result) {
        if (result.prize() == secondPrize) {
            System.out.printf(RESULT_PROMPT_2ND, category.matchCount(), category.prize(), result.number());
            return;
        }
        System.out.printf(RESULT_PROMPT_EXCEPT_2ND, category.matchCount(), category.prize(), result.number());
    }

    public void printProfitRate(double profitRate) {
        System.out.printf(TOTAL_PROFIT_PROMPT, profitRate);
    }
}
