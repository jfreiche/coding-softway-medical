package fr.juliefreiche;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Diagnostic {

    public String evaluate(int index) {
        return Arrays.stream(UniteMedicale.values())
                .filter(uniteMedicale -> uniteMedicale.matches(index))
                .map(UniteMedicale::getLabel)
                .collect(Collectors.joining(", "));

    }
}
