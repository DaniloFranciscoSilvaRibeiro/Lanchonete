package model;

public class Hamburgueria {

    private String ingrediente;
    private String ingrediente2;
    private String ingrediente3;
    private String ingrediente4;


    public Hamburgueria(String ingrediente, String ingrediente2, String ingrediente3, String ingrediente4) {
        this.ingrediente = ingrediente;
        this.ingrediente2 = ingrediente2;
        this.ingrediente3 = ingrediente3;
        this.ingrediente4 = ingrediente4;
    }
    public String getTodosIn(){
        return ingrediente + " " + ingrediente2 + " " + ingrediente3 + " " + ingrediente4;
    }

    public String getIngrediente() {
        return ingrediente;
    }

    public void setIngrediente(String ingrediente) {
        this.ingrediente = ingrediente;
    }

    public String getIngrediente2() {
        return ingrediente2;
    }

    public void setIngrediente2(String ingrediente2) {
        this.ingrediente2 = ingrediente2;
    }

    public String getIngrediente3() {
        return ingrediente3;
    }

    public void setIngrediente3(String ingrediente3) {
        this.ingrediente3 = ingrediente3;
    }

    public String getIngrediente4() {
        return ingrediente4;
    }

    public void setIngrediente4(String ingrediente4) {
        this.ingrediente4 = ingrediente4;
    }
}
