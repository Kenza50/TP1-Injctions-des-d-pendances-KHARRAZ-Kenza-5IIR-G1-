package metier;

import dao.ICalcul;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Gestion implements IGestion{
    @Autowired
    @Qualifier("cal1")
    private ICalcul calcul;
    @Override
    public double calcul() {
        return calcul.getValue()*10;
    }
    public void setCalcul(ICalcul calcul) {
        this.calcul = calcul;
    }
}
