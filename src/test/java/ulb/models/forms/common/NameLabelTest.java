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
        assertEquals("Your exercises", NameLabel.EXERCISE.getName());
        assertEquals("Your programs", NameLabel.PROGRAM.getName());
    }
}
