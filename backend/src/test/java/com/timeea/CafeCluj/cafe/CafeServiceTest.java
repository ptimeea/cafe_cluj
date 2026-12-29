package com.timeea.CafeCluj.cafe;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Sql("/test_cafes.sql")
@Transactional
class CafeServiceTest {

    @Autowired
    private CafeService cafeService;

    @Test
    void filtersByWifi() {
        List<Cafe> result = cafeService.findCafes(true, false, null, null, null);

        assertThat(result)
                .extracting(Cafe::getName)
                .containsExactlyInAnyOrder("Quiet Cozy", "Loud Cozy", "Plain");
    }

    @Test
    void includesCafesExactlyAtMaxPrice() {
        List<Cafe> result = cafeService.findCafes(false, false, new BigDecimal("15.00"), null, null);

        assertThat(result)
                .extracting(Cafe::getName)
                .containsExactlyInAnyOrder("Quiet Cozy", "No Wifi Vintage");
    }

    @Test
    void returnsCafesWithAnySelectedTagWithoutDuplicates() {
        List<Cafe> result = cafeService.findCafes(false, false, null, null, List.of("cozy", "vintage"));

        assertThat(result)
                .extracting(Cafe::getName)
                .containsExactlyInAnyOrder("Quiet Cozy", "Loud Cozy", "No Wifi Vintage");
    }

    @Test
    void combinesAllFilters() {
        List<Cafe> result = cafeService.findCafes(
                true, true, new BigDecimal("15.00"), 4, List.of("cozy"));

        assertThat(result)
                .extracting(Cafe::getName)
                .containsExactly("Quiet Cozy");
    }
}