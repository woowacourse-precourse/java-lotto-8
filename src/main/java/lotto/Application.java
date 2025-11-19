package lotto;

import java.util.ArrayList;
import java.util.List;

/**
 * 로또 프로그램의 진입점 (Main 클래스)
 * 전체 실행 흐름 :
 * 1. LottoMachine 생성
 * 2. LottoController 생성 후 run() 호출
 */
public class Application {

    public static void main(String[] args) {
        LottoMachine lottoMachine = new LottoMachine();
        LottoController controller = new LottoController(lottoMachine);
        controller.run(); // 프로그램 실행
    }
}