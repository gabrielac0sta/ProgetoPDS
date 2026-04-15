package view;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;

public class CadastroProduto extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTable table;
	private JButton bntVisualizar, bntCadProduto, bntExcluir, bntEditar;
	private JTextField tfProduto, tfCodigo, tfPreco;

	public CadastroProduto() {
		setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 66, 204, 189);
		add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		table.setModel(new DefaultTableModel(
				new Object[][] {
					{null, null, null},
					{null, null, null},
					{null, null, null},
					{null, null, null},
					{null, null, null},
				},
				new String[] {
						"Produto", "Preço", "Codigo"
				}
		));
		
		JLabel lblNewLabel = new JLabel("Cadastre os Produtos");
		lblNewLabel.setFont(new Font("Noto Sans", Font.PLAIN, 16));
		lblNewLabel.setBounds(71, 32, 189, 23);
		add(lblNewLabel);
		
		JButton bntCadProduto = new JButton("Cadastrar");
		bntCadProduto.setBounds(20, 266, 89, 23);
		add(bntCadProduto);
		
		JButton bntEditar = new JButton("Editar");
		bntEditar.setBounds(132, 266, 89, 23);
		add(bntEditar);
		
		JButton bntVisualizar = new JButton("Visualizar");
		bntVisualizar.setBounds(240, 266, 89, 23);
		add(bntVisualizar);
		
		JButton bntExcluir = new JButton("Excluir");
		bntExcluir.setBounds(351, 266, 89, 23);
		add(bntExcluir);
		
		JLabel lbProduto = new JLabel("Produto:");
		lbProduto.setBounds(235, 81, 46, 14);
		add(lbProduto);
		
		JLabel lbPreco = new JLabel("Preço:");
		lbPreco.setBounds(235, 123, 46, 14);
		add(lbPreco);
		
		JLabel lbCodigo = new JLabel("Codigo:");
		lbCodigo.setBounds(235, 167, 46, 14);
		add(lbCodigo);
		
		tfProduto = new JTextField();
		tfProduto.setBounds(302, 78, 86, 20);
		add(tfProduto);
		tfProduto.setColumns(10);
		
		tfPreco = new JTextField();
		tfPreco.setBounds(302, 117, 86, 20);
		add(tfPreco);
		tfPreco.setColumns(10);
		
		tfCodigo = new JTextField();
		tfCodigo.setBounds(302, 167, 86, 20);
		add(tfCodigo);
		tfCodigo.setColumns(10);
		
	}
	
	public JTextField getCadProduto() {
		return tfProduto;
	}
	
	 public void setCadProduto(JTextField tfProduto) {
		this.tfProduto = tfProduto;
	}

	public JTextField getCadPreco() {
		return tfPreco;
	}
	
	public void setCadPreco(JTextField tfPreco) {
		this.tfPreco = tfPreco;
	}

	public JTextField getCadCodigo() {
		return tfCodigo;
	}
	
	public void setCadCodigo(JTextField tfCodigo) {
		this.tfCodigo = tfCodigo;
	}
	
	public void cadastrarProd(ActionListener actionListener) {
		this.bntCadProduto.addActionListener(actionListener);
	}
	
	public void editar(ActionListener actionListener) {
		this.bntEditar.addActionListener(actionListener);
	}
	
	public void excluir(ActionListener actionListener) {
		this.bntExcluir.addActionListener(actionListener);
	}
	
	public void visu(ActionListener actionListener) {
		this.bntVisualizar.addActionListener(actionListener);
	}
	
	public JTable getTable() {
		return table;
	}
	
	public void limparFormulario() {
		tfProduto.setText("");
		tfPreco.setText("");
		tfCodigo.setText("");
	}
}
