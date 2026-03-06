import model.Cliente;
import model.Hamburgueria;

public class Main {
    public static void main(String[] args) {

        Hamburgueria Hamburgueria = new Hamburgueria("Pão", "Carne", "Tomate", "Alface");

        System.out.println(Hamburgueria.getTodosIn());
    }
}
