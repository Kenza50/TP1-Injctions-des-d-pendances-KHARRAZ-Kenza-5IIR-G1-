package presentation;
import dao.ICalcul;
import metier.Gestion;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringXML {
    public static void main(String[] args) {
        ApplicationContext context=new ClassPathXmlApplicationContext("SpringConfig.xml");
        ICalcul calclul=(ICalcul) context.getBean(ICalcul.class);
        System.out.println(calclul.getValue());
        Gestion gestion =context.getBean(Gestion.class);
        System.out.println(gestion.calcul());
    }
}