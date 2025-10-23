using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuarttetProyect
{
	public interface IQuarttet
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
		///Zeig die karte jeder Spieler und die Aktionen die denen machen können bis keine karta mehr hat
		/// </summary>
		void Round();
		/// <summary>
		/// Erstellung des Spilers
		/// </summary>
		void InitPlayer();
		/// <summary>
		/// Willkommen text, PreparationGame und StartGame Methoden hinzugefügt
		/// </summary>
		void Play();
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
		void AskForCard();
	}
}
