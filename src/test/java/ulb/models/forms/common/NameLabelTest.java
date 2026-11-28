package ulb.models.forms.common;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NameLabelTest {
    @Test
    void nameLabelIdReturnsCorrectId() {
        assertEquals("exercises", NameLabel.EXERCISE.getId());
        assertEquals("programs", NameLabel.PROGRAM.getId());
    }

    @Test
    void nameLabelNameReturnsCorrectName() {
        assertEquals("Vos exercices", NameLabel.EXERCISE.getName());
        assertEquals("Vos programmes", NameLabel.PROGRAM.getName());
    }
}
