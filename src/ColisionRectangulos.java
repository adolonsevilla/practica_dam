import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JPanel;

public class ColisionRectangulos extends JPanel implements KeyListener{
	
	private Rectangle rectanguloFijo;
	private Rectangle rectanguloMovil;
	private int movimiento = 10;
	
	public ColisionRectangulos() {
		
		rectanguloFijo = new Rectangle(50,50,50,50);
		rectanguloMovil = new Rectangle(200,200,50,50);
		
		setFocusable(true);
		addKeyListener(this);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		g.setColor(Color.ORANGE);
		g.fillRect(rectanguloFijo.x, rectanguloFijo.y, rectanguloFijo.width,rectanguloFijo.height);
		g.setColor(Color.GREEN);
		g.fillRect(rectanguloMovil.x, rectanguloMovil.y, rectanguloMovil.width,rectanguloMovil.height);
		
		if(rectanguloMovil.intersects(rectanguloFijo)) {
			g.setColor(Color.BLACK);
			g.drawString("SE HA PRODUCIDO UNA COLISION ENTRE RECTÁNGULOS", 150, 20);
		}
	}

	@Override
	public void keyTyped(KeyEvent e) {
		
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		int tecla = e.getKeyCode();
		if(tecla == KeyEvent.VK_UP) {
			rectanguloMovil.y -= movimiento;
		}else if(tecla == KeyEvent.VK_DOWN) {
			rectanguloMovil.y += movimiento;
		}else if(tecla == KeyEvent.VK_LEFT) {
			rectanguloMovil.x -= movimiento;
		}else if(tecla == KeyEvent.VK_RIGHT) {
			rectanguloMovil.x += movimiento;
		}
		repaint();
	}		

	@Override
	public void keyReleased(KeyEvent e) {
		
		
	}
	
	
	
	

}








