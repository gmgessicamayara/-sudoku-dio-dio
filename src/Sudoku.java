public class Sudoku {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Nenhum argumento fornecido.");
            return;
        }
        String[] entradas = args[0].split(" ");
        System.out.println("Processando " + entradas.length + " entradas do tabuleiro...");
        // Aqui você pode implementar a lógica para preencher o tabuleiro com base nas entradas
        for (String entrada : entradas) {
            System.out.println("Entrada: " + entrada);
        }
    }
}
