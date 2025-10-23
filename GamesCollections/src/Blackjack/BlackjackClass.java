package Blackjack;

import java.util.Scanner;

public class BlackjackClass
{
	public void run()
	{
		Scanner sc = new Scanner(System.in);

		Controller b1 = new Controller();
		b1.preparationOfGame();
		boolean tryAgain;
		do
		{
			b1.newRound();
			b1.round();
			System.out.println("wanna play again? yes or not");
			String answer = sc.next();
			if (answer.equals("yes"))
				tryAgain = true;
			else
			{
				tryAgain = false;
			}
		}
		while (tryAgain);

	}
}
