import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class MenuProdutos {
    
    static Scanner teclado = new Scanner(System.in);
    static ProdutoDAO dao = new ProdutoDAO();

    public static void main(String args[]) {
        int opcao;

        do {
            System.out.println();
            System.out.println("=== PRODUTOS - EMPRESA A ===");
            System.out.println("1 - Cadastrar   2 - Listar   3 - Alterar   4 - Excluir   5 - Busca por Código   6 - Listar estoque baxio   7 - Valor do estoque   8 - Busca por Descrição   0 - Sair");
            opcao = lerInteiro("Opção: ");

            try {
                switch(opcao) {
                    case 1:
                        cadastrar();
                        break;
                    case 2:
                        listar();
                        break;
                    case 3:
                        alterar();
                        break;
                    case 4:
                        excluir();
                        break;
                    case 5:
                        buscaCodigo();
                        break;
                    case 6:
                        estoqueAbaixo();
                        break;
                    case 7:
                        valorEstoque();
                        break;
                    case 8:
                        buscaDescricao();
                        break;
                    case 0:
                        System.out.println("Fim do programa.");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    static void cadastrar() throws SQLException {
        String codigo = lerTexto("Código: ");
        String descricao = lerTexto("Descrição: ");
        double preco = lerDecimal("Preço (R$): ");
        int estoque = lerInteiro("Estoque: ");

        Produto p = new Produto(0, codigo, descricao, preco, estoque);
        dao.inserir(p);
        System.out.println("Produto cadastrado!");
    }

    static void listar() throws SQLException {
        List<Produto> produtos = dao.listar();
        System.out.printf("%-4s %-9s %-28s %-10s %8s%n", 
                "ID", "Código", "Descrição", "Preço", "Estoque");
        for (Produto p : produtos) {
            System.out.printf("%-4d %-9s %-28s %10.2f %8d%n",
                p.getId(), p.getCodigo(), p.getDescricao(), p.getPreco(), p.getEstoque());
        }
        System.out.println(produtos.size() + " produto(s)");
    }

    static void alterar() throws SQLException {
        int id = lerInteiro("ID do produto: ");
        String descricao = lerTexto("Nova descrição: ");
        double preco = lerDecimal("Novo preço (R$): ");
        int estoque = lerInteiro("Novo estoque: ");

        Produto p = new Produto (id, "", descricao, preco, estoque);
        if (dao.atualizar(p) > 0) {
            System.out.println("Produto alterado!");
        } else {
            System.out.println("Nenhum produto com o ID " + id + ".");
        }
    }

    static void excluir() throws SQLException {
        int id = lerInteiro("ID do produto: ");
        String resposta = lerTexto("Confirma a exclusão (S/N)?: ");
        if (resposta.equalsIgnoreCase("S")) {
            if (dao.excluir(id) > 0) {
                System.out.println("Produto excluído!");
            } else {
                System.out.println("Nenhum produto com o ID " + id + ".");
            }
        }
    }

    // métodos de leitura

    static String lerTexto(String pergunta) {
        System.out.print(pergunta);
        return teclado.nextLine();
    }

    static int lerInteiro(String pergunta) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(pergunta));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro.");
            }
        }
    }

    static double lerDecimal(String pergunta) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(pergunta).replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número, por exemplo 37,50.");
            }
        }
    }

    // DESAFIOS 

    // buscar um produto pelo código

    static void buscaCodigo() throws SQLException {
        String codigo = lerTexto("Código para buscar: ");
        List<Produto> produto = dao.buscaPorCodigo(codigo);

        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.printf("%-4s %-9s %-28s %-10s %8s%n", 
                "ID", "Código", "Descrição", "Preço", "Estoque");
        for (Produto p : produto) {
            System.out.printf("%-4d %-9s %-28s %10.2f %8d%n",
                p.getId(), p.getCodigo(), p.getDescricao(), p.getPreco(), p.getEstoque());
        }
    }

    // listar os produtos com o estoque abaixo do estabelecido 

    static void estoqueAbaixo() throws SQLException {
        int limite = lerInteiro("Limite: ");
        List<Produto> produtosAbaixo = dao.listarEstoqueBaixo(limite);

        if(produtosAbaixo == null) {
            System.out.println("Não há produtos com estoque abaixo do limite.");
            return;
        }

        System.out.println("Com limite " + limite + ": ");
        for(Produto p : produtosAbaixo) {
            System.out.printf("%s (%d) | ", p.getCodigo(), p.getEstoque());
        }
    }

    // mostrar o valor total do estoque 

    static void valorEstoque() throws SQLException {
        double totalEstoque = dao.valorTotalEstoque();

        System.out.printf("Valor total do estoque: R$%.2f\n", totalEstoque);
    }

    // busca pela descrição usando o LIKE
    
    static void buscaDescricao() throws SQLException {
        String trecho = lerTexto("Descrição: ");
        List<Produto> produto = dao.buscarPorDescricao(trecho);

        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.printf("%-4s %-9s %-28s %-10s %8s%n", 
                "ID", "Código", "Descrição", "Preço", "Estoque");
        for (Produto p : produto) {
            System.out.printf("%-4d %-9s %-28s %10.2f %8d%n",
                p.getId(), p.getCodigo(), p.getDescricao(), p.getPreco(), p.getEstoque());
        }
    }
}
