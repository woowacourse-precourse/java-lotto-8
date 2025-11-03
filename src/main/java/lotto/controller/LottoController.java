package lotto.controller;

import lotto.io.*;
import lotto.service.LottoService;

public class LottoController {
  private final Input input;
  private final Output output;
  private final LottoService lottoService;

  public LottoController(Input input, Output output, LottoService lottoService) {
    this.input = input;
    this.output = output;
    this.lottoService = lottoService;
  }

  public void run(){
    Integer count = input.inputAmount();
    output.printBuyStatus(count);
    output.printLottoPickNum(lottoService.pickNumbers(count));
    lottoService.setChoiceNumbers(input.inputChoiceNumber().inputBonusNumber());
    lottoService.printResult(count*1000);
  }

}
