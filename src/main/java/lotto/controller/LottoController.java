package lotto.controller;

import lotto.util.InputHandler;
import lotto.service.LottoService;

public class LottoController {

    public static void run(){
        System.out.println("로또 구입 금액을 입력해 주세요.");
        int money = InputHandler.getMoney();
        int lottoCount = LottoService.calculateLottoCount(money);
        
        
    }
    
}
