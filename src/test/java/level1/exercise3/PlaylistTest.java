package level1.exercise3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlaylistTest {
    private final Playlist playlist = new Playlist();

    @Test
    void getSongAtThrows() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> playlist.getSongAt(4));

    }

}
