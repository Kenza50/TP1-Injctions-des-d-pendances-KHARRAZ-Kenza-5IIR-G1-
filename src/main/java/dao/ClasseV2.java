package dao;

import org.springframework.stereotype.Component;

@Component("cal2")
public class ClasseV2 implements ICalcul {
    @Override
    public double getValue() {
        return 150;
    }
}
