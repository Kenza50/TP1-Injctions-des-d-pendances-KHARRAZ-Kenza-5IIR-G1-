package dao;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("cal1")
@Primary
public class ClasseV1 implements ICalcul{
    @Override
    public double getValue(){
        return 100;
    }

}
