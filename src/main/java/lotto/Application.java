package lotto;

import lotto.controller.LottoController;
import lotto.io.*;
import lotto.service.LottoService;

public class Application {
  public static void main(String[] args) {
      LottoController lotto = new LottoController(
        new Input(),
        new Output(),
        new LottoService()
      );
      lotto.run();
  }
}
