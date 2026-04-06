import java.util.Scanner;

public class Main{
    public static void main (String[] args){
     Scanner sc = new Scanner(System.in);

     String usuarioCorreto = "gustavo";
     String senhaCorreta = "1234";

     System.out.print("Digite o usuario: ");
     String usuario = sc.nextLine();

     System.out.print("Digite a senha: ");
     String senha = sc.nextLine();

     if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)){
        System.out.println("Login Realizado com sucesso!");
         }
else{
    System.out.println("Usuario ou senha incorretos.");
}





    }
}