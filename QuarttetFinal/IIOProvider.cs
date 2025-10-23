using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuarttetProyect
{
	public interface IIOProvider
	{
		/// <summary>
		/// 
		/// </summary>
		IQuartetInfoProvider QuartetInfo { get; set; } //Implementation im Quartet  
		/// <summary>
		///  Auswahl ein Enum für die Konsole
		/// </summary>
		/// <param name=">selectedEnum"></param>
		void SetGameCase(GameCasesEnum p_state);
		/// <summary>
		/// Input von Spielers für den Quarttet Spiel
		/// </summary>
		/// <returns> AnzahlDesSpielers </returns>
		int InputPlayerCount();
		/// <summary>
		/// Input von Name des Spielers
		/// </summary>
		/// <returns> nameOfPlayers </returns>
		string InputPlayerName();
		/// <summary>
		/// Auswahl der Spieleigenschaften
		/// </summary>
		/// <returns>CategoyChoice</returns>
		/// int InputWhichPlayerToAsk();

		//int InputCategoryChoice();
		///// <summary>
		///// 
		///// </summary>
		///// <returns></returns>

		string InputIdentifierChoice();
		/// <summary>
		/// Trumpf Quartett category auswaehlen
		/// </summary>
		/// <returns></returns>
		string InputValueOfCard();   // In der trumpfQuarttet schreiben


		int InputWhichPlayerToAsk();


	}
}
