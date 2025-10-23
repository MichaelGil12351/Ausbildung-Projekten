
package com.mycompany.rezepteaufgabe.Persistence.Instructions;

import com.mycompany.rezepteaufgabe.Persistence.Instructions.InstructionsDAO;
import com.mycompany.rezepteaufgabe.Persistence.Generic.GenericDAOImpl;
import com.mycompany.rezepteaufgabe.Logik.Instructions;


public class InstructionsDAOImpl extends GenericDAOImpl<Instructions> implements InstructionsDAO
{
	public InstructionsDAOImpl(){
		super(Instructions.class);
	}
}
