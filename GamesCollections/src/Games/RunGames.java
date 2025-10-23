package Games;

import Maumau.Maumau;
import Blackjack.BlackjackClass;
import java.util.Scanner;

public class RunGames
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Was wollen sie Spielen? Maumau oder Blackjack");
		String ans = sc.next();
		if (ans.equalsIgnoreCase("Maumau"))
		{
			Maumau m1 = new Maumau();
			m1.run();
		}
		else if (ans.equalsIgnoreCase("Blackjack"))
		{
			BlackjackClass j1 = new BlackjackClass();
			j1.run();
		}

		
		
	}
}
