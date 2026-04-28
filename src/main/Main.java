package main;

import controller.CadastroProdutoController;
import controller.CadastroUsuarioController;
import controller.CompraController;
import controller.LoginController;
import controller.Navegador;
import model.ProdutoDAO;
import model.UsuarioDAO;
import view.Janela;
import view.CadastroProduto;
import view.CadastroUsuario;  
import view.TelaCompra;
import view.TelaLogin;

public class Main {
	
	public static void main(String[] args) {
		
		Janela janela = new Janela();
		UsuarioDAO usuarioDAO = new UsuarioDAO();
		ProdutoDAO produtoDAO = new ProdutoDAO();
		
		TelaLogin telaLogin = new TelaLogin();
		CadastroUsuario CadastroUsuario = new CadastroUsuario();
		TelaCompra telaCompra = new TelaCompra();
		CadastroProduto CadastroProduto = new CadastroProduto();
		
		
		Navegador navegador = new Navegador(janela);
		LoginController loginController = new LoginController(telaLogin, usuarioDAO, navegador);
		CadastroProdutoController cadastroProdutoController = new CadastroProdutoController(CadastroProduto, produtoDAO, navegador);
		CadastroUsuarioController cadastroUsuarioController = new CadastroUsuarioController(CadastroUsuario, usuarioDAO, navegador);
		CompraController compraController = new CompraController(telaCompra, produtoDAO, navegador);
		
		navegador.setCompraController(compraController);
		
		navegador.adicionarPainel("CADASTRO", CadastroUsuario);
		navegador.adicionarPainel("COMPRA", telaCompra);
		navegador.adicionarPainel("LOGIN", telaLogin);
		navegador.adicionarPainel("CADASTRO_PRODUTOS", CadastroProduto);
		
		janela.setLocationRelativeTo(null);
		janela.setVisible(true);
		
		navegador.navegarPara("LOGIN");
		
	}

}