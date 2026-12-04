import java.awt.Font;
import java.io.SequenceInputStream;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TelaProdutos extends JFrame {
    
    // Componentes da tela
    JLabel lblTitulo = new JLabel("Cadastro de produtos - Empresa A");
    JLabel lblCodigo = new JLabel("Código: ");
    JTextField txtCodigo = new JTextField();
    JLabel lblDescricao = new JLabel("Descrição: ");
    JTextField txtDescricao = new JTextField();
    JLabel lblPreco = new JLabel("Preço (R$): ");
    JTextField txtPreco = new JTextField();
    JLabel lblEstoque = new JLabel("Estoque: ");
    JTextField txtEstoque = new JTextField();
    JButton btnSalvar = new JButton("Salvar");
    JButton btnAlterar = new JButton("Alterar");
    JButton btnExcluir = new JButton("Excluir");
    JButton btnLimpar = new JButton("Limpar");
    JButton btnPesquisar = new JButton("Pesquisar");
    JButton btnValorEstoque = new JButton("Valor Estoque");
    JLabel lblEstoqueBaixo = new JLabel("Limite para buscar: ");
    JTextField txtEstoqueBaixo = new JTextField();
    JButton btnEstoqueBaixo = new JButton("Listar");

    String[] colunas = {"ID", "Código", "Descrição", "Preço", "Estoque"};
    DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
        public boolean isCellEditable(int linha, int coluna) {
            return false; 
        }
    };
    JTable tabela = new JTable(modelo);
    JScrollPane rolagem = new JScrollPane(tabela);

    ProdutoDAO dao = new ProdutoDAO();
    int idSelecionado = 0;


    public TelaProdutos() {
        setTitle("Cadastro de Produtos");
        setSize(640, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 16));

        lblTitulo.setBounds(    20, 15, 590, 25);
        lblCodigo.setBounds(    20, 55,  90, 25);
        txtCodigo.setBounds(   110, 55, 120, 25);
        lblDescricao.setBounds(250, 55,  80, 25);
        txtDescricao.setBounds(330, 55, 270, 25);
        lblPreco.setBounds(     20, 90,  90, 25);
        txtPreco.setBounds(    110, 90, 120, 25);
        lblEstoque.setBounds(250, 90, 80, 25);
        txtEstoque.setBounds(330, 90, 120, 25);
        btnSalvar.setBounds(20, 130, 100, 30);
        btnAlterar.setBounds(130, 130, 100, 30);
        btnExcluir.setBounds(240, 130, 100, 30);
        btnLimpar.setBounds(350, 130, 100, 30);
        rolagem.setBounds(20, 175, 580, 185);
        btnPesquisar.setBounds(460, 130, 100, 30);
        btnValorEstoque.setBounds(20, 380, 200, 30);
        lblEstoqueBaixo.setBounds(240, 380, 200, 30);
        txtEstoqueBaixo.setBounds(370, 380, 50, 30);
        btnEstoqueBaixo.setBounds(430, 380, 100, 30);

        add(lblTitulo);
        add(lblCodigo);
        add(txtCodigo);
        add(lblDescricao);
        add(txtDescricao);
        add(lblPreco);
        add(txtPreco);
        add(lblEstoque);
        add(txtEstoque);
        add(btnSalvar);
        add(btnAlterar);
        add(btnExcluir);
        add(btnLimpar);
        add(rolagem);
        add(btnPesquisar);
        add(btnValorEstoque);
        add(lblEstoqueBaixo);
        add(txtEstoqueBaixo);
        add(btnEstoqueBaixo);

        tabela.getColumnModel().getColumn(0).setPreferredWidth(40);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(80);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(270);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(80);
        tabela.getColumnModel().getColumn(4).setPreferredWidth(70);

        btnSalvar.addActionListener(e -> salvar());
        btnAlterar.addActionListener(e -> alterar());
        btnExcluir.addActionListener(e -> excluir());
        btnLimpar.addActionListener(e -> limpar());
        btnPesquisar.addActionListener(e -> pesquisar());
        btnValorEstoque.addActionListener(e -> valorEstoque());
        btnEstoqueBaixo.addActionListener(e -> estoqueBaixo());
        tabela.getSelectionModel().addListSelectionListener(e -> selecionar());

        carregarTabela();
    }

    private void carregarTabela() {
        try {
            modelo.setRowCount(0);
            List<Produto> produtos = dao.listar();
            for (Produto p : produtos) {
                modelo.addRow(new Object[] {
                    p.getId(), p.getCodigo(), p.getDescricao(), String.format("%.2f", p.getPreco()), p.getEstoque()
                });
            }
        } catch (SQLException e) {
            mostrarErro(e);
        }
    }

    private void selecionar() {
        int linha = tabela.getSelectedRow();
        if (linha >= 0) {
            idSelecionado = (int) modelo.getValueAt(linha, 0);
            txtCodigo.setText(modelo.getValueAt(linha, 1).toString());
            txtCodigo.setEditable(false);
            txtDescricao.setText(modelo.getValueAt(linha, 2).toString());
            txtPreco.setText(modelo.getValueAt(linha, 3).toString());
            txtEstoque.setText(modelo.getValueAt(linha, 4).toString());
        }
    }

    private Produto lerCampos() {
        try {
            String codigo = txtCodigo.getText().trim();
            String descricao = txtDescricao.getText().trim();
            double preco = Double.parseDouble(txtPreco.getText().replace(",", "."));
            int estoque = Integer.parseInt(txtEstoque.getText().trim());

            if(codigo.isEmpty() || descricao.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha o código e a descrição.");
                return null;
            }
            return new Produto(idSelecionado, codigo, descricao, preco, estoque);
        } catch(NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Preço e estoque devem ser números.");
            return null;
        }
    }

    private void salvar() {
        Produto p = lerCampos();
        if (p == null) return;
        try {
            dao.inserir(p);
            carregarTabela();
            limpar();
        } catch (SQLException e) {
            mostrarErro(e);
        }
    }

    private void alterar() {
        if (idSelecionado == 0) {
            JOptionPane.showMessageDialog(this, "Selecione um produto na tabela.");
            return;
        }

        Produto p = lerCampos();
        if (p == null) return;
        try {
            dao.atualizar(p);
            carregarTabela();
            limpar();
        } catch (SQLException e) {
            mostrarErro(e);
        }
    }

    private void excluir() {
        if (idSelecionado == 0) {
            JOptionPane.showMessageDialog(this, "Selecione um produto na tabela.");
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(this, "Exluir produto " + txtCodigo.getText() + "?", 
            "Confirmar", JOptionPane.YES_NO_OPTION);

        if (resposta == JOptionPane.YES_OPTION) {
            try {
                dao.excluir(idSelecionado);
                carregarTabela();
                limpar();

            } catch (SQLException e) {
                mostrarErro(e);
            }
        }
    }

    private void limpar() {
        idSelecionado = 0;
        txtCodigo.setEditable(true);
        txtCodigo.setText("");
        txtDescricao.setText("");
        txtPreco.setText("");
        txtEstoque.setText("");
        tabela.clearSelection();
        txtCodigo.requestFocus();
        carregarTabela();
    }

    private void mostrarErro(SQLException e) {
        JOptionPane.showMessageDialog(this, "Erro no banco de dados: \n" + e.getMessage());
    }

    public static void main(String args[]) {
        TelaProdutos tela = new TelaProdutos();
        tela.setVisible(true);
    }

    private String lerPesquisa() {
        String codigo = txtCodigo.getText().trim();
        String descricao = txtDescricao.getText().trim();

        try {
        List<Produto> produtos = dao.buscaPorCodigo(codigo);
        if (produtos == null || produtos.isEmpty()) {
            produtos = dao.buscarPorDescricao(descricao);
            if (produtos == null || produtos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Digite o código ou a descrição do produto.");
                return null;
            }
            return new String(descricao);
            } 
        } catch (SQLException e) {
            mostrarErro(e);
        } 
        return new String(codigo);
    }

    private void pesquisar() {
        String pesquisa = lerPesquisa();

        if (pesquisa == null) return;
        try {
            List<Produto> produtos = dao.buscaPorCodigo(pesquisa);

            if (produtos == null || produtos.isEmpty()) {
                produtos = dao.buscarPorDescricao(pesquisa);

                if (produtos == null || produtos.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Nenhum produto encontrado");
                    return;
                }
            }
                
            modelo.setRowCount(0);
            for (Produto p : produtos) {
                modelo.addRow(new Object[] {
                    p.getId(), p.getCodigo(), p.getDescricao(), String.format("%.2f", p.getPreco()), p.getEstoque()
                });
            }
        } catch (SQLException e) {
            mostrarErro(e);
        }
    }

    private void valorEstoque() {
        try {
            double valorEstoque = dao.valorTotalEstoque();
            JOptionPane.showMessageDialog(this, "Valor do estoque: " + valorEstoque);
        } catch (SQLException e) {
            mostrarErro(e);
        }
    }

    private void estoqueBaixo() {
        int limite = Integer.parseInt(txtEstoqueBaixo.getText().trim());
        try {
            modelo.setRowCount(0);
            List<Produto> produtos = dao.listarEstoqueBaixo(limite);
            for (Produto p : produtos) {
                modelo.addRow(new Object[] {
                    p.getId(), p.getCodigo(), p.getDescricao(), String.format("%.2f", p.getPreco()), p.getEstoque()
                });
            }
        } catch (SQLException e) {
            mostrarErro(e);
        }
    }
}
