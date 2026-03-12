package telas;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Font;

public class CadastrodeProdutos extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTable table;
	private JTextField textField;
	private JTextField textField_1;

	/**
	 * Create the panel.
	 */
	public CadastrodeProdutos() {
		setBackground(new Color(128, 128, 128));
		setLayout(new MigLayout("", "[grow][grow][grow][grow][grow]", "[grow][grow][grow][grow][grow][grow][grow][grow][grow][grow][grow]"));
		
		JLabel lblNewLabel = new JLabel("Produtos");
		lblNewLabel.setFont(new Font("Sitka Text", Font.PLAIN, 25));
		lblNewLabel.setForeground(new Color(255, 255, 255));
		add(lblNewLabel, "cell 1 1 3 1,alignx center");
		
		JLabel lblNewLabel_1 = new JLabel("Nome do produto:");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setFont(new Font("Sitka Text", Font.PLAIN, 14));
		add(lblNewLabel_1, "cell 1 3");
		
		textField = new JTextField();
		textField.setBackground(new Color(182, 209, 175));
		add(textField, "cell 3 3,growx");
		textField.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Quantidade:");
		lblNewLabel_2.setFont(new Font("Sitka Text", Font.PLAIN, 14));
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		add(lblNewLabel_2, "cell 1 5");
		
		textField_1 = new JTextField();
		textField_1.setBackground(new Color(182, 209, 175));
		add(textField_1, "cell 3 5,growx");
		textField_1.setColumns(10);
		
		JScrollPane scrollPane = new JScrollPane();
		add(scrollPane, "cell 1 7 3 1,grow");
		
		table = new JTable();
		table.setFont(new Font("Sitka Text", Font.PLAIN, 11));
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null},
				{null, null},
			},
			new String[] {
				"Nome Produto: ", "Quantidade:"
			}
		));
		scrollPane.setViewportView(table);
		
		JButton btnNewButton = new JButton("New button");
		btnNewButton.setBackground(new Color(182, 209, 175));
		btnNewButton.setForeground(new Color(0, 0, 0));
		add(btnNewButton, "cell 1 9,growx");
		
		JButton btnNewButton_1 = new JButton("New button");
		btnNewButton_1.setBackground(new Color(182, 209, 175));
		add(btnNewButton_1, "cell 2 9,growx");
		
		JButton btnNewButton_2 = new JButton("New button");
		btnNewButton_2.setBackground(new Color(182, 209, 175));
		add(btnNewButton_2, "cell 3 9,growx");

	}

}
