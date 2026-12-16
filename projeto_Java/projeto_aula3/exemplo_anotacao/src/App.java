public class App {
    @SuppressWarnings("deprecation")
    public static void main(String[] args) throws Exception {
        atividade circulo = new atividade(5);
        System.out.println(circulo);

        ApiQualquer a = new ApiQualquer();
        a.metodo_original();
    }
}

class ApiQualquer {
    @Deprecated
    public void metodo_original (){
        System.err.println("metodo original");
    }

    public void metodo_moderno (){
        System.err.println("metodo moderno");
    }

}