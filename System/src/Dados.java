import java.util.Random;

public class Dados {
    Random random = new Random();

    String senha;
    int quantidade;

    public Dados(String senha, int quantidade){
        this.senha = senha;
        this.quantidade = quantidade;
    }

    public String Cripto(){
        String caracteres = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%&*";
        String novaSenha = "";
        for (int i = 0; i < senha.length(); i++){
            int indice = random.nextInt(caracteres.length());
            novaSenha += caracteres.charAt(indice);
        }
        return novaSenha;
    }
    public void Troca(){
        String[] Criptografia = new String[2];
        Criptografia[0] = senha;
        Criptografia[1] = Cripto();

        System.out.println("Senha criptografada: "+Criptografia[1]);
    }

    public String criarSenha(){
        String caracteres = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%&*-_";
        String novaSenha = "";

        for(int i = 0; i < quantidade; i++){
            int indice = random.nextInt(caracteres.length());
            novaSenha += caracteres.charAt(indice);
        }
        return novaSenha;
    }
    public void mostrarSenha(){
        String novaSenha = criarSenha();
        System.out.println("Nova senha: "+novaSenha);
    }
}