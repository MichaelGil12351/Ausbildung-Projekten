package com.mycompany.rezepteaufgabe.Logik;

import com.mycompany.rezepteaufgabe.Logik.Ingredient;
import javax.annotation.processing.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="org.eclipse.persistence.internal.jpa.modelgen.CanonicalModelProcessor", date="2025-03-14T15:05:40", comments="EclipseLink-2.7.10.v20211216-rNA")
@StaticMetamodel(ListOfIngredients.class)
public class ListOfIngredients_ { 

    public static volatile ListAttribute<ListOfIngredients, Ingredient> m_ingredientsList;
    public static volatile SingularAttribute<ListOfIngredients, String> m_titel;
    public static volatile SingularAttribute<ListOfIngredients, Long> id;

}