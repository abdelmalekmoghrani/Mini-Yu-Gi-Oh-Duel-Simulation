import java.util.Scanner;

import classes.Card;
import classes.Monster;
import classes.Player;
	

public class Main {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		boolean gameRuns = true ;
		
		int round = 1;
		
		//creating the Players
		System.out.print("Enter Player 1 name: ");
		String name1 = scanner.nextLine();
		Player player1 = new Player(name1);
		player1.setPoints(4000);

		String name2;
		do {
			System.out.print("Enter Player 2 name: ");
			name2 = scanner.nextLine();
		} while(name2.equals(name1));
		Player player2 = new Player(name2);
		player2.setPoints(4000);
		
		Player winner = null;
		
		//creating 20 Monsters
		Monster[] cards = new Monster[12];
        cards[0]  = new Monster(2000, 1500, "Shadow Mage", "Dark magic");
        cards[1]  = new Monster(2000, 1500, "Void Warlock", "Abyss magic");
        cards[2]  = new Monster(3000, 2500, "Storm Wyrm", "Thunder dragon");
        cards[3]  = new Monster(3000, 2500, "Tempest Drake", "Wind dragon");
        cards[4]  = new Monster(1500, 1200, "Iron Raider", "Melee fighter");
        cards[5]  = new Monster(1500, 1200, "Steel Bruiser", "Frontline fighter");
        cards[6]  = new Monster(1800, 1000, "Dawn Warden", "Castle guard");
        cards[7]  = new Monster(1800, 1000, "Sun Sentinel", "Royal guard");
        cards[8]  = new Monster(1000, 2000, "Moss Tortoise", "Armored shell");
        cards[9]  = new Monster(1000, 2000, "Stone Shell", "Rock defender");
        cards[10] = new Monster(2500, 1800, "Magma Fiend", "Lava creature");
        cards[11] = new Monster(2500, 1800, "Cinder Demon", "Fire creature");
        cards[12] = new Monster(2200, 1600, "Crimson Hound", "Blood beast");
        cards[13] = new Monster(2200, 1600, "Frost Serpent", "Ice reptile");
        cards[14] = new Monster(1200, 2200, "Granite Golem", "Stone guardian");
        cards[15] = new Monster(1200, 2200, "Bronze Colossus", "Ancient statue");
        cards[16] = new Monster(2800, 3000, "Thunder Knight", "Storm warrior");
        cards[17] = new Monster(2800, 3000, "Blaze Paladin", "Holy warrior");
        cards[18] = new Monster(1700, 1300, "Shadow Assassin", "Night stalker");
        cards[19] = new Monster(1700, 1300, "Phantom Blade", "Ghost swordsman");
		
		//card distribution
		for(int i = 0 ; i < 20 ; i += 2) {
			player1.addCard(cards[i]);
			player2.addCard(cards[i+1]);
		}
		
		//choosing the active player or who goes first
		boolean chosen = false;
		while (!chosen) {
			System.out.print("enter the name of the player who starts the game:");
			String firstname = scanner.nextLine();
			System.out.println();
			if (firstname.equals(name1)){
				player1.setisActive(true);
				player2.setisActive(false);
				chosen = true;
			}else if (firstname.equals(name2)){
				player1.setisActive(false);
				player2.setisActive(true);
				chosen = true;
			}else {
				System.out.println("name not found,try again");
			}
		}
		while(gameRuns == true) {
			
			//starting the round
			String roundRespond;
			do {
				System.out.printf("start round %d ? (click y) " , round);
				roundRespond = scanner.next();
				System.out.println();
			} while(roundRespond == "y");
			round += 1;
			
			//call summon function starting by the active player then the second
			if(!(player1.getFieldCard() != null && player2.getFieldCard() != null && player1.getCardnbr() == 0 && player2.getCardnbr() == 0)) {
				if(player1.getisActive()) {
					
					if(player1.getCardnbr() > 0) {
						player1.summon();	
					}
					if(player2.getCardnbr() > 0) {
						player2.summon();	
					}
					
				} else{
					
					if(player2.getCardnbr() > 0) {
						player2.summon();	
					}
					if(player1.getCardnbr() > 0) {
						player1.summon();	
					}
					
				}
			} else {
				System.out.printf("the Card that in %s Filed is: \n" , player1.getName());
				System.out.println(player1.getFieldCard());
				System.out.println();
				
				System.out.printf("the Card that in %s Filed is: \n" , player2.getName());
				System.out.println(player2.getFieldCard());
				System.out.println();
			}
		
			//initiate the battle by the active player (question)
			String startRespond;
			
			do {
				System.out.print("start the battle ? (click y) ");
				startRespond = scanner.next();
				System.out.println();
			} while(startRespond == "y");
		
			//battle runs
			if(player1.getisActive() == true) {
				battle(player1 , player2);
			} else {
				battle(player2 , player1);
			}
			
			//display life points and the field state using status method
			status(player1);
			status(player2);
			
			
			winner = checkWinner(player1, player2);
			
			//stopping the game
			if(winner == null){
				//changing the turn
				if(player1.getisActive()) {
					if((player1.getCardnbr() > 0 && player2.getCardnbr() > 0) || (player1.getCardnbr() == 0 && player2.getCardnbr() > 0)) {
						player1.setisActive(false);
						player2.setisActive(true);
					} else if(player1.getCardnbr() > 0 && player2.getCardnbr() == 0 ) {
						player1.setisActive(true);
						player2.setisActive(false);
					}
				} else {
					if((player2.getCardnbr() > 0 && player1.getCardnbr() > 0) || (player2.getCardnbr() == 0 && player1.getCardnbr() > 0)) {
						player1.setisActive(true);
						player2.setisActive(false);
					} else if(player2.getCardnbr() > 0 && player1.getCardnbr() == 0 ) {
						player1.setisActive(true);
						player2.setisActive(false);
					}
				}	
				
			} else {
				gameRuns = false;
			}
			
	}
}
		
	
		
		
		
	static void battle(Player attacker, Player defender) {
		Monster atker = (Monster) attacker.getFieldCard();
		Monster defer = (Monster) defender.getFieldCard();
		System.out.println("-Attaker monster:\n" + atker);
		System.out.println();
		System.out.println("-Defender monster:\n" + defer);
		System.out.println();

		if(atker != null && defer != null) {
			if (atker.getAtk() == defer.getAtk()) {
				attacker.setFieldCard(null);
				defender.setFieldCard(null);
				System.out.println("*Both monsters are destroyed");
				System.out.println();
			} else if (atker.getAtk() > defer.getAtk()) {
				defender.setFieldCard(null);
				System.out.println("*Defender is destroyed");
				System.out.println();
			} else {
				attacker.setFieldCard(null);
				attacker.damage(800);
				System.out.println("*Attacker is destroyed");
				System.out.println();
			}
		} else {
			defender.damage(800);
			System.out.printf("*%s does not have a defender" , defender.getName());
			System.out.println();
		}
	}

	static void status(Player ply) {
		System.out.printf("%s life points = %d \n", ply.getName(), ply.getPoint());
		
		if (ply.getFieldCard() == null) {
			System.out.println("Filed is empty");
			System.out.println();
		} else {
			System.out.printf("the Card that in %s Filed is: \n" , ply.getName());
			System.out.println(ply.getFieldCard());
			System.out.println();
		}
	}
	
	static Player checkWinner(Player player1, Player player2) {
		
		if (player1.getPoint() <= 0 || player2.getPoint() <= 0) {
			if (player1.getPoint() <= 0 && player2.getPoint() <= 0) {
				System.out.println("Draw");
				return new Player("Draw");
			} else if (player1.getPoint() <= 0) {
				System.out.println(player2.getName() + " wins");
				return player2;
			} else {
				System.out.println(player1.getName() + " wins");
				return player1;
			}
		} else if(player1.getCardnbr() == 0 && player2.getCardnbr() == 0 && player1.getFieldCard() == null && player2.getFieldCard() == null) {
			if (player1.getPoint() > player2.getPoint()) {	
				System.out.println(player1.getName() + " wins");
				return player1;
			} else if (player2.getPoint() > player1.getPoint()) {
				System.out.println(player2.getName() + " wins");
				return player2;
			} else {
				System.out.println("Draw");
				return new Player("Draw");
			}	
		} else {
			return null;
		}
	}

}
