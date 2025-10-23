using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuarttetProyect
{
	public class CategoryValues
	{
		public string Name { get; private set; }
		public int Value { get; private set; }
		public bool GreaterIsBetter { get; private set; }

		public CategoryValues(string p_name, int p_value, bool p_greaterIsBetter)
		{
			if (p_name is null)
				throw new ArgumentNullException("name");
			Name = p_name;
			Value = p_value;
			GreaterIsBetter = p_greaterIsBetter;
		}

		public override string ToString()
		{
			return Name + ": " + Value;
		}
	}
}
