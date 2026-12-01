package Villarrubia;

public class personaje  {
	protected String nombre ;
	private int nivel ;
	private int hp ;
	private int ataque ;
	
	protected personaje(String nombre, int nivel, int hp, int ataque) {
		super();
		this.nombre = nombre;
		this.nivel = nivel;
		this.hp = hp;
		this.ataque = ataque;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getNivel() {
		return nivel;
	}
	public void setNivel(int nivel) {
		this.nivel = nivel ;
	}
		
	public int getHp() {
		return hp;
	}
	public void setHp(int hp) {
		this.hp = hp;
	}
	protected int getAtaque() {
		return ataque;
	}
	protected void setAtaque(int ataque) {
		this.ataque = ataque;
	}
	public void subirNivel() {
	    nivel++;
	    hp += 10;
	    ataque += 5;
	}
	public void recibirDanio(int cantidad) {
	    hp -= cantidad;

	    if (hp < 0) {
	        hp = 0;
	    }
	}
	public boolean estaVivo() {
	    return hp > 0;
	}
	
	
	@Override
	public String toString() {
		return "personaje [nombre=" + nombre + ", nivel=" + nivel + ", hp=" + hp + ", ataque=" + ataque + "]";
	}
	public void mostrarInfo() {
   
		System.out.println( toString()  );
    }
}
