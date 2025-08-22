import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void imprimirConta(String nome, String tipoConta, double saldo){

        System.out.printf("******************************\n"+
                "Dados do Cliente:\n"+
                "\nNome:              "+nome+
                "\nTipo da Conta:              "+tipoConta+
                "\nSaldo::               R$"+saldo+
                "\n\n******************************\n");

    }

    public static void main(String[] args) {

        String nome = "Paulo Henrique Pinheiro da Silva";
        String tipoConta = "Corrente";
        double saldo = 2500.00;
        double valor;

        int acao;

        boolean control = true;
        Scanner scan = new Scanner(System.in);
        System.out.printf("***********************************************************\n"+
                "Dados iniciais do Cliente:\n"+
                "\nNome:              "+nome+
                "\nTipo da Conta:              "+tipoConta+
                "\nSaldo::               R$"+saldo+
                "\n\n***********************************************************\n");

        while (control) {
            System.out.println("\nOperações:\n\n1- Consultar Saldo:\n2- Receber Saldo\n3- Transferir Valor\n4- Sair\n\n");

            System.out.println("Digite a opção Desejada:");
            acao = scan.nextInt();
            switch(acao){
                case 1://Consultar saldo
                    imprimirConta(nome, tipoConta, saldo);
                    break;
                case 2://Receber Valor
                    System.out.println("Qual o valor?\n");
                    valor = scan.nextDouble();
                    if (valor > 0 ){
                        saldo += valor;
                    }
                    else{
                        System.out.println("Impossivel receber esse valor!");
                    }
                    break;
                case 3://Transferir Valor
                    System.out.println("Qual o valor?\n");
                    valor = scan.nextDouble();
                    if (valor > 0 && valor < saldo){
                        saldo -= valor;
                    }
                    else{
                        System.out.println("Impossivel transferir esse valor!");
                    }
                    break;
                case 4://sair
                    control = false;
                    break;
            }
        }
    }


}


