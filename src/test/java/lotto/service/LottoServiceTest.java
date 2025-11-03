package lotto.service;

import lotto.controller.LottoController;
import lotto.valid.InputValid;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoServiceTest {
  private LottoService lottoService;
  private InputValid inputValid;
  @BeforeEach
  void 객체생성(){
    lottoService = new LottoService();
    inputValid = new InputValid();
  }

}
