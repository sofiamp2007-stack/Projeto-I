package telas;

import javax.swing.JPanel;
import net.miginfocom.swing.MigLayout;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.JButton;

public class TelaCadastro extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;

	/**
	 * Create the panel.
	 */
	public TelaCadastro() {
		setBackground(new Color(128, 128, 128));
		setLayout(new MigLayout("", "[grow][grow][grow][grow][grow]", "[grow][grow][grow][grow][grow][grow][grow][grow][grow]"));
		
		JLabel lblNewLabel = new JLabel("Cadastro");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setFont(new Font("Sitka Text", Font.PLAIN, 24));
		add(lblNewLabel, "cell 2 1,alignx center,growy");
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(182, 209, 175));
		add(panel, "cell 1 3 3 1,grow");
		panel.setLayout(new MigLayout("", "[grow][grow][grow][grow][grow]", "[grow][][grow][grow][grow][grow][grow]"));
		
		JLabel lblNewLabel_1 = new JLabel("Nome");
		lblNewLabel_1.setFont(new Font("Sitka Text", Font.PLAIN, 11));
		panel.add(lblNewLabel_1, "cell 1 1");
		
		textField = new JTextField();
		panel.add(textField, "cell 3 1,growx");
		textField.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("CPF");
		lblNewLabel_2.setFont(new Font("Sitka Text", Font.PLAIN, 11));
		panel.add(lblNewLabel_2, "cell 1 3");
		
		textField_1 = new JTextField();
		panel.add(textField_1, "cell 3 3,growx");
		textField_1.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Email");
		lblNewLabel_3.setFont(new Font("Sitka Text", Font.PLAIN, 11));
		panel.add(lblNewLabel_3, "cell 1 5");
		
		textField_2 = new JTextField();
		panel.add(textField_2, "cell 3 5,growx");
		textField_2.setColumns(10);
		
		JLabel lblNewLabel_4 = new JLabel("É um administrador?");
		lblNewLabel_4.setFont(new Font("Sitka Text", Font.PLAIN, 11));
		lblNewLabel_4.setForeground(new Color(255, 255, 255));
		add(lblNewLabel_4, "cell 1 5,alignx center");
		
		JRadioButton rdbtnNewRadioButton = new JRadioButton("Sim");
		rdbtnNewRadioButton.setFont(new Font("Sitka Text", Font.PLAIN, 11));
		rdbtnNewRadioButton.setBackground(new Color(182, 209, 175));
		add(rdbtnNewRadioButton, "cell 2 5,alignx center");
		
		JRadioButton rdbtnNewRadioButton_1 = new JRadioButton("Não");
		rdbtnNewRadioButton_1.setFont(new Font("Sitka Text", Font.PLAIN, 11));
		rdbtnNewRadioButton_1.setBackground(new Color(182, 209, 175));
		add(rdbtnNewRadioButton_1, "cell 3 5,alignx center");
		
		JButton btnNewButton = new JButton("Cadastrar");
		btnNewButton.setFont(new Font("Sitka Text", Font.PLAIN, 11));
		btnNewButton.setBackground(new Color(182, 209, 175));
		add(btnNewButton, "cell 3 7,grow");

	}

}
