using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace QuartetBackend
{
	

		public struct ListOfValues
		{
			public List<int> CategoryValueList;
			public bool GreaterIsBetter;
		}
		public class TrumpfDictionary : Dictionary<string, ListOfValues>
		{
			public void Add(string p_key, List<int> p_value, bool p_greaterIsBetter)
			{
				ListOfValues categoryValueList;
				categoryValueList.CategoryValueList = p_value;
				categoryValueList.GreaterIsBetter = p_greaterIsBetter;
				Add(p_key, categoryValueList);
			}
		}
	}

