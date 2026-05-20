package interfaz;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

//Clase independiente que agrupa todos los componentes JButton y JLabel de Consultas
public class Etiquetas {
	public JLabel lblResultado;
	public JButton btnDepar;
	public JButton btnEmple;
	public JButton btnEstadDepar;
	public JButton btnEstadEmple;
	public JLabel label_1;

	public Etiquetas(JPanel panel) {
		label_1 = new JLabel("CONSULTAS A LA BBDD");
		label_1.setForeground(Color.BLUE);
		label_1.setFont(new Font("Sylfaen", Font.BOLD, 15));
		label_1.setBounds(112, 24, 217, 32);
		panel.add(label_1);

		btnDepar = new JButton("Ver departamentos");
		btnDepar.setBounds(111, 92, 218, 23);
		panel.add(btnDepar);

		btnEmple = new JButton("Ver empleados");
		btnEmple.setBounds(111, 128, 218, 23);
		panel.add(btnEmple);

		btnEstadDepar = new JButton("Estadisticas departamentos");
		btnEstadDepar.setBounds(111, 164, 218, 23);
		panel.add(btnEstadDepar);

		btnEstadEmple = new JButton("Estadisticas empleados");
		btnEstadEmple.setBounds(111, 200, 218, 23);
		panel.add(btnEstadEmple);

		lblResultado = new JLabel("---------------------------------------------------------------------");
		lblResultado.setForeground(Color.RED);
		lblResultado.setFont(new Font("Dialog", Font.BOLD, 14));
		lblResultado.setBounds(44, 272, 345, 14);
		panel.add(lblResultado);
	}
}
