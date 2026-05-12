import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int escolha;

        do {
            System.out.println("\n===== (C) =====");
            System.out.println("(1) Senha Criptografada");
            System.out.println("(2) Criar Senha");
            System.out.println("(0) Sair");
            System.out.print("R: ");
            escolha = scanner.nextInt();
            scanner.nextLine();
            switch(escolha){
                case 1:{
                    System.out.println("\n=== (1) ===");
                    System.out.print("Senha: ");
                    String senha = scanner.nextLine();

                    if(senha.length() <= 1) {
                        System.out.println("\n[ERRO] Tente novamente.");
                    }else{
                        int quantidade = 0;
                        Dados d = new Dados(senha, quantidade);
                        d.Troca();
                    }
                    break;
                }
                case 2:{
                    System.out.println("\n=== (2) ===");
                    System.out.print("Quantidade de caracteres?: ");
                    int quantidade = scanner.nextInt();

                    if(quantidade <= 0){
                        System.out.println("\n[ERRO] Tente novamente.");
                    }else {
                        String senha = "";
                        Dados d = new Dados(senha, quantidade);
                        d.mostrarSenha();
                    }
                }
                break;
                case 0:{
                    System.out.println("\n[Saíndo]");
                    break;
                }
                default:{
                    System.out.println("\n[ERRO] Tente novamente.");
                }
            }
        }while(escolha != 0);
    }
}