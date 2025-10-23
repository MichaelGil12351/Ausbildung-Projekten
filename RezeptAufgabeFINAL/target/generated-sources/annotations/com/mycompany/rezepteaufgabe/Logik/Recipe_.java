package com.mycompany.rezepteaufgabe.Logik;

import com.mycompany.rezepteaufgabe.Logik.Instructions;
import com.mycompany.rezepteaufgabe.Logik.ListOfIngredients;
import javax.annotation.processing.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="org.eclipse.persistence.internal.jpa.modelgen.CanonicalModelProcessor", date="2025-04-16T14:28:36", comments="EclipseLink-2.7.10.v20211216-rNA")
@StaticMetamodel(Recipe.class)
public class Recipe_ { 

    public static volatile SingularAttribute<Recipe, String> m_beschreibung;
    public static volatile ListAttribute<Recipe, Instructions> instructions;
    public static volatile SingularAttribute<Recipe, String> m_titel;
    public static volatile SingularAttribute<Recipe, String> imagePath;
    public static volatile SingularAttribute<Recipe, Integer> m_portionen;
    public static volatile SingularAttribute<Recipe, ListOfIngredients> listOfIngredients;
    public static volatile SingularAttribute<Recipe, Integer> rating;
    public static volatile SingularAttribute<Recipe, Long> id;
    public static volatile SingularAttribute<Recipe, Integer> menge;

}