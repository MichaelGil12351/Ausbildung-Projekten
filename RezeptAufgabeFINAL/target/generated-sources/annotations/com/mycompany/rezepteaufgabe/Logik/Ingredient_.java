package com.mycompany.rezepteaufgabe.Logik;

import com.mycompany.rezepteaufgabe.Logik.ListOfIngredients;
import javax.annotation.processing.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="org.eclipse.persistence.internal.jpa.modelgen.CanonicalModelProcessor", date="2025-04-16T14:28:36", comments="EclipseLink-2.7.10.v20211216-rNA")
@StaticMetamodel(Ingredient.class)
public class Ingredient_ { 

    public static volatile SingularAttribute<Ingredient, ListOfIngredients> m_allIngredientsWithTheList;
    public static volatile SingularAttribute<Ingredient, Integer> m_menge;
    public static volatile SingularAttribute<Ingredient, String> m_name;
    public static volatile SingularAttribute<Ingredient, String> m_einheit;
    public static volatile SingularAttribute<Ingredient, Long> id;

}