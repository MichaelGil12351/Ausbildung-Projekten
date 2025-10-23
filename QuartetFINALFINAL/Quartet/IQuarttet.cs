using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuartetBackend
{
	public interface IQuarttet : IQuartetInfo
	{
		/// <summary>
		/// Hier werden die Spieler erstellt und die Karten an jeden Spieler verteilt.
		/// </summary>
		void PreparationOfGame();
		/// <summary>
		///  Hier fäng die Runde an je nach dem bis dem Emde des Spiels
		/// </summary>
		void StartGame();
		/// <summary>
		///Zeig die karte jeder Spieler und die Aktionen die denen machen können bis eine keine Karte mehr hat
		/// </summary>
		void Round();
		/// <summary>
		/// Willkommen text und PreparationGame 
		void PrePlay();
		/// <summary>
		/// Zeig der Spiler der gewonnen hat
		/// </summary>
		/// <returns>tmp_Player</returns>
		Player GetWinner();
		/// <summary>
		///Auswahl ein Spiler
		/// </summary>
		/// <returns>m_askedPlayer</returns>
		Player SelectPlayer();
		/// <summary>
		/// Ein Spiler fragt um eine Karte
		/// </summary>
		void AskForCard(Player p_player);
		/// <summary>
		/// Hier fängt das Spiel
		/// </summary>
		void Play();
		/// <summary>
		/// Fängt Spiel beim Windows Form, der Unterschied zwischen Form und Console ist, 
		/// dass hier die Round nicht immer wiederholen wird.
		/// </summary>
		void StarGameForm();
	}
}
