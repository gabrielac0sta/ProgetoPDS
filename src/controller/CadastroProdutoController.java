package controller;
import model.Produto;
import model.ProdutoDAO;
import view.CadastroProduto;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class CadastroProdutoController {

    private CadastroProduto CadastroProduto;
    private ProdutoDAO produtoDAO;
    private Navegador navegador;
    private List<Produto> listaProdutos;
    private Produto produtoEmEdicao = null;

    public CadastroProdutoController(CadastroProduto CadastroProduto, ProdutoDAO produtoDAO, Navegador navegador) {
        this.CadastroProduto = CadastroProduto;
        this.produtoDAO = produtoDAO;
        this.navegador = navegador;
        initController();
        atualizarTabela();
        
        this.CadastroProduto.cadastrarProd(e -> {
        	cadastrarProduto();
		});
    }

    private void initController() {
        CadastroProduto.cadastrarProd(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (produtoEmEdicao == null) {
                    cadastrarProduto();
                } else {
                    salvarEdicao();
                }
            }
        });

        CadastroProduto.excluir(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removerProduto();
            }
        });

        CadastroProduto.editar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prepararEdicao();
            }
        });
        
        CadastroProduto.visu(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	navegador.navegarPara("LOGIN");
            }
        });
    }

    private void cadastrarProduto() {
    	String nome = CadastroProduto.getCadProduto().getText();
        String precoStr = CadastroProduto.getCadPreco().getText();
        String codigoStr = CadastroProduto.getCadCodigo().getText();
        String quantidadeSrt = CadastroProduto.getCadQtd().getText();

        if (nome.isEmpty() || precoStr.isEmpty() || codigoStr.isEmpty() || quantidadeSrt.isEmpty()) {
            JOptionPane.showMessageDialog(CadastroProduto, "Todos os campos devem ser preenchidos!", "Erro de Cadastro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double preco = Double.parseDouble(precoStr);
            int quantidade = Integer.parseInt(quantidadeSrt);
            int codigo = Integer.parseInt(codigoStr);

            Produto produto = new Produto();
            produto.setNome(nome);
            produto.setPreco(preco);
            produto.setQtd(quantidade);
            produto.setCodigo(codigo);

            produtoDAO.adicionarProduto(produto);
            JOptionPane.showMessageDialog(CadastroProduto, "Produto cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            CadastroProduto.limparFormulario();
            
            atualizarTabela();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(CadastroProduto, "Preço, quantidade e código devem ser números válidos!", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removerProduto() {
        int linhaSelecionada = CadastroProduto.getTable().getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(CadastroProduto, "Selecione um produto na tabela para remover.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(CadastroProduto, "Tem certeza que deseja remover este produto?", "Confirmar Remoção", JOptionPane.YES_NO_OPTION);
        if (confirmacao == JOptionPane.YES_OPTION) {
            Produto produto = listaProdutos.get(linhaSelecionada);
            produtoDAO.excluirProduto(produto.getId());
            JOptionPane.showMessageDialog(CadastroProduto, "Produto removido com sucesso!");
            atualizarTabela();
            cancelarEdicao();
        }
    }

    private void prepararEdicao() {
        int linhaSelecionada = CadastroProduto.getTable().getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(CadastroProduto, "Selecione um produto na tabela para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        produtoEmEdicao = listaProdutos.get(linhaSelecionada);
        
        CadastroProduto.getCadProduto().setText(produtoEmEdicao.getNome());
        CadastroProduto.getCadPreco().setText(String.valueOf(produtoEmEdicao.getPreco()));
        CadastroProduto.getCadCodigo().setText(String.valueOf(produtoEmEdicao.getCodigo()));
        CadastroProduto.getCadQtd().setText(String.valueOf(produtoEmEdicao.getQtd()));
        
        JOptionPane.showMessageDialog(CadastroProduto, "Altere os dados nos campos acima e clique em 'Cadastrar' para salvar as alterações.");
    }

    private void salvarEdicao() {
        String nome = CadastroProduto.getCadProduto().getText();
        String precoStr = CadastroProduto.getCadPreco().getText();
        String codigoStr = CadastroProduto.getCadCodigo().getText();
        String quantidadeSrt = CadastroProduto.getCadQtd().getText();

        if (nome.isEmpty() || precoStr.isEmpty() || codigoStr.isEmpty() || quantidadeSrt.isEmpty()) {
            JOptionPane.showMessageDialog(CadastroProduto, "Todos os campos devem ser preenchidos!", "Erro de Edição", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            produtoEmEdicao.setNome(nome);
            produtoEmEdicao.setPreco(Double.parseDouble(precoStr));
            produtoEmEdicao.setCodigo(Integer.parseInt(codigoStr));
            produtoEmEdicao.setQtd(Integer.parseInt(quantidadeSrt));

            produtoDAO.atualizarProduto(produtoEmEdicao);
            JOptionPane.showMessageDialog(CadastroProduto, "Produto atualizado com sucesso!");
            
            cancelarEdicao();
            atualizarTabela();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(CadastroProduto, "Preço, quantidade e código devem ser números válidos!", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cancelarEdicao() {
        produtoEmEdicao = null;
        CadastroProduto.limparFormulario();
    }
    

    private void atualizarTabela() {
        DefaultTableModel model = (DefaultTableModel) CadastroProduto.getTable().getModel();
        model.setRowCount(0);

        listaProdutos = produtoDAO.listarProdutos();
        for (Produto p : listaProdutos) {
            model.addRow(new Object[]{
                p.getNome(),
                p.getPreco(),
                p.getCodigo(),
                p.getQtd()
            });
        }
    }
}