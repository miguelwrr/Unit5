package ej4;

abstract class Electrodomestico {

	protected double precioBase = 100;
	protected Color color = Color.BLANCO;
	protected char consumoEnergetico = 'F';
	protected int peso = 5;
	
	public Electrodomestico(double precio, int peso) {
		setPrecioBase(precio);
		setPeso(peso);
	}
	
	public Electrodomestico(double precio, String color, char consumo, int peso) {
		setPrecioBase(precio);
		setColor(color);
		setConsumoEnergetico(consumo);
		setPeso(peso);
	}

	public double getPrecioBase() {
		return precioBase;
	}

	public void setPrecioBase(double precioBase) {
		if(precioBase>0)
			this.precioBase = precioBase;
	}

	public Color getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = comprobarColor(color);
	}

	public char getConsumoEnergetico() {
		return consumoEnergetico;
	}

	public void setConsumoEnergetico(char consumoEnergertico) {
		if(comprobarConsumoEnergetico(consumoEnergertico))
			this.consumoEnergetico = consumoEnergertico;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(int peso) {
		if(peso>0)
			this.peso = peso;
	}
	
	
	private static boolean comprobarConsumoEnergetico(char letra) {
		char[] consumos = {'A', 'B', 'C', 'D', 'E', 'F'};
		boolean found = false;
		for(char let : consumos) {
			if(letra == let) {
				found = true;
				break;
			}
		}
		return found;
	}
	
	private static Color comprobarColor(String color) {
		color = color.toUpperCase();
		
		Color colorResultado = Color.BLANCO;
		for(Color col : Color.values()) {
			if(col.toString().equals(color)) {
				colorResultado = col;
				break;
			}
		}
		return colorResultado;
	}
	
	
	public double precioFinal(){
		double precio = precioBase;
		switch(consumoEnergetico) {
		case 'A':
			precio += 100;
			break;
		case 'B':
			precio += 80;
			break;
		case 'C':
			precio += 60;
			break;
		case 'D':
			precio += 50;
			break;
		case 'E':
			precio += 30;
			break;
		case 'F':
			precio += 10;
			break;
		}
		
		if(peso<20) {
			precio += 10;
		}else if(peso<50) {
			precio += 50;
		}else if(peso<80) {
			precio += 80;
		}else {
			precio += 100;
		}
		
		return precio;
	}
}
