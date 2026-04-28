package controller;

import java.util.List;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import model.Usuario;
import model.UsuarioDAO;
import view.CadastroUsuario;

public class CadastroUsuarioController {
	
	private CadastroUsuario cadastro;
	private UsuarioDAO user;
	private Navegador navegador;
	
	
	public CadastroUsuarioController (CadastroUsuario cadastro, UsuarioDAO user, Navegador navegador) {
		super();
		this.cadastro = cadastro;
		this.user = user;
		this.navegador = navegador;
		
		this.cadastro.cadastrarUsuario(e -> {
		    verificarCadastroUsuario();
		});
		
	}
	
	private void verificarCadastroUsuario() {
		
		String nome = cadastro.getNomeUsuario().getText();
		String cpf = cadastro.getCpfUsuario().getText();
		boolean isAdm = cadastro.getadm().isSelected();
		boolean isUser = cadastro.getcliente().isSelected();
		
		if(nome.isEmpty() || cpf.isEmpty() || (!isAdm && !isUser)) {
			JOptionPane.showMessageDialog(cadastro, "Preencha todos os campos", "Atenção", JOptionPane.WARNING_MESSAGE);
			return; 
		}
		
		Usuario novoUsuario = new Usuario();
	    novoUsuario.setNome(nome);
	    novoUsuario.setCPF(cpf);
	    novoUsuario.setInd(isAdm);
	  
	    user.adicionarUsuario(novoUsuario); 
	    
	    JOptionPane.showMessageDialog(cadastro, "Usuário cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
	    
	    this.navegador.navegarPara("LOGIN");
	    
	    limparCamposCadastro();
	}
	
	
	public void limparCamposCadastro() {
		cadastro.getNomeUsuario().setText("");
		cadastro.getCpfUsuario().setText("");
	}
	
		
	}

