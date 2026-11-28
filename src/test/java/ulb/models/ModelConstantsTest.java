package ulb.models;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ModelConstantsTest {

    @Test
    void constructorShouldThrowExceptionWhenCalled() {
        assertThrows(InvocationTargetException.class, () -> {
            Constructor<ModelConstants> constructor = ModelConstants.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        });
    }
}
