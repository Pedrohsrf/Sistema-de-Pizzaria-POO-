package Pizzaria;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PagamentoFinal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private static Pedido Pedido;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PagamentoFinal frame = new PagamentoFinal(Pedido);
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
	public PagamentoFinal(Pedido Pedido) {
		this.Pedido = Pedido;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 396, 219);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(241, 241, 241));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Pizza Bella Massa");
		lblNewLabel.setBounds(107, 10, 175, 31);
		lblNewLabel.setVerticalAlignment(SwingConstants.BOTTOM);
		lblNewLabel.setFont(new Font("Palatino Linotype", Font.PLAIN, 22));
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Pagamento");
		lblNewLabel_1.setFont(new Font("Palatino Linotype", Font.PLAIN, 11));
		lblNewLabel_1.setBounds(262, 29, 66, 26);
		contentPane.add(lblNewLabel_1);
		
		JButton btnNewButton = new JButton("PIX");
		btnNewButton.setBackground(new Color(0, 172, 172));
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					PIX PIX = new PIX(Pedido.CalcularTaxaDeEntrega());
					PIX.CalcularPreçoFinal();
					if(PIX.Valor < 0) {
						PIX.Valor = 0;
					}
					JOptionPane.showMessageDialog(null, "Realize um pix de R$ "+PIX +" Para PIZZARIABELLAMASSA\n" +"O valor de "+Pedido.TaxaDeEntrega + " foi adicionado por causa da taxa de entrega");
					JOptionPane.showMessageDialog(null, "Obrigado pela compra!\n"+"O pedido será entregue em "+Pedido.LocaldeEntrega());
					String Avaliação = JOptionPane.showInputDialog("Avalie a Pizza");
					if(Avaliação.equals("")) {
						
					}
					else {
						Pizza PizzaParaAvaliar = new Pizza (null, null, null, null, null, 0);
						JOptionPane.showMessageDialog(null, "Avaliação computadada!");
						PizzaParaAvaliar.Avaliar(Avaliação);
						JOptionPane.showMessageDialog(null, "Sua Avaliação : "+"'"+PizzaParaAvaliar.getNota()+"'");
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
		btnNewButton.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton.setFont(new Font("Palatino Linotype", Font.PLAIN, 15));
		btnNewButton.setBounds(147, 104, 85, 21);
		contentPane.add(btnNewButton);
		
		JLabel lblNewLabel_2 = new JLabel("Pague Pelo\r\n");
		lblNewLabel_2.setFont(new Font("Palatino Linotype", Font.PLAIN, 22));
		lblNewLabel_2.setBounds(135, 75, 116, 31);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\Pedro\\Downloads\\PIX_74x74.png"));
		lblNewLabel_3.setBounds(242, 91, 74, 74);
		contentPane.add(lblNewLabel_3);
		
		JButton btnNewButton_1 = new JButton("Voltar ao menu");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		        new InterfaceGrafica().setVisible(true);
		        dispose();
			}
		});
		btnNewButton_1.setBackground(new Color(0, 176, 176));
		btnNewButton_1.setForeground(new Color(255, 255, 255));
		btnNewButton_1.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton_1.setFont(new Font("Palatino Linotype", Font.PLAIN, 11));
		btnNewButton_1.setBounds(127, 29, 125, 21);
		contentPane.add(btnNewButton_1);
	}
}
