using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuartetBackend
{
	public interface IQuartetInfo
	{
		/// <summary>
		/// Player List von Quartet Backend zum InfoProvider
		/// </summary>
		/// <returns></returns>
		List<Player> GetPlayerList();
		/// <summary>
		/// Get Current Player
		/// </summary>
		/// <returns></returns>
		Player GetCurrentPlayer();
		/// <summary>
		/// Get List ohne den Current Player
		/// </summary>
		/// <returns></returns>
		List<Player> GetPlayersWithOutCurrentPlayer();

	}
}
