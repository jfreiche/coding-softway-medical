package fr.juliefreiche;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class DiagnosticTest {

    private final Diagnostic diagnostic = new Diagnostic();

    @Test
    void index_33_should_return_cardiologie() {
        assertThat(diagnostic.evaluate(33)).isEqualTo("Cardiologie");
    }

    @Test
    void index_55_should_return_traumatologie() {
        assertThat(diagnostic.evaluate(55)).isEqualTo("Traumatologie");
    }

    @Test
    void index_15_should_return_cardiologie_traumatologie() {
        assertThat(diagnostic.evaluate(15)).isEqualTo("Cardiologie, Traumatologie");
    }

    @Test
    //No constraint for 0 so it is multiple of 3 and 5
    void index_0_should_return_all_unites_medicales() {
        assertThat(diagnostic.evaluate(0)).isEqualTo("Cardiologie, Traumatologie");
    }

    @Test
    //No constraint for negative number so -3 it is multiple of 3
    void index_minus_3_should_return_cardiologie() {
        assertThat(diagnostic.evaluate(-3)).isEqualTo("Cardiologie");

    }

    @Test
    void index_1_should_return_empty() {
        assertThat(diagnostic.evaluate(1)).isEqualTo("");
    }


}
