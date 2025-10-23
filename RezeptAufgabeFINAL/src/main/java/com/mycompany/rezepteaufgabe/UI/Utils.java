package com.mycompany.rezepteaufgabe.UI;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Utils
{

	public static List<JLabel> getAllLabels(Container container)
	{
		List<JLabel> labels = new ArrayList<>();

		for (Component comp : container.getComponents())
		{
			if (comp instanceof JLabel)
			{
				labels.add((JLabel)comp);
			}
			else if (comp instanceof Container)
			{
				labels.addAll(getAllLabels((Container)comp));
			}
		}

		return labels;
	}

	public static List<JButton> getAllButtons(Container container)
	{
		List<JButton> buttons = new ArrayList<>();

		for (Component comp : container.getComponents())
		{
			if (comp instanceof JButton)
			{
				buttons.add((JButton)comp);
			}
			else if (comp instanceof Container)
			{
				buttons.addAll(getAllButtons((Container)comp)); 
			}
		}

		return buttons;
	}

	public static List<JTable> getAllTables(Container container)
	{
		List<JTable> tables = new ArrayList<>();

		for (Component comp : container.getComponents())
		{
			if (comp instanceof JTable)
			{
				tables.add((JTable)comp);
			}
			else if (comp instanceof Container)
			{
				tables.addAll(getAllTables((Container)comp)); // Recurse
			}
		}

		return tables;
	}
}
