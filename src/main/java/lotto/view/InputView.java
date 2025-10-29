package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.NoSuchElementException;

public class InputView
{
    public String readLine()
    {
//        try
//        {
            return Console.readLine();
//        }
//        catch (NoSuchElementException e)
//        {
//            throw new IllegalStateException(ErrorMessage.ERROR.getMessage() +
//                    ErrorMessage.EMPTYINPUT.getMessage() +
//                    ErrorMessage.ASKREPEAT.getMessage());
//        }
    }
}