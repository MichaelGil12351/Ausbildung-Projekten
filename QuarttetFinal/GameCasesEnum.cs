using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuarttetProyect
{


	/// <summary>
	/// Spielvarianten
	/// </summary>
	public enum Variant
	{
		/// <summary>
		/// Die Trumpf Variante
		/// </summary>
		Trumpf,
		/// <summary>
		/// Die klassiche Variante
		/// </summary>
		Classic,
	}
	public enum GameCasesEnum
	{
		/// <summary>
		/// Start the Game
		/// </summary>
		Home,
		/// <summary>
		/// 
		/// </summary>
		InitPlayer,

		WelcomeTrumpf,

		WelcomeClassic,

		EingabeError,

		InputError,

		PlayerToAsk,

		PlayerListPrint,

		AskedPlayer,

		CurrentPlayer,

		WinTheGame,

		Draw,

		ShowCards,

		Quarttet,

		PrintHandCards,

		PlayerWonTheRound,

		PlayerLoseTheRound,

		ShowFirstCard,

		InputSelectQuarttet,

	}
}
