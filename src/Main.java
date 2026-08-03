import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		// Scanner pour gérer les+ données entrées par l'utilisateur
		Scanner scan = new Scanner(System.in);
		
		// Nombre à deviner
		int number;
		// Nombre entré par l'utilisateur, par défaut -1
		int input_number = -1;
		// Nombre de tentatives
		int attempts = 0;
		// Booléen qui indique si l'utilisateur veut jouer
		boolean wants_to_play;
		
		
		while(true) {
			System.out.println("Bonjour, souhaitez-vous jouer à mon jeu ? (O/N)");
			
			// Vérifier si l'utilisateur a entré un nombre entier
			if (scan.hasNext()) {
				wants_to_play = scan.next().equalsIgnoreCase("o");
				break;
			}
		}
		
		while(wants_to_play) {
			// Générer un nombre aléatoire entre 1 et 100 à deviner
			number = (int) (Math.random() * 100) + 1;
			attempts = 0;
			
			System.out.println("Saisissez une valeur comprise entre 1 et 100 : ");
			while (input_number != number) {
				// Vérifier si l'utilisateur a entré un nombre entier
				if (scan.hasNextInt()) {
					// Récupérer la valeur entrée par l'utilisateur
					input_number = scan.nextInt();
					
					// Vérifier si la valeur est comprise entre 1 et 100
					if ((input_number >= 1) && (input_number <= 100)) {
						// Si l'utilisateur a entré la mauvaise valeur, indiquer si le nombre à deviner est plus grand ou plus petit
						if (input_number != number) {
							System.out.println((input_number < number) ? "Saisissez une valeur plus grande : " : "Saisissez une valeur plus petite : ");
						}
						// Ajoute un coup au compteur
						attempts++;
					}
					// Sinon, redemander une saisie
					else {
						System.out.println("Le nombre doit être compris entre 1 et 100");
					}
				}
				// Si ce n'est pas un nombre entier, redemander une saisie
				else {
					System.out.println("Ce n'est pas un nombre entier");
					scan.next();
				}
			}
			
			// Si le nombre est trouvé, afficher le nombre de coups
			System.out.println("Nombre trouvé en " + attempts + " coups");
			
			// Proposer à l'utilisateur de rejouer
			System.out.println("Voulez-vous réessayer ? (O/N)");
			wants_to_play = scan.next().equalsIgnoreCase("o");
		}
		
		
	}

}
