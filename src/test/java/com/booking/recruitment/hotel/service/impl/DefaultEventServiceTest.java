package com.booking.recruitment.hotel.service.impl;

import com.booking.recruitment.hotel.model.Event;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

class DefaultEventServiceTest {

    private DefaultEventService eventService;

    @BeforeEach
    void setUp() {
        eventService = new DefaultEventService();
    }

    @Test
    @DisplayName("Calculate max streak with empty list returns 0")
    void calculateMaxStreak_emptyList() {
        List<LocalDate> dates = new ArrayList<>();
        int streak = eventService.calculateMaxStreak(dates);
        assertThat(streak, equalTo(0));
    }

    @Test
    @DisplayName("Calculate max streak with single date returns 1")
    void calculateMaxStreak_singleDate() {
        List<LocalDate> dates = Arrays.asList(LocalDate.of(2024, 1, 1));
        int streak = eventService.calculateMaxStreak(dates);
        assertThat(streak, equalTo(1));
    }

    @Test
    @DisplayName("Calculate max streak with consecutive dates")
    void calculateMaxStreak_consecutiveDates() {
        List<LocalDate> dates = Arrays.asList(
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 1, 2),
                LocalDate.of(2024, 1, 3),
                LocalDate.of(2024, 1, 4),
                LocalDate.of(2024, 1, 5)
        );
        int streak = eventService.calculateMaxStreak(dates);
        assertThat(streak, equalTo(5));
    }

    @Test
    @DisplayName("Calculate max streak with non-consecutive dates")
    void calculateMaxStreak_nonConsecutiveDates() {
        List<LocalDate> dates = Arrays.asList(
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 1, 2),
                LocalDate.of(2024, 1, 5),
                LocalDate.of(2024, 1, 6)
        );
        int streak = eventService.calculateMaxStreak(dates);
        assertThat(streak, equalTo(2));
    }

    @Test
    @DisplayName("Calculate max streak with multiple streaks returns the longest")
    void calculateMaxStreak_multipleStreaks() {
        List<LocalDate> dates = Arrays.asList(
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 1, 2),
                LocalDate.of(2024, 1, 5),
                LocalDate.of(2024, 1, 6),
                LocalDate.of(2024, 1, 7),
                LocalDate.of(2024, 1, 8)
        );
        int streak = eventService.calculateMaxStreak(dates);
        assertThat(streak, equalTo(4));
    }

    @Test
    @DisplayName("Calculate max streak with duplicate dates")
    void calculateMaxStreak_duplicateDates() {
        List<LocalDate> dates = Arrays.asList(
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 1, 2),
                LocalDate.of(2024, 1, 3)
        );
        int streak = eventService.calculateMaxStreak(dates);
        assertThat(streak, equalTo(3));
    }

    @Test
    @DisplayName("Calculate max streak with unsorted dates")
    void calculateMaxStreak_unsortedDates() {
        List<LocalDate> dates = Arrays.asList(
                LocalDate.of(2024, 1, 5),
                LocalDate.of(2024, 1, 2),
                LocalDate.of(2024, 1, 3),
                LocalDate.of(2024, 1, 4),
                LocalDate.of(2024, 1, 1)
        );
        int streak = eventService.calculateMaxStreak(dates);
        assertThat(streak, equalTo(5));
    }

    @Test
    @DisplayName("Find top users by streak - single user")
    void findTopUsersByStreak_singleUser() {
        List<Event> events = Arrays.asList(
                Event.builder().setUserId("user1").setDate(LocalDate.of(2024, 1, 1)).build(),
                Event.builder().setUserId("user1").setDate(LocalDate.of(2024, 1, 2)).build(),
                Event.builder().setUserId("user1").setDate(LocalDate.of(2024, 1, 3)).build()
        );
        List<String> topUsers = eventService.findTopUsersByStreak(events);
        assertThat(topUsers.size(), equalTo(1));
        assertThat(topUsers.get(0), equalTo("user1"));
    }

    @Test
    @DisplayName("Find top users by streak - multiple users sorted by streak")
    void findTopUsersByStreak_multipleUsers() {
        List<Event> events = Arrays.asList(
                // user1 has streak of 3
                Event.builder().setUserId("user1").setDate(LocalDate.of(2024, 1, 1)).build(),
                Event.builder().setUserId("user1").setDate(LocalDate.of(2024, 1, 2)).build(),
                Event.builder().setUserId("user1").setDate(LocalDate.of(2024, 1, 3)).build(),
                // user2 has streak of 5
                Event.builder().setUserId("user2").setDate(LocalDate.of(2024, 1, 1)).build(),
                Event.builder().setUserId("user2").setDate(LocalDate.of(2024, 1, 2)).build(),
                Event.builder().setUserId("user2").setDate(LocalDate.of(2024, 1, 3)).build(),
                Event.builder().setUserId("user2").setDate(LocalDate.of(2024, 1, 4)).build(),
                Event.builder().setUserId("user2").setDate(LocalDate.of(2024, 1, 5)).build(),
                // user3 has streak of 2
                Event.builder().setUserId("user3").setDate(LocalDate.of(2024, 1, 1)).build(),
                Event.builder().setUserId("user3").setDate(LocalDate.of(2024, 1, 2)).build()
        );
        List<String> topUsers = eventService.findTopUsersByStreak(events);
        assertThat(topUsers.size(), equalTo(3));
        assertThat(topUsers.get(0), equalTo("user2")); // Highest streak
        assertThat(topUsers.get(1), equalTo("user1"));
        assertThat(topUsers.get(2), equalTo("user3")); // Lowest streak
    }
}

