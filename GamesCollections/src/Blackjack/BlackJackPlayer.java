package Blackjack;

import java.util.ArrayList;
import java.util.Scanner;
import Maumau.Player;

public class BlackJackPlayer extends Player
{
	Scanner sc = new Scanner(System.in);
		float m_curentMoney;
	float m_betMoney;

	public BlackJackPlayer( float p_curentMoney, String p_name)
	{
		super(p_name);

		m_curentMoney = p_curentMoney;
	}


	public void setBetMoney(float p_betMoney)
	{
		this.m_betMoney = p_betMoney;
	}



	public BlackJackPlayer(String p_name)
	{
		super(p_name);
	}

	public float increaseBankValue()
	{

		System.out.println("Do you wanna increase your bank balance?");
		m_curentMoney = sc.nextFloat();
		return m_curentMoney;
	}

	public float decreaseBankValue(float p_currentMoney, float p_betMoney)
	{
		float currentMoney = p_currentMoney - p_betMoney;
		return currentMoney;
	}

	public float getBankValue()
	{
		return m_curentMoney;
	}

	public float getCurrentMoney()
	{
		return m_betMoney;
	}

	
}
