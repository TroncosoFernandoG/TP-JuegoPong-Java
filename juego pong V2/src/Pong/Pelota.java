package Pong;

import java.awt.Color;
import java.awt.Graphics;

public class Pelota {

	public static final int SIZE = 16;

	private static final double Velocid_inicia = 3.0;
	private static final double Velocidad_maxima = 10.0;
	private static final double Incremento_Velocidad = 0.2;

	private int x, y;
	private int xVel, yVel;
	private double speed;


	public Pelota() {
		reset();
	}

	private void reset() {
		x = Game.WIDTH / 2 - SIZE / 2;
		y = Game.HEIGHT / 2 - SIZE / 2;

		xVel = Game.sign(Math.random() * 2.0 - 1);
		yVel = Game.sign(Math.random() * 2.0 - 1);
		
		speed = Velocid_inicia;
	}

	public void draw(Graphics g) {
		g.setColor(Color.white);
		g.fillOval(x, y, SIZE, SIZE);
	}


	public void update(Paleta lp, Paleta rp) {

		x += xVel * speed;
		y += yVel * speed;

		if (y + SIZE >= Game.HEIGHT || y <= 0) {
			changeYDir();
		}

		if (x + SIZE >= Game.WIDTH) {
			lp.addPoint();
			reset();
		}
		if (x <= 0) {
			rp.addPoint();
			reset();
		}
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public void changeXDir() {
		xVel *= -1;
		
		if (speed < Velocidad_maxima) {
			speed += Incremento_Velocidad;
			if (speed > Velocidad_maxima) {
				speed = Velocidad_maxima;
			}
		}
	}

	public void changeYDir() {
		yVel *= -1;
	}

}