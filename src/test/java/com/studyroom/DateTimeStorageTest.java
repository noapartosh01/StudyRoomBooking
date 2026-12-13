
package com.studyroom;

import com.studyroom.storage.DataStorage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DateTimeStorageTest {

    @TempDir
    Path tempDir;

    public record TimeSlot(
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime) {
    }

    @Test
    void testSaveAndLoadDateTime() throws Exception {

        DataStorage storage = new DataStorage();

        String filePath = tempDir
                .resolve("timeslots.json").toString();

        TimeSlot original = new TimeSlot(
                LocalDate.of(2027, 1, 10),
                LocalTime.of(10, 0),
                LocalTime.of(12, 0)
        );

        storage.save(filePath, List.of(original));

        List<TimeSlot> loaded =
                storage.load(filePath, TimeSlot.class);

        assertEquals(1, loaded.size());
        assertEquals(original, loaded.get(0));
    }
}
