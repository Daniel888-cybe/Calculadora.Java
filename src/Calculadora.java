//NOME:DANIEL ANDRADE LOPES
//MATRICULA:1261946795
public class Calculadora {


    public static int maior(int a, int b) {
        if (a > b) {
            return a;  
        } else {
            return b; 
       }
    }


    public static void main(String[] args) {
        int maximo = maior(10, 42);
        System.out.println("O maior é: " + maximo);
    }
}

