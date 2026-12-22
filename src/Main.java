import javax.swing.JFrame;

public class Main {

	public static void main(String[] args) {
		
		ColisionRectangulos panel = new ColisionRectangulos();
		
		JFrame frame = new JFrame("Ejemplo Rectangulos");
		frame.setSize(500,500);
		frame.add(panel);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);

	}

}
