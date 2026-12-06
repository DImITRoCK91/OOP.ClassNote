package ZabGU;
// Ипользуется JUnit 5

import static org.junit.jupiter.api.Assertions.*; // Подключаем все методы проверок
import org.junit.jupiter.api.*; // Подключаем все аннотации (мы используем @Test)

// Запускает все проверки
public class NoteTest {
    // Константа допустимой погрешности
    private static final double EPS = 1e-9;

    @Test // аннотация, которая помечает, что метод тестовый
    public void defaultConstructorC4(){ // тестируем конструктор по умолчанию
        Note n = new Note();
        // assertEquals - метод проверки из JUnit, если два значения не равны, то выдаст ошибку теста
        assertEquals(new Note(60, 4, 80), n);
        assertEquals("C4", n.getName());
    }

    @Test
    public void constructorFields(){ // тестируем поля конструктора
        Note n = new Note(61, 8, 55);
        assertEquals(61, n.getPitch());
        assertEquals(8, n.getDurationDen());
        assertEquals(55, n.getVelocity());
    }

    @Test
    public void testSetPitch(){ // тестируем сеттер высоты ноты
        Note n = new Note();
        n.setPitch(0);
        assertEquals(0, n.getPitch());
        n.setPitch(127);
        assertEquals(127, n.getPitch());

        // assertEquals - метод проверки из JUnit, проверяет, что выполнение кода бросает ожидаемое исключение
        assertThrows(IllegalArgumentException.class, () -> n.setPitch(-1));
        assertThrows(IllegalArgumentException.class, () -> n.setPitch(128));
    }

    @Test
    public void testDurationDen(){ // тестируем сеттер длительности ноты
        Note n = new Note();
        n.setDurationDen(16);
        ///  Пример неудачного теста
        assertEquals(16, n.getPitch());

        assertThrows(IllegalArgumentException.class, () -> n.setDurationDen(0));
        assertThrows(IllegalArgumentException.class, () -> n.setDurationDen(-2));
    }

    @Test
    public void testVelocity(){ // тестируем сеттер громкости ноты
        Note n = new Note();
        n.setVelocity(0);
        assertEquals(0, n.getVelocity());
        n.setVelocity(127);
        assertEquals(127, n.getVelocity());

        assertThrows(IllegalArgumentException.class, () -> n.setVelocity(-1));
        assertThrows(IllegalArgumentException.class, () -> n.setVelocity(128));
    }

    @Test
    public void testFrequency(){ // тестируем частоту
        Note a4 = new Note(69, 4, 80);
        assertEquals(440.0, a4.frequency(), EPS);

        Note a5 = new Note(81, 4, 80);
        assertEquals(880.0, a5.frequency(), EPS);
    }

    @Test
    public void testIntervalAndTranspose(){ // тестируем методы интервала и методы транспонирования
    Note c4 = new Note(60, 4, 80);
    Note g4 = new Note(67, 4, 80);

    assertEquals(7, c4.intervalTo(g4));
    assertEquals(-7, g4.intervalTo(c4));
    assertThrows(NullPointerException.class, () -> c4.intervalTo(null));

    assertEquals(g4, c4.add(7));
    assertEquals(c4, g4.subtract(7));
    assertThrows(IllegalArgumentException.class, () -> new Note(125, 4, 80).add(5));
    assertThrows(IllegalArgumentException.class, () -> new Note(2, 4, 80).subtract(5));
    }

    @Test
    public void testEqualsAndToString(){ // тестируем методы сравнения и метод toString
        Note n1 = new Note(61, 4, 80);
        Note n2 = new Note(61, 4, 80);

        assertEquals(n1, n1);
        assertEquals(n1, n2);
        // assertNotEquals - обратный метод assertEquals из JUnit, если два значения равны, то выдаст ошибку теста
        assertNotEquals(n1, new Note(62, 4, 80));
        assertNotEquals(n1, new Note(61, 8, 80));
        assertNotEquals(n1, new Note(61, 4, 90));
        assertNotEquals(n1, null);
        assertNotEquals(n1, "C#4");

        assertEquals("C#4 (1/4, vel 80)", n1.toString());
    }

    @Test
    public void testSerializeAndDeserialize() { // тестируем методы для работы с файлами
        Note n = new Note(60, 4, 80);
        assertEquals("60;4;80", n.serialize());
        assertEquals(n, Note.deserialize(" 60 ; 4 ; 80 "));

        assertThrows(NullPointerException.class, () -> Note.deserialize(null));
        assertThrows(IllegalArgumentException.class, () -> Note.deserialize("60;4"));
        assertThrows(IllegalArgumentException.class, () -> Note.deserialize("60;abc;80"));
        assertThrows(IllegalArgumentException.class, () -> Note.deserialize("200;4;80"));
    }
}
