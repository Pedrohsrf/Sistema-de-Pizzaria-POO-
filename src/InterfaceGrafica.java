package Pizzaria;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.UIManager;
import java.awt.Color;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JSpinner;

public class InterfaceGrafica extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JSpinner spinner;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					InterfaceGrafica frame = new InterfaceGrafica();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public InterfaceGrafica() {
		setAutoRequestFocus(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(200, 200, 700, 500);
		contentPane = new JPanel();
		contentPane.setForeground(new Color(255, 255, 255));
		contentPane.setBackground(new Color(241, 241, 241));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Pizzaria Bella Massa");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel.setBounds(214, 10, 268, 31);
		contentPane.add(lblNewLabel);
		lblNewLabel.setFont(new Font("Palatino Linotype", Font.PLAIN, 28));
		
		JLabel lblNewLabel_1 = new JLabel("Email:");
		lblNewLabel_1.setFont(new Font("Palatino Linotype", Font.PLAIN, 22));
		lblNewLabel_1.setBounds(214, 112, 68, 31);
		contentPane.add(lblNewLabel_1);
		
		JButton btnNewButton = new JButton("Cadastrar NORMAL");
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBackground(new Color(0, 128, 255));
		btnNewButton.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton.setFont(new Font("Palatino Linotype", Font.PLAIN, 16));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try{
					String Email = textField.getText();
			        String Senha = textField_1.getText();
			        String Nome = textField_2.getText();
			        String Endereço = textField_3.getText();
			        String CPF = textField_4.getText();
			        Cadastro Cadastro = new Cadastro(Email, Senha, Nome, Endereço, CPF);
			        if (Email.isEmpty() || Senha.isEmpty() || Nome.isEmpty() || Endereço.isEmpty() || CPF.isEmpty()) {
			            JOptionPane.showMessageDialog(null, "Erro: Todos os campos devem ser preenchidos.");
			        }
			        else {
				        Cadastro.Cadastrar();
			        }
			        
				} catch (NullPointerException ex) {
				    JOptionPane.showMessageDialog(null, "Erro: um campo obrigatório não foi preenchido.");
				} catch (NumberFormatException ex) {
				    JOptionPane.showMessageDialog(null, "Erro: formato inválido ao inserir dados numéricos.");
				} catch (IllegalArgumentException ex) {
				    JOptionPane.showMessageDialog(null, "Erro: argumento inválido. " + ex.getMessage());
				} catch (Exception ex) {
				    JOptionPane.showMessageDialog(null, "Erro inesperado: " + ex.getMessage());
				    ex.printStackTrace();
				}
			}
		});
		btnNewButton.setBounds(226, 271, 217, 25);
		contentPane.add(btnNewButton);
		
		textField = new JTextField();
		textField.setBounds(283, 112, 160, 19);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Senha:");
		lblNewLabel_2.setFont(new Font("Palatino Linotype", Font.PLAIN, 22));
		lblNewLabel_2.setBounds(214, 139, 68, 33);
		contentPane.add(lblNewLabel_2);
		
		textField_1 = new JTextField();
		textField_1.setBounds(283, 140, 160, 19);
		contentPane.add(textField_1);
		textField_1.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Nome:");
		lblNewLabel_3.setFont(new Font("Palatino Linotype", Font.PLAIN, 22));
		lblNewLabel_3.setBounds(214, 171, 80, 31);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Endereço:");
		lblNewLabel_4.setFont(new Font("Palatino Linotype", Font.PLAIN, 22));
		lblNewLabel_4.setBounds(214, 201, 119, 30);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("CPF:");
		lblNewLabel_5.setFont(new Font("Palatino Linotype", Font.PLAIN, 22));
		lblNewLabel_5.setBounds(214, 230, 55, 31);
		contentPane.add(lblNewLabel_5);
		
		textField_2 = new JTextField();
		textField_2.setBounds(283, 173, 160, 19);
		contentPane.add(textField_2);
		textField_2.setColumns(10);
		
		textField_3 = new JTextField();
		textField_3.setBounds(314, 202, 129, 19);
		contentPane.add(textField_3);
		textField_3.setColumns(10);
		
		textField_4 = new JTextField();
		textField_4.setBounds(266, 231, 177, 19);
		contentPane.add(textField_4);
		textField_4.setColumns(10);
		
		JButton btnNewButton_1 = new JButton("Cadastrar PLUS");
		btnNewButton_1.setForeground(new Color(255, 255, 255));
		btnNewButton_1.setBackground(new Color(255, 0, 0));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String Email = textField.getText();
			        String Senha = textField_1.getText();
			        String Nome = textField_2.getText();
			        String Endereço = textField_3.getText();
			        String CPF = textField_4.getText();
			        
			        Cadastro Cadastro = new Cadastro(Email, Senha, Nome, Endereço, CPF);
			        if (Email.isEmpty() || Senha.isEmpty() || Nome.isEmpty() || Endereço.isEmpty() && CPF.isEmpty()) {
			            JOptionPane.showMessageDialog(null, "Erro: Todos os campos devem ser preenchidos.");
			        }
			        else {
				        Cadastro.CadastrarPlus();
			        }
				} catch (NumberFormatException ex) {
				    JOptionPane.showMessageDialog(null, "Erro: formato inválido ao inserir dados numéricos.");
				} catch (IllegalArgumentException ex) {
				    JOptionPane.showMessageDialog(null, "Erro: argumento inválido. " + ex.getMessage());
				} catch (Exception ex) {
				    JOptionPane.showMessageDialog(null, "Erro inesperado: " + ex.getMessage());
				    ex.printStackTrace();
				}
			}
		});
		btnNewButton_1.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton_1.setFont(new Font("Palatino Linotype", Font.PLAIN, 16));
		btnNewButton_1.setBounds(226, 306, 217, 25);
		contentPane.add(btnNewButton_1);
		
		JLabel lblNewLabel_6 = new JLabel("Cadastro");
		lblNewLabel_6.setFont(new Font("Palatino Linotype", Font.PLAIN, 22));
		lblNewLabel_6.setBounds(293, 65, 102, 30);
		contentPane.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("CADASTRO");
		lblNewLabel_7.setFont(new Font("Palatino Linotype", Font.PLAIN, 11));
		lblNewLabel_7.setBounds(429, 35, 87, 25);
		contentPane.add(lblNewLabel_7);
	}
}
