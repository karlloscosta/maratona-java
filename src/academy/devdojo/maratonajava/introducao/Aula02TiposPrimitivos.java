package academy.devdojo.maratonajava.introducao;

public class Aula02TiposPrimitivos {
    static void main(String[] args) {
        //tipos prmitivos
        //int, double, float, char, byte, short, long, boolean
        //type nomeVariavel = valor;
        int age = 23;
        double salarioDouble = 2000.0D; //8bytes
        float salarioFloat = 2500.0F; // 4bytes
        byte ageByte = 10;
        short idadeShort = 10;
        boolean verdadeiro = true;
        boolean falso = false;
        char  caractere = '\u0041'; //pode usar codifcao ASC
        System.out.println("a idade e " + age + " anos");
        System.out.println(salarioDouble);
        System.out.println(salarioFloat);
        System.out.println(ageByte);
        System.out.println(caractere);
    }
}
