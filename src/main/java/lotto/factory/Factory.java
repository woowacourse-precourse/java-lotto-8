package lotto.factory;

import lotto.domain.GameController;
import lotto.domain.GamePack.GamePack;
import lotto.domain.GamePack.LottoGame;
import lotto.domain.LottoPredictor;
import lotto.domain.LottoSeller;
import lotto.domain.strategy.CustomGenerate;
import lotto.domain.strategy.NumberGenerateStrategy;
import lotto.domain.strategy.RandomGenerate;
import lotto.view.InputView;
import lotto.view.OutputView;
import lotto.view.Viewer;

public final class Factory {

    private Factory() {
    }

    public static GameController gameController() {
        return new GameController(gamePack());
    }

    private static GamePack gamePack() {
        return new LottoGame(lottoSeller(), lottoPredictor(), viewer());
    }

    private static LottoSeller lottoSeller() {
        return new LottoSeller(randomStrategy());
    }

    private static LottoPredictor lottoPredictor() {
        return new LottoPredictor();
//        return new LottoPredictor(randomStrategy());
    }

    private static Viewer viewer() {
        return new Viewer(outputView(), inputView());
    }

    private static InputView inputView() {
        return new InputView();
    }

    private static OutputView outputView() {
        return new OutputView();
    }

    public static NumberGenerateStrategy randomStrategy() {
        return new RandomGenerate();
    }

    public static NumberGenerateStrategy customStrategy() {
        return new CustomGenerate();
    }
}
