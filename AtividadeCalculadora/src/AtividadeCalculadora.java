import java.util.Scanner;

public class AtividadeCalculadora{
    
    // calcular a média de 3 notas
    public static double calcularMedia(double nota1, double nota2, double nota3) {		    // Recebe três notas como parâmetros (double) e retorna a média aritmética
        return (nota1 + nota2 + nota3) / 3; // Calcula e retorna a média
    }
    
    // verificar se o aluno foi aprovado ou reprovado
   
    public static String verificarAprovacao(double media) {		
        if (media >= 7) {
            return "Aprovado"; // retorna aprovado se condição for verdadeira
        } else {
            return "Reprovado"; // retorna reprovado caso contrário
        }
    }
    
    // exibir o resultado formatado
    public static void exibirResultado(String nome, double media, String status) {
        System.out.println("Aluno: " + nome + ", Média: " + media + ", Status: " + status); // mostra a mensagem na tela
    }
    
    //principal (main) onde o programa é executado
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Cria um objeto Scanner para ler entradas
        
        //Usa um laço FOR para processar 3 alunos diferentes
        for (int i = 1; i <= 3; i++) { // Loop de 1 a 3 (para 3 alunos)
        	
            //para cada aluno, pede o nome
            System.out.print("Digite o nome do aluno " + i + ": ");
            String nome = scanner.nextLine(); // Lê o nome do aluno
            
            // Pede as 3 notas
            System.out.print("Digite a primeira nota: ");
            double nota1 = scanner.nextDouble(); // Lê a primeira nota
            System.out.print("Digite a segunda nota: ");
            double nota2 = scanner.nextDouble(); // Lê a segunda nota
            System.out.print("Digite a terceira nota: ");
            double nota3 = scanner.nextDouble(); // Lê a terceira nota
            
            // Calcula a média usando o calcularMedia
            double media = calcularMedia(nota1, nota2, nota3);
            
            // verifica aprovação 
            String status = verificarAprovacao(media);
            
            // Exibe o resultado 
            exibirResultado(nome, media, status);
            
            scanner.nextLine(); // Consome a linha nova restante para evitar problemas no próximo loop
        }
        scanner.close(); // Fecha o scanner ao final do programa
    }
}