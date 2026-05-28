import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Menu {
    public static void main(String[] args) {

        Arvore arvore = new Arvore();
        String nomeArquivo = "musicas.txt";
        
        try {
            File arquivo = new File(nomeArquivo);
            Scanner leitorArquivo = new Scanner(arquivo);
            
            System.out.println("Carregando dados do arquivo...");

            leitorArquivo.nextLine();
            
            while (leitorArquivo.hasNextLine()) {
                String linha = leitorArquivo.nextLine();
                
                String[] dados = linha.split(";");
                int id = Integer.parseInt(dados[0]);
                String nome = dados[1];
                String artista = dados[2];
                double duracao = Double.parseDouble(dados[3]);
                Musica m = new Musica(id, nome, artista, duracao);
                arvore.inserirNo(m);
                System.out.println("Linha lida: " + linha);
            }
            leitorArquivo.close();
            System.out.println("Arquivo carregado com sucesso!\n");
            
        } catch (FileNotFoundException e) {
            System.out.println("Aviso: Arquivo '" + nomeArquivo + "' não encontrado. Começando com árvore vazia.");
        }

        Scanner teclado = new Scanner(System.in);
        int opcao = 0;

        do {
            System.out.println("==== MENU DE MÚSICAS ====");
            System.out.println("1. Inserir Nova Música");
            System.out.println("2. Buscar Música");
            System.out.println("3. Remover Música");
            System.out.println("4. Mostrar Árvore");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = teclado.nextInt();
            teclado.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("\n[Inserir] Digite o ID da música:");
                    int idIns = teclado.nextInt();
                    teclado.nextLine();
                    System.out.println("Digite o nome da música:");
                    String nomeIns = teclado.nextLine();
                    System.out.println("Digite o nome do artista:");
                    String artistaIns = teclado.nextLine();
                    System.out.println("Digite a duração da música:");
                    double duracaoIns = teclado.nextDouble();
                    teclado.nextLine();

                    Musica nova = new Musica(idIns, nomeIns, artistaIns, duracaoIns);
                    arvore.inserirNo(nova);

                    System.out.println("Música inserida com sucesso!\n");
                    break;

                case 2:
                    System.out.println("\n[Buscar] Digite o ID para buscar:");
                    int idBusca = teclado.nextInt();
                    teclado.nextLine();

                    No resultado = arvore.buscarNo(idBusca);
                    if(resultado != null) {
                        Musica m = resultado.getMusica();
                        System.out.println("Música encontrada: ID: " + m.getId() + ", Nome: " + m.getTitulo() + ", Artista: " + m.getArtista() + ", Duração: " + m.getDuracao() + " minutos\n");
                    } else {
                        System.out.println("Música com ID " + idBusca + " não encontrada.\n");
                    }
                    break;

                case 3:
                    System.out.println("\n[Remover] Digite o ID para remover:");
                    int idRemove = teclado.nextInt();
                    teclado.nextLine();

                    No encontrado = arvore.buscarNo(idRemove);
                    if (encontrado != null) {
                        arvore.removerNo(idRemove);
                        System.out.println("Música com ID " + idRemove + " removida com sucesso!\n");
                    } else {
                        System.out.println("Música com ID " + idRemove + " não encontrada.\n");
                    }
                    break;

                case 4:
                    System.out.println("\nExibindo músicas na árvore:");
                    arvore.exibirArvore();
                    break;

                case 5:
                    System.out.println("\nSaindo do programa... Até logo!");
                    break;

                default:
                    System.out.println("\nOpção inválida! Tente novamente.\n");
                    break;
            }

        } while (opcao != 5);

        teclado.close();
    }
}