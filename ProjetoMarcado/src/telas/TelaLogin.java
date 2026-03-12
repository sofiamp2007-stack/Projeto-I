package telas;

import javax.swing.JPanel;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.ImageIcon;

public class TelaLogin extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;
	private JTextField textField_1;

	/**
	 * Create the panel.
	 */
	public TelaLogin() {
		setBackground(new Color(128, 128, 128));
		setLayout(new MigLayout("", "[grow][grow][grow][grow][grow]", "[grow][grow][grow][grow][grow][grow][grow][grow][grow][grow][grow]"));
		
		JLabel lblNewLabel = new JLabel("Seja Bem-vinda! ");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setFont(new Font("Sitka Text", Font.PLAIN, 25));
		add(lblNewLabel, "cell 1 1,alignx left,aligny center");
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setIcon(new ImageIcon(TelaLogin.class.getResource("/Imagens/Pronta4.png")));
		add(lblNewLabel_4, "cell 3 1");
		
		JLabel lblNewLabel_3 = new JLabel("Faça o login a baixo:");
		lblNewLabel_3.setForeground(new Color(255, 255, 255));
		lblNewLabel_3.setFont(new Font("Sitka Text", Font.PLAIN, 18));
		add(lblNewLabel_3, "cell 1 2,alignx left,aligny center");
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(182, 209, 175));
		add(panel, "cell 1 4 3 4,grow");
		panel.setLayout(new MigLayout("", "[grow][grow]", "[grow][grow]"));
		
		JLabel lblNewLabel_1 = new JLabel("Nome:");
		lblNewLabel_1.setFont(new Font("Sitka Text", Font.PLAIN, 11));
		panel.add(lblNewLabel_1, "cell 0 0,alignx center,aligny center");
		
		textField = new JTextField();
		panel.add(textField, "cell 1 0,growx");
		textField.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("CPF:");
		lblNewLabel_2.setFont(new Font("Sitka Text", Font.PLAIN, 11));
		panel.add(lblNewLabel_2, "cell 0 1,alignx center,aligny center");
		
		textField_1 = new JTextField();
		panel.add(textField_1, "cell 1 1,growx");
		textField_1.setColumns(10);
		
		JButton btnNewButton = new JButton("Entrar");
		btnNewButton.setFont(new Font("Sitka Text", Font.PLAIN, 11));
		btnNewButton.setBackground(new Color(182, 209, 175));
		add(btnNewButton, "cell 1 9,growx");
		
		JButton btnNewButton_1 = new JButton("Fazer Cadastro");
		btnNewButton_1.setFont(new Font("Sitka Text", Font.PLAIN, 11));
		btnNewButton_1.setBackground(new Color(182, 209, 175));
		add(btnNewButton_1, "cell 3 9,growx");

	}

}
