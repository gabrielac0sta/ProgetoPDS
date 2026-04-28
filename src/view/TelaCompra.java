package view;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TelaCompra extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTable table;
	private JTextArea taTotal, taDetalhes;
	private JButton bntCarrinho, bntNota, bntVoltar;

	/**
	 * Create the panel.
	 */
	public TelaCompra() {
		setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(26, 91, 184, 141);
		add(scrollPane);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
			},
			new String[] {
				"Produto", "Preço", "Codigo", "Quantidade"
			}
		));
		scrollPane.setViewportView(table);
		
		JLabel lbtitulo = new JLabel("Compras no Mercadinho");
		lbtitulo.setFont(new Font("Noto Sans", Font.PLAIN, 16));
		lbtitulo.setToolTipText("");
		lbtitulo.setBounds(121, 40, 258, 23);
		add(lbtitulo);
		
		JButton bntVoltar = new JButton("Voltar");
		bntVoltar.setBounds(30, 254, 89, 23);
		add(bntVoltar);
		
		JButton bntCarrinho = new JButton("Adicionar ao Carrinho");
		bntCarrinho.setBounds(285, 254, 155, 23);
		add(bntCarrinho);
		
		JButton bntNota = new JButton("Emitir nota fiscal");
		bntNota.setBounds(129, 254, 146, 23);
		add(bntNota);
		
		JTextArea taDetalhes = new JTextArea();
		taDetalhes.setText("Detalhes:");
		taDetalhes.setBounds(232, 103, 195, 22);
		add(taDetalhes);
		
		JTextArea taTotal = new JTextArea();
		taTotal.setText("Total:");
		taTotal.setBounds(232, 143, 195, 22);
		add(taTotal);

	}
	
	public void carrinho(ActionListener actionListener) {
		this.bntCarrinho.addActionListener(actionListener);
	}
	
	public void voltar(ActionListener actionListener) {
		this.bntVoltar.addActionListener(actionListener);
	}
	
	public void emitirNota(ActionListener actionListener) {
		this.bntNota.addActionListener(actionListener);
	}
	
	public JTable table() {
		return table;
	}
	
	public JTextArea getTaDetalhes() {
		return taDetalhes;
	}

	public JTextArea getTaTotal() {
		return taTotal;
	}

}
