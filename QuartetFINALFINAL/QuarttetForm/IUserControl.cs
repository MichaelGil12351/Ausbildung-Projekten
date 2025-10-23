using QuartetBackend;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuarttetForm
{
	public interface IUserControl
	{
		IIOProvider SelectedIO { get; set; }
	}
}
