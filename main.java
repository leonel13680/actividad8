package Villarrubia;

public class main {

	public static void main(String[] args) {
		 Guerrero Guerrero1 = new Guerrero("messi",  1, 12, 2, "pelota");

		 Guerrero Guerrero2 = new Guerrero("cristiano",  1, 12, 2, "arco");
		
		 System.out.println("info inicial:");
		 
		 Guerrero1.mostrarInfo();
		 Guerrero2.mostrarInfo();
		 
		 System.out.println("ataque fuerte:");
		 
		 Guerrero1.atacar(Guerrero2);
		 Guerrero2.atacar(Guerrero1);
		 
		 System.out.println("info actualizada despues del ataque fuerte:");
		 Guerrero1.mostrarInfo();
		 Guerrero2.mostrarInfo();
		 
		 System.out.println("subida de nivel:");
		 
		 Guerrero1.subirNivel();
		 Guerrero2.subirNivel();
		 
		 System.out.println("info actualizada despues de subir de nivel:");
		 Guerrero1.mostrarInfo();
		 Guerrero2.mostrarInfo();
	}

}
