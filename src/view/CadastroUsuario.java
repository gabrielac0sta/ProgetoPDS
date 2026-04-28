package view;

import java.awt.Font;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class CadastroUsuario extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField tfNomeUsuario, tfCpfUsuario;
	private JButton bntCadastrarUsuario;
	private JRadioButton rbadm, rbCliente;
	
	public CadastroUsuario() {
		setLayout(null);
		
		JLabel lbtituloCad = new JLabel("Cadastro Usuário");
		lbtituloCad.setFont(new Font("Noto Sans", Font.PLAIN, 16));
		lbtituloCad.setBounds(153, 51, 217, 23);
		add(lbtituloCad);
		
		JLabel lbNomeUsuario = new JLabel("Nome:");
		lbNomeUsuario.setBounds(43, 121, 46, 14);
		add(lbNomeUsuario);
		
		JLabel lbcpfUsuario = new JLabel("CPF:");
		lbcpfUsuario.setBounds(43, 175, 46, 14);
		add(lbcpfUsuario);
		
		tfNomeUsuario = new JTextField();
		tfNomeUsuario.setBounds(109, 118, 164, 20);
		add(tfNomeUsuario);
		tfNomeUsuario.setColumns(10);
		
		tfCpfUsuario = new JTextField();
		tfCpfUsuario.setBounds(109, 172, 164, 20);
		add(tfCpfUsuario);
		tfCpfUsuario.setColumns(10);
		
		JRadioButton rbAdm = new JRadioButton("Administrador");
		rbAdm.setBounds(335, 117, 109, 23);
		add(rbAdm);
		
		JRadioButton rbCliente = new JRadioButton("Cliente");
		rbCliente.setBounds(335, 171, 109, 23);
		add(rbCliente);
		
		JButton bntCadastrarUsuario = new JButton("Cadastrar");
		bntCadastrarUsuario.setBounds(171, 238, 102, 23);
		add(bntCadastrarUsuario);
		
		ButtonGroup grupo = new ButtonGroup();
		grupo.add(rbCliente);
		grupo.add(rbAdm);
	}
	
	public JTextField getNomeUsuario() {
		return tfNomeUsuario;
	}
    
    public void setNomeUsuario(JTextField tfNomeUsuario) {
		this.tfNomeUsuario = tfNomeUsuario;
	}
    
    public JTextField getCpfUsuario() {
		return tfCpfUsuario;
	}
    
    public void setCpfUsuario(JTextField tfCpfUsuario) {
		this.tfCpfUsuario = tfCpfUsuario;
	}
	
	public void cadastrarUsuario(ActionListener actionListiner) {
		this.bntCadastrarUsuario.addActionListener(actionListiner);
	}
	
	public JRadioButton getadm() {
		return this.rbadm;
	}
	
	public JRadioButton getcliente() {
		return this.rbCliente;
	}
}
