package view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;

public class TelaLogin extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField tfNome, tfCpf;
	private JButton bntEntrar, bntCadastrar;
	private JLabel lbNome, lbcpf;

	/**
	 * Create the panel.
	 */
	public TelaLogin() {
		setLayout(null);
		
		JLabel lbtitulo = new JLabel("Login no Mercadinho");
		lbtitulo.setFont(new Font("Noto Sans", Font.PLAIN, 16));
		lbtitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lbtitulo.setHorizontalTextPosition(SwingConstants.CENTER);
		lbtitulo.setBounds(113, 50, 193, 28);
		add(lbtitulo);

		lbNome = new JLabel("Nome:");
		lbNome.setBounds(58, 123, 46, 14);
		add(lbNome);
		
		lbcpf = new JLabel("CPF:");
		lbcpf.setBounds(58, 176, 46, 14);
		add(lbcpf);
		
		tfNome = new JTextField();
		tfNome.setBounds(135, 120, 202, 20);
		add(tfNome);
		tfNome.setColumns(10);
		
		tfCpf = new JTextField();
		tfCpf.setBounds(135, 173, 202, 20);
		add(tfCpf);
		tfCpf.setColumns(10);
		
		bntEntrar = new JButton("Entrar");
		bntEntrar.setBounds(228, 239, 109, 23);
		add(bntEntrar);
		
		bntCadastrar = new JButton("Cadastrar");
		bntCadastrar.setBounds(78, 239, 109, 23);
		add(bntCadastrar);
		
	}
	
	public JTextField getNome() {
		return tfNome;
	}
    
    public void setNome(JTextField tfNome) {
		this.tfNome = tfNome;
	}
    
    public JTextField getCpf() {
		return tfCpf;
	}
    
    public void setCpf(JTextField tfCpf) {
		this.tfCpf = tfCpf;
	}
	
	public void cadastrar(ActionListener actionListiner) {
		this.bntCadastrar.addActionListener(actionListiner);
	}
	
	public void entrar(ActionListener actionListiner) {
		this.bntEntrar.addActionListener(actionListiner);
	}
	
	public void exibirMensagem(String titulo, String mensagem, int tipoMensagem) {
		JOptionPane.showMessageDialog(null, mensagem, titulo, tipoMensagem);
	}
	
	public void limparFormulario(){
		this.tfNome.setText("");
		this.tfCpf.setText("");
	}

}
