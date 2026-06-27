package fr.juliefreiche;

import java.util.function.IntPredicate;

public enum UniteMedicale {
    CARDIOLOGIE("Cardiologie", index -> index % 3 == 0),
    TRAUMATOLOGIE("Traumatologie",index -> index % 5 == 0);

    private final String label;
    private final IntPredicate criteria;

    UniteMedicale(String label, IntPredicate criteria) {
        this.label = label;
        this.criteria = criteria;
    }

    boolean matches(int index) {
        return criteria.test(index);
    }

    String getLabel() {
        return label;
    }
}
