using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuartetBackend
{
	public interface IIOProvider
	{	///<summary>
		///Information von quarttet zum Provider übergeben
		///</summary>
		IQuartetInfo QuartetInfo { get; set; }
		/// <summary>
		/// Zeigt, welches Spieler die Round gewonnen hat
		/// </summary>
		void WinTheRound();
		/// <summary>
		/// Zeigt, welches Problem bei der Auswahl eines Spielers auftreten kann.
		/// </summary>
		void ErrorCurrentPlayerAsking();
		/// <summary>
		/// Zeig, welches Spieler die Round verloren hat
		/// </summary>
		void LoseTheRound();
		/// <summary>
		/// Input von Spielers für den Quarttet Spiel
		/// </summary>
		/// <returns> AnzahlDesSpielers </returns>
		int InputPlayerCount();
		/// <summary>
		/// Input von Name des Spielers
		/// </summary>
		/// <returns> nameOfPlayers </returns>
		string InputPlayerName(int playerIdx);
		/// <summary>
		/// Auswahl der Spieleigenschaften
		/// </summary>
		/// <returns>CategoyChoice</returns>
		string InputIdentifierChoice();
		/// <summary>
		/// Trumpf Quartett category auswaehlen
		/// </summary>
		/// <returns></returns>
		string InputValueOfCard();
		/// <summary>
		/// Auswahl index eines Spielers
		/// </summary>
		/// <returns>playerIdx</returns>
		int InputWhichPlayerToAsk();
		/// <summary>
		/// Zeig die Liste die als parameter eingeben muss
		/// </summary>
		/// <param name="p_playerList"></param>
		void ShowPlayerList(List<Player> p_playerList);
		/// <summary>
		/// Show die Handcard des Spielers
		/// </summary>
		/// <param name="p_player"></param>
		void ShowHandPlayer(Player p_player);
		/// <summary>
		/// Erhält den vom Spieler gewünschten Wert
		/// </summary>
		/// <param name="p_player"></param>
		/// <returns>Identifier</returns>
		string SelectedSelectedIdentifier(Player p_player);
		/// <summary>
		/// Show ob der Spieler Quartet hat (4 Karten mit dem selben Identifier)
		/// </summary>
		void IsQuarttet();
		/// <summary>
		/// Error wenn man String schreibt statt ein Integer
		/// </summary>
		void ErrorLetterWhenNumber();
		/// <summary>
		/// Auswahl die verschidenen Varianten meines Spiels
		/// </summary>
		/// <param name="p_state"></param>		

		void SetGameState(GameCases p_state);
		/// <summary>
		/// Show wie viele Karten die Spieler haben
		/// </summary>
		/// <param name="playerList"></param>
		void InputHandCardsPlayerCount(List<Player> playerList);


		
	}
}
