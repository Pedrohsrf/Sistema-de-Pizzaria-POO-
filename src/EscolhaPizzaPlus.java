package Pizzaria;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class EscolhaPizzaPlus extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private static ClientePlus Cliente;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EscolhaPizzaPlus frame = new EscolhaPizzaPlus(Cliente);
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
	public EscolhaPizzaPlus(ClientePlus Cliente) {
        this.Cliente = Cliente;
        Pedido Pedido = new Pedido(Cliente);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(200, 200, 700, 600);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(241, 241, 241));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Pizzaria Bella Massa");
		lblNewLabel.setFont(new Font("Palatino Linotype", Font.PLAIN, 22));
		lblNewLabel.setBounds(221, 10, 211, 44);
		contentPane.add(lblNewLabel);
		
		JButton btnNewButton_1 = new JButton("Adicionar ao carrinho");
		btnNewButton_1.setBackground(new Color(255, 0, 0));
		btnNewButton_1.setForeground(new Color(255, 255, 255));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Pizza PizzaCalabresa = new Pizza("Pizza", "Calabresa Tradizionale", "Catupiry", "Calabresa, cebola, azeitona", "Grande", 45.0);
					String NovoIngrediente = JOptionPane.showInputDialog("Deseja acrecentar algum ingrediente ?(Clique em 'Ok' se não quiser adicionar nada)");
					if(NovoIngrediente.equals("")) {
					}
					else {
						PizzaCalabresa.AdicionarIngredientes(NovoIngrediente);
					}
					Pedido.AdicionarProduto(PizzaCalabresa);
					JOptionPane.showMessageDialog(null, "Pizza Tradizionale adicionada ao carrinho! R$ " +PizzaCalabresa.getPreço());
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
		btnNewButton_1.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton_1.setFont(new Font("Palatino Linotype", Font.PLAIN, 11));
		btnNewButton_1.setBounds(10, 223, 160, 23);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Adicionar ao carrinho");
		btnNewButton_2.setBackground(new Color(255, 0, 0));
		btnNewButton_2.setForeground(new Color(255, 255, 255));
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Pizza PizzaMargherita = new Pizza("Pizza", "Margherita d´Italia", "Catupiry", "Mussarela de búfala, Folhas de manjericão fresco, Azeite de oliva extra virgem", "Grande", 60.0);
					String NovoIngrediente = JOptionPane.showInputDialog("Deseja acrecentar algum ingrediente ?(Clique em 'Ok' se não quiser adicionar nada)");
					if(NovoIngrediente.equals("")) {
					}
					else {
						PizzaMargherita.AdicionarIngredientes(NovoIngrediente);
						JOptionPane.showMessageDialog(null, "Ingredientes Incrementados\n"+PizzaMargherita.getIngredientesIncrementados());
					}
					Pedido.AdicionarProduto(PizzaMargherita);
					JOptionPane.showMessageDialog(null, "Pizza Margherita d´Italia adicionada ao carrinho! R$ " +PizzaMargherita.getPreço());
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
		btnNewButton_2.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton_2.setFont(new Font("Palatino Linotype", Font.PLAIN, 11));
		btnNewButton_2.setBounds(272, 223, 160, 23);
		contentPane.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("Adicionar ao carrinho");
		btnNewButton_3.setBackground(new Color(255, 0, 0));
		btnNewButton_3.setForeground(new Color(255, 255, 255));
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Pizza PizzaPeperoni = new Pizza("Pizza", "Peperoni di Napoli", "Catupiry", "Queijo mussarela ralado, Fatias de peperoni, Orégano seco", "Grande", 55.0);
					String NovoIngrediente = JOptionPane.showInputDialog("Deseja acrecentar algum ingrediente ?(Clique em 'Ok' se não quiser adicionar nada)");
					if(NovoIngrediente.equals("")) {
					}
					else {
						PizzaPeperoni.AdicionarIngredientes(NovoIngrediente);
					}
					Pedido.AdicionarProduto(PizzaPeperoni);
					JOptionPane.showMessageDialog(null, "Pizza Peperoni di Napoli adicionada ao carrinho! R$ " +PizzaPeperoni.getPreço());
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
		btnNewButton_3.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton_3.setFont(new Font("Palatino Linotype", Font.PLAIN, 11));
		btnNewButton_3.setBounds(516, 223, 160, 23);
		contentPane.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("Adicionar ao carrinho");
		btnNewButton_4.setBackground(new Color(255, 0, 0));
		btnNewButton_4.setForeground(new Color(255, 255, 255));
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					Bebida CocaZero = new Bebida("Bebida","Coca-Cola ZERO","600ml", 10.0);
					Pedido.AdicionarProduto(CocaZero);
					JOptionPane.showMessageDialog(null, "Coca-Cola ZERO adicionada ao carrinho! R$ " +CocaZero.getPreço());
			}
		});
		btnNewButton_4.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton_4.setFont(new Font("Palatino Linotype", Font.PLAIN, 11));
		btnNewButton_4.setBounds(10, 430, 160, 23);
		contentPane.add(btnNewButton_4);
		
		JButton btnNewButton_5 = new JButton("Adicionar ao carrinho");
		btnNewButton_5.setBackground(new Color(255, 0, 0));
		btnNewButton_5.setForeground(new Color(255, 255, 255));
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Bebida Agua = new Bebida("Bebida","Água","500ml", 5.0);
				Pedido.AdicionarProduto(Agua);
				JOptionPane.showMessageDialog(null, "Água adicionada ao carrinho! R$ " +Agua.getPreço());
			}
		});
		btnNewButton_5.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton_5.setFont(new Font("Palatino Linotype", Font.PLAIN, 11));
		btnNewButton_5.setBounds(272, 430, 160, 23);
		contentPane.add(btnNewButton_5);
		
		JButton btnNewButton_6 = new JButton("Adicionar ao carrinho");
		btnNewButton_6.setBackground(new Color(255, 0, 0));
		btnNewButton_6.setForeground(new Color(255, 255, 255));
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Bebida Suco = new Bebida("Bebida","Suco de Laranja","1l", 5.0);
				Pedido.AdicionarProduto(Suco);
				JOptionPane.showMessageDialog(null, "Suco de Laranja adicionada ao carrinho! R$ " +Suco.getPreço());
			}
		});
		btnNewButton_6.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton_6.setFont(new Font("Palatino Linotype", Font.PLAIN, 11));
		btnNewButton_6.setBounds(516, 430, 160, 23);
		contentPane.add(btnNewButton_6);
		
		JLabel lblNewLabel_1 = new JLabel("PLUS");
		lblNewLabel_1.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_1.setFont(new Font("Palatino Linotype", Font.PLAIN, 11));
		lblNewLabel_1.setBounds(406, 37, 58, 13);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\Pedro\\Downloads\\pizza_160x97.jpg"));
		lblNewLabel_2.setBounds(10, 116, 160, 97);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Pizzas");
		lblNewLabel_3.setFont(new Font("Palatino Linotype", Font.PLAIN, 22));
		lblNewLabel_3.setBounds(302, 50, 71, 31);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Bebidas\r\n");
		lblNewLabel_4.setFont(new Font("Palatino Linotype", Font.PLAIN, 22));
		lblNewLabel_4.setBounds(304, 264, 88, 37);
		contentPane.add(lblNewLabel_4);
		
		JLabel lblNewLabel_2_1 = new JLabel("");
		lblNewLabel_2_1.setIcon(new ImageIcon("C:\\Users\\Pedro\\Downloads\\pizza4_160x97.jpg"));
		lblNewLabel_2_1.setBounds(272, 116, 160, 97);
		contentPane.add(lblNewLabel_2_1);
		
		JLabel lblNewLabel_2_1_1 = new JLabel("");
		lblNewLabel_2_1_1.setIcon(new ImageIcon("C:\\Users\\Pedro\\Downloads\\pizza3_160x97.jpg"));
		lblNewLabel_2_1_1.setBounds(516, 116, 160, 97);
		contentPane.add(lblNewLabel_2_1_1);
		
		JLabel lblNewLabel_2_1_1_1 = new JLabel("");
		lblNewLabel_2_1_1_1.setIcon(new ImageIcon("C:\\Users\\Pedro\\Downloads\\images (1)_resized.jpg"));
		lblNewLabel_2_1_1_1.setBounds(10, 323, 160, 97);
		contentPane.add(lblNewLabel_2_1_1_1);
		
		JLabel lblNewLabel_2_1_1_2 = new JLabel("");
		lblNewLabel_2_1_1_2.setIcon(new ImageIcon("C:\\Users\\Pedro\\Downloads\\transferir (1)_resized.jpg"));
		lblNewLabel_2_1_1_2.setBounds(272, 323, 160, 97);
		contentPane.add(lblNewLabel_2_1_1_2);
		
		JLabel lblNewLabel_2_1_1_3 = new JLabel("");
		lblNewLabel_2_1_1_3.setIcon(new ImageIcon("C:\\Users\\Pedro\\Downloads\\anúncio-do-suco-de-laranja-84398390_resized.jpg"));
		lblNewLabel_2_1_1_3.setBounds(516, 323, 160, 97);
		contentPane.add(lblNewLabel_2_1_1_3);
		
		JLabel lblNewLabel_5 = new JLabel("Calabresa Tradizionale");
		lblNewLabel_5.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_5.setFont(new Font("Palatino Linotype", Font.PLAIN, 16));
		lblNewLabel_5.setBounds(14, 93, 166, 23);
		contentPane.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Margherita D´Italia");
		lblNewLabel_6.setFont(new Font("Palatino Linotype", Font.PLAIN, 16));
		lblNewLabel_6.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_6.setBounds(282, 94, 142, 23);
		contentPane.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Peperoni di Napoli");
		lblNewLabel_7.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_7.setFont(new Font("Palatino Linotype", Font.PLAIN, 16));
		lblNewLabel_7.setBounds(525, 93, 142, 17);
		contentPane.add(lblNewLabel_7);
		
		JLabel lblNewLabel_5_1 = new JLabel("Coca-Cola ZERO");
		lblNewLabel_5_1.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_5_1.setFont(new Font("Palatino Linotype", Font.PLAIN, 16));
		lblNewLabel_5_1.setBounds(27, 301, 130, 23);
		contentPane.add(lblNewLabel_5_1);
		
		JLabel lblNewLabel_5_2 = new JLabel("Água");
		lblNewLabel_5_2.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_5_2.setFont(new Font("Palatino Linotype", Font.PLAIN, 16));
		lblNewLabel_5_2.setBounds(333, 299, 47, 22);
		contentPane.add(lblNewLabel_5_2);
		
		JLabel lblNewLabel_5_2_1 = new JLabel("Suco de Laranja");
		lblNewLabel_5_2_1.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel_5_2_1.setFont(new Font("Palatino Linotype", Font.PLAIN, 16));
		lblNewLabel_5_2_1.setBounds(539, 299, 114, 22);
		contentPane.add(lblNewLabel_5_2_1);
		
		JButton btnNewButton = new JButton("");
		btnNewButton.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					JOptionPane.showMessageDialog(null, Pedido.ExibirPedido());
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
		btnNewButton.setBackground(new Color(255, 0, 0));
		btnNewButton.setForeground(new Color(255, 0, 0));
		btnNewButton.setIcon(new ImageIcon("C:\\Users\\Pedro\\Downloads\\5381441_resized_58x44.png"));
		btnNewButton.setBounds(594, 4, 60, 50);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_8 = new JButton("Pagar");
		btnNewButton_8.setForeground(new Color(255, 255, 255));
		btnNewButton_8.setBackground(new Color(255, 0, 0));
		btnNewButton_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
			        new PagamentoFinal(Pedido).setVisible(true);
			        new InterfaceGrafica().dispose();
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
		btnNewButton_8.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton_8.setFont(new Font("Palatino Linotype", Font.PLAIN, 30));
		btnNewButton_8.setBounds(101, 480, 492, 37);
		contentPane.add(btnNewButton_8);
		
		JButton btnNewButton_7 = new JButton("LIMPAR");
		btnNewButton_7.setForeground(new Color(255, 255, 255));
		btnNewButton_7.setBackground(new Color(255, 0, 0));
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Pedido.LimparCarrinho();
				JOptionPane.showMessageDialog(null, "Todos os itens foram removidos do Carrinho");
			}
		});
		btnNewButton_7.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton_7.setFont(new Font("Palatino Linotype", Font.PLAIN, 11));
		btnNewButton_7.setBounds(582, 60, 85, 21);
		contentPane.add(btnNewButton_7);
		
		JButton btnNewButton_9 = new JButton("Matriz Cardapio");
		btnNewButton_9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String[][] Menu = {
							{"Calabresa Tradizionale", "Margherita D´Italia", "Peperoni di Napoli"},
						    {"Coca-Cola ZERO", "Água", "Suco de Laranja"}
						};
					JOptionPane.showMessageDialog(null,"Pizzas: |" + Menu[0][0] +"," +Menu[0][1]+"," +Menu[0][2]+"|\n"+"Bebida:|"+ Menu[1][0] +"," +Menu[1][1]+"," +Menu[1][2]+"|\n");
					double[][] Preços = {
							{45.00, 60.00, 55.00},
						    {10.00, 5.00, 8.00}
						};
					JOptionPane.showMessageDialog(null,"Pizzas: |" + Preços[0][0] +"," +Preços[0][1]+"," +Preços[0][2]+"|\n"+"Bebida:|"+ Preços[1][0] +"," +Preços[1][1]+"," +Preços[1][2]+"|\n");
				} catch (NullPointerException ex) {
				    JOptionPane.showMessageDialog(null, "Erro: um campo obrigatório não foi preenchido.");
				    System.out.println("Error: "+ex.getMessage());
				} catch (NumberFormatException ex) {
				    JOptionPane.showMessageDialog(null, "Erro: formato inválido ao inserir dados numéricos.");
				    System.out.println("Error: "+ex.getMessage());
				} catch (IllegalArgumentException ex) {
				    JOptionPane.showMessageDialog(null, "Erro: argumento inválido. " + ex.getMessage());
				    System.out.println("Error: "+ex.getMessage());
				} 
				catch (ArrayIndexOutOfBoundsException ex) {
				    JOptionPane.showMessageDialog(null, "Erro inesperado: " + ex.getMessage());
				    ex.printStackTrace();
				    System.out.println("Error: "+ex.getMessage());
				}catch (Exception ex) {
				    JOptionPane.showMessageDialog(null, "Erro inesperado: " + ex.getMessage());
				    ex.printStackTrace();
				    System.out.println("Error: "+ex.getMessage());
				}
			}
		});
		btnNewButton_9.setBackground(new Color(255, 0, 0));
		btnNewButton_9.setForeground(new Color(255, 255, 255));
		btnNewButton_9.setVerticalAlignment(SwingConstants.TOP);
		btnNewButton_9.setFont(new Font("Palatino Linotype", Font.PLAIN, 10));
		btnNewButton_9.setBounds(454, 33, 114, 21);
		contentPane.add(btnNewButton_9);
	}
}
