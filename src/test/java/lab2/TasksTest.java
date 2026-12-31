package lab2;

import java.math.BigInteger;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class TasksTest {
    @ParameterizedTest
    @CsvSource({"2,5,32", "-2,3,-8", "-2,4,16", "0,3,0", "5,1,5", "0.5,3,0.125"})
    void pow(double x, int n, double expected) {
        assertEquals(expected, Tasks.pow(x, n), 1e-10);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -8})
    void invalidExponent(int n) {
        assertThrows(IllegalArgumentException.class, () -> Tasks.pow(2, n));
    }

    @ParameterizedTest
    @CsvSource({"48,18,6", "18,48,6", "7,13,1", "8,8,8", "0,5,5", "5,0,5", "0,0,0", "9223372036854775807,1,1"})
    void gcd(long a, long b, long expected) {
        assertEquals(expected, Tasks.gcd(a, b));
    }

    @ParameterizedTest
    @CsvSource({"-1,2", "2,-1"})
    void invalidGcd(long a, long b) {
        assertThrows(IllegalArgumentException.class, () -> Tasks.gcd(a, b));
    }

    @ParameterizedTest
    @CsvSource({"0,0", "5,5", "999,9", "1234,1", "4321,1", "8501,0", "9223372036854775807,0"})
    void minDigit(long x, int expected) {
        assertEquals(expected, Tasks.minDigit(x));
    }

    @Test
    void invalidDigit() {
        assertThrows(IllegalArgumentException.class, () -> Tasks.minDigit(-1));
    }

    @ParameterizedTest
    @CsvSource({
        "0,0", "1,1", "2,1", "10,55", "50,12586269025",
        "100,354224848179261915075",
        "1000,43466557686937456435688527675040625802564660517371780402481729089536555417949051890403879840079255169295922593080322634775209689623239873322471161642996440906533187938298969649928516003704476137795166849228875"
    })
    void fibb(int n, String expected) {
        assertEquals(new BigInteger(expected), Tasks.fibb(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 1001})
    void invalidFibonacci(int n) {
        assertThrows(IllegalArgumentException.class, () -> Tasks.fibb(n));
    }

    @ParameterizedTest
    @CsvSource({
        "0,было найдено,записей", "1,была найдена,запись",
        "2,было найдено,записи", "3,было найдено,записи",
        "4,было найдено,записи", "5,было найдено,записей",
        "9,было найдено,записей", "10,было найдено,записей",
        "11,было найдено,записей", "12,было найдено,записей",
        "13,было найдено,записей", "14,было найдено,записей",
        "15,было найдено,записей", "20,было найдено,записей",
        "21,была найдена,запись", "22,было найдено,записи",
        "24,было найдено,записи", "25,было найдено,записей",
        "100,было найдено,записей", "101,была найдена,запись",
        "111,было найдено,записей", "114,было найдено,записей",
        "1002,было найдено,записи"
    })
    void pluralizeRecords(long n, String verb, String noun) {
        assertEquals("В результате выполнения запроса " + verb + " " + n + " " + noun,
                Tasks.pluralizeRecords(n));
    }

    @Test
    void invalidPluralization() {
        assertThrows(IllegalArgumentException.class, () -> Tasks.pluralizeRecords(-1));
    }

    private static Map<String, Object> item(Object value) {
        return Map.of("key", value);
    }

    static Stream<Arguments> arrays() {
        Map<String, Object> first = Map.of("key", 2, "id", "first");
        Map<String, Object> second = Map.of("key", 2, "id", "second");
        return Stream.of(
                Arguments.of(List.of(), List.of()),
                Arguments.of(List.of(item(1)), List.of(item(1))),
                Arguments.of(List.of(item(1), item(2)), List.of(item(1), item(2))),
                Arguments.of(List.of(item(3), item(2), item(1)), List.of(item(1), item(2), item(3))),
                Arguments.of(List.of(item(10), item(-1), item(2.5)), List.of(item(-1), item(2.5), item(10))),
                Arguments.of(List.of(item("б"), item("аб"), item("а")), List.of(item("а"), item("аб"), item("б"))),
                Arguments.of(List.of(first, item(1), second), List.of(item(1), first, second)),
                Arguments.of(List.of(item("a"), item(1)), List.of(item(1), item("a"))),
                Arguments.of(List.of(item(Long.MAX_VALUE), item(Long.MAX_VALUE - 1)), List.of(item(Long.MAX_VALUE - 1), item(Long.MAX_VALUE)))
        );
    }

    @ParameterizedTest
    @MethodSource("arrays")
    void getSortedArray(List<Map<String, Object>> input, List<Map<String, Object>> expected) {
        List<Map<String, Object>> original = List.copyOf(input);
        assertEquals(expected, Tasks.getSortedArray(input, "key"));
        assertEquals(original, input);
    }

    @ParameterizedTest
    @CsvSource({
        "абв,1,encode,бвг", "яЯ,1,encode,аА", "аА,-1,encode,яЯ",
        "еёЕЁ,1,encode,ёжЁЖ", "бвг,1,decode,абв",
        "Привет!,0,encode,Привет!", "Привет!,33,encode,Привет!",
        "аЯ,34,encode,бА", "аЯ,-34,encode,яЮ",
        "'Hello, 123!',7,encode,'Hello, 123!'",
        "эзтыхз фзъзъз,8,decode,хакуна матата",
        "'',8,encode,''"
    })
    void cesar(String str, int shift, String action, String expected) {
        assertEquals(expected, Tasks.cesar(str, shift, action));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, -1, 32, 33, 99, -99, Integer.MIN_VALUE, Integer.MAX_VALUE})
    void cesarRoundTrip(int shift) {
        String str = "Съешь ещё этих мягких французских булок, да выпей чаю! 123";
        assertEquals(str, Tasks.cesar(Tasks.cesar(str, shift, "encode"), shift, "decode"));
    }

    @Test
    void invalidAction() {
        assertThrows(IllegalArgumentException.class, () -> Tasks.cesar("а", 2, "other"));
    }

    @ParameterizedTest
    @CsvSource({"-7,false", "0,false", "1,false", "2,true", "3,true", "4,false", "5,true",
                "9,false", "17,true", "25,false", "49,false", "97,true", "100,false",
                "2147483647,true"})
    void isPrime(int n, boolean expected) {
        assertEquals(expected, Tasks.isPrime(n));
    }
}
