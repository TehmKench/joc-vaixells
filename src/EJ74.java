import java.util.Scanner;

public class EJ74 {

	public static void main(String[] args) {
		Scanner llegir = new Scanner(System.in);

		/*Exercici a classe: Joc d'enfonsar vaixells.
		- Pinta un taulell de 4 x 4.
		- Genera aleatòriament un vaixell en una de les caselles, però no l'ensenyis.
		- Demana a l'usuari que entri una coordenada en el format B1, A4, per exemple.
		- Si no l'encerta diu les coordenades i aigua, per exemple, B1 = AIGUA i segueix jugant.
		- Si encerta la casella on està el vaixell GUANYA: TOCAT i ENFONSAT, acaba
		  el joc i mostra la posició del vaixell.
		- Que mostri la quantitat d'intents que ha fet.*/

		char[][] taulell = new char[4][4];

		// Omplim el taulell d'aigua
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				taulell[i][j] = '~';
			}
		}

		// Amaguem el vaixell en una casella a l'atzar
		int filaVaixell = (int) (Math.random() * 4);
		int columnaVaixell = (int) (Math.random() * 4);

		String lletres = "ABCD";
		int intents = 0;
		boolean guanyat = false;

		while (!guanyat) {
			// Pintem el taulell
			System.out.println("  A B C D");
			for (int i = 0; i < 4; i++) {
				System.out.print((i + 1) + " ");
				for (int j = 0; j < 4; j++) {
					System.out.print(taulell[i][j] + " ");
				}
				System.out.println();
			}

			System.out.println("Entra una coordenada (ex: B1):");
			String coordenada = llegir.next().toUpperCase();

			// Coordenada vàlida: una lletra A-D i un número 1-4
			if (!coordenada.matches("[A-D][1-4]")) {
				System.out.println("Coordenada no vàlida, torna-ho a provar.");
				continue;
			}

			// La lletra és la columna i el número la fila
			int columna = lletres.indexOf(coordenada.charAt(0));
			int fila = coordenada.charAt(1) - '1';

			// Si ja hi havia disparat, no compta com a intent
			if (taulell[fila][columna] == 'X') {
				System.out.println("Ja hi has disparat a " + coordenada + ", prova una altra casella.");
				continue;
			}
			intents++;

			if (fila == filaVaixell && columna == columnaVaixell) {
				System.out.println(coordenada + " = TOCAT i ENFONSAT!");
				guanyat = true;
			} else {
				System.out.println(coordenada + " = AIGUA");
				taulell[fila][columna] = 'X';
			}
		}

		System.out.println("El vaixell era a " + lletres.charAt(columnaVaixell) + (filaVaixell + 1));
		System.out.println("Has fet " + intents + " intents.");

		llegir.close();
	}
}
