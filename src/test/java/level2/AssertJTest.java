package level2;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

import level1.exercise1.model.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import level1.exercise3.Playlist;
import java.util.Optional;
public class AssertJTest {


    @Test
    void comparesIntegers() {
        Integer firstNumber = 5;
        Integer secondNumber = 5;
        Integer thirdNumber = 8;
        assertThat(firstNumber).isEqualTo(secondNumber);
        assertThat(firstNumber).isNotEqualTo(thirdNumber);
    }

    @Test
    void comparesReferences() {
        Book book = new Book("Dune");
        Book sameBook = book;
        Book otherBook = new Book("Dune");
        assertThat(book).isSameAs(sameBook);
        assertThat(book).isNotSameAs(otherBook);
    }

    @Test
    void comparesArrays() {
        int[] firstArray = {1, 2, 3};
        int[] secondArray = {1, 2, 3};
        assertThat(firstArray).isEqualTo(secondArray);
    }

    @Test
    void checksMixedList() {
        Book book = new Book("Dune");
        String city = "caracas";
        Integer number = 7;
        Book missingBook = new Book("Matrix");
        List<Object> mixedList = new ArrayList<>();

        mixedList.add(book);
        mixedList.add(city);
        mixedList.add(number);

        assertThat(mixedList).containsExactly(book, city, number);
        assertThat(mixedList).containsExactlyInAnyOrder(number, book, city);
        assertThat(mixedList).containsOnlyOnce(city);
        assertThat(mixedList).doesNotContain(missingBook);
    }

    @Test
    void checksMapKey() {
        HashMap<String, String> capitals = new HashMap<>();
        capitals.put("Venezuela", "caracas");
        capitals.put("España", "Madrid");
        assertThat(capitals).containsKey("Venezuela");
    }

    @Test
    void checksArrayError() {
        Playlist playlist = new Playlist();
        assertThatThrownBy(() -> playlist.getSongAt(4)).isInstanceOf(ArrayIndexOutOfBoundsException.class);
    }

    @Test
    void checksEmptyOptional() {
        Optional<String> emptyTitle = Optional.empty();
        assertThat(emptyTitle).isEmpty();
    }


}
