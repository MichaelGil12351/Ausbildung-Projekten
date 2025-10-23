package com.mycompany.rezepteaufgabe.UI;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class StyleUtils
{

	public static void setInfoButtonStyle(JButton p_button)
	{
		p_button.setBackground(new Color(23, 162, 184));
		p_button.setForeground(Color.WHITE);
		p_button.setOpaque(true);
		p_button.setBorderPainted(false);
		p_button.setFont(new Font("Dubai", Font.ITALIC, 14));
	}

	public static void setInfoTableStyle(JTable p_table)
	{
		p_table.setFont(new Font("Dubai", Font.ITALIC, 14));
		JTableHeader header = p_table.getTableHeader();
		header.setFont(new Font("Segoe UI", Font.BOLD, 15));
		header.setBackground(new Color(23, 162, 184));
		header.setForeground(Color.WHITE);
	}

	public static void setInfoLabelStyle(JLabel p_label)
	{
		p_label.setFont(new Font("Dubai", Font.ITALIC, 14));
		p_label.setForeground(new Color(23, 162, 184));
	}

	public static void setInfoButtonStyle(List<JButton> buttons)
	{
		for (JButton button : buttons)
		{
			setInfoButtonStyle(button);
		}
	}

	public static void setInfoTableStyle(List<JTable> tables)
	{
		for (JTable table : tables)
		{
			setInfoTableStyle(table);
		}
	}

	public static void setInfoLabelStyle(List<JLabel> labels)
	{
		for (JLabel label : labels)
		{
			setInfoLabelStyle(label);
		}
	}
}
