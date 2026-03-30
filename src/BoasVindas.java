import java.util.Scanner;

public class BoasVindas {

    // Boas Vindas ao Usuario.
    //Preenchendo os dados : nome completo, cpf,idade, peso, altura, estado civil.
    // exibindo os dados


    public static void main(String[] args) {

        System.out.println("Ola seja bem vido!! ");

        System.out.println("Um prazer te receber não esquece de adicionar os seus DADOS!!");

        Scanner teclado = new Scanner(System.in);

        System.out.println("Informe o Seu Nome Completo: ");
        String nomeCompleto =teclado.nextLine();
        System.out.println("O seu nome é :" +nomeCompleto);

        System.out.println("Informe o seu CPF: ");
        String cpf = teclado.nextLine();
        System.out.println("Seu CPF é : " +cpf);

        System.out.println("Informe a sua Idade: ");
        int idade = teclado.nextInt();
        System.out.println("Sua Idade é: " +idade);

        System.out.println("Informe o seu Peso:");
        double peso = teclado.nextDouble();
        System.out.println(("Seu Peso é : "+peso));

        System.out.println("Informe a sua Altura:");
        float altura = teclado.nextFloat();
        System.out.println("Sua Altura é : " +altura);

        System.out.println("Informe seu Estado Civil: ");
        String estadoCivil = teclado.nextLine();
        System.out.println("Você é : " +estadoCivil);

        System.out.println("Parbéns você realizou o Cadastro Completo!!");
        System.out.println("Estamos felizes por você!!");

        teclado.close();

    }
}
