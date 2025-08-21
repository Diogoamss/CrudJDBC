import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProdutoDAO produtoDao = new ProdutoDAO();
        CategoriaDAO categoriaDao = new CategoriaDAO();
        Scanner sc = new Scanner(System.in);

        System.out.println("Gerenciamento do Banco de Dados");
        System.out.println("Escolha uma opção:");
        System.out.println("1 - Produtos | 2 - Categorias ");
        int opcao = sc.nextInt();
        sc.nextLine(); // limpa o buffer

        switch (opcao) {
            case 1:
                System.out.println("Gerenciamento de Produtos");
                System.out.println("Escolha uma opção:");
                System.out.println("1 - Inserir | 2 - Listar | 3 - Atualizar | 4 - Deletar");
                int opcao2 = sc.nextInt();
                sc.nextLine();
                switch (opcao2) {
                    case 1:
                        System.out.print("Nome: ");
                        String nomeProduto = sc.nextLine();
                        System.out.print("Preço: ");
                        double preco = sc.nextDouble();
                        Produto p = new Produto(nomeProduto, preco);
                        produtoDao.inserir(p);
                        break;
                    case 2:
                        for (Produto prod : produtoDao.listar()) {
                            System.out.println(
                                prod.getId() + " - " +
                                prod.getNome() + " - R$" +
                                prod.getPreco()
                            );
                        }
                        break;
                    case 3:
                        System.out.print("ID do produto: ");
                        int idProduto = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Novo nome: ");
                        String novoNomeProduto = sc.nextLine();
                        System.out.print("Novo preço: ");
                        double novoPreco = sc.nextDouble();
                        Produto pAtualizado = new Produto(novoNomeProduto, novoPreco);
                        pAtualizado.setId(idProduto);
                        produtoDao.atualizar(pAtualizado);
                        break;
                    case 4:
                        System.out.print("ID do produto a deletar: ");
                        int idDelProduto = sc.nextInt();
                        produtoDao.deletar(idDelProduto);
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
                break;

            case 2:
                System.out.println("Gerenciamento de Categorias");
                System.out.println("Escolha uma opção:");
                System.out.println("1 - Inserir | 2 - Listar | 3 - Atualizar | 4 - Deletar");
                int opcao3 = sc.nextInt();
                sc.nextLine();
                switch (opcao3) {
                    case 1:
                        System.out.print("Nome: ");
                        String nomeCategoria = sc.nextLine();
                        System.out.print("Ativo (true/false): ");
                        boolean ativo = sc.nextBoolean();
                        Categoria c = new Categoria(nomeCategoria, ativo);
                        categoriaDao.inserir(c);
                        break;
                    case 2:
                        for (Categoria cat : categoriaDao.listar()) {
                            System.out.println(
                                cat.getId() + " - " +
                                cat.getNome() + " - Ativo: " +
                                cat.getAtivo()
                            );
                        }
                        break;
                    case 3:
                        System.out.print("ID da categoria: ");
                        int idCategoria = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Novo nome: ");
                        String novoNomeCategoria = sc.nextLine();
                        System.out.print("Ativo (true/false): ");
                        boolean novoAtivo = sc.nextBoolean();
                        Categoria cAtualizada = new Categoria(novoNomeCategoria, novoAtivo);
                        cAtualizada.setId(idCategoria);
                        categoriaDao.atualizar(cAtualizada);
                        break;
                    case 4:
                        System.out.print("ID da categoria a deletar: ");
                        int idDelCategoria = sc.nextInt();
                        categoriaDao.deletar(idDelCategoria);
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
                break;

            default:
                System.out.println("Opção inválida.");
                break;
        }
        sc.close();
    }
}