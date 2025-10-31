package lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoFactory {

    private final LottoNumberGenerator generator;

    public LottoFactory(LottoNumberGenerator generator) {
        this.generator = generator;
    }

    public List<Lotto> createAuto(int amount) {
        List<Lotto> lottos = new ArrayList<>();
        for(int i = 0; i < amount; i++) {
            lottos.add(createAuto());
        }
        return lottos;
    }

    public Lotto createAuto(){
       try {
           return new Lotto(generator.generate());
       }catch (IllegalArgumentException e){
           throw new IllegalStateException(e.getMessage());
       }
    }
}
