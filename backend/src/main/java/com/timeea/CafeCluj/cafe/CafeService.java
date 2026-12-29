package com.timeea.CafeCluj.cafe;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CafeService {

    private final CafeRepository cafeRepository;

    public CafeService(CafeRepository cafeRepository) {
        this.cafeRepository = cafeRepository;
    }

    public List<Cafe> findCafes(boolean wifi, boolean sockets, BigDecimal maxPrice, Integer minQuietness, List<String> tags) {
        Specification<Cafe> spec = Specification.unrestricted();

        if (wifi) {
            spec = spec.and((root, query, cb) -> cb.isTrue(root.get("hasWifi")));
        }
        if (sockets) {
            spec = spec.and((root, query, cb) -> cb.isTrue(root.get("hasSockets")));
        }
        if (maxPrice != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("lattePrice"), maxPrice));
        }
        if (minQuietness != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("quietness"), minQuietness));
        }
        if (tags != null && !tags.isEmpty()) {
            spec = spec.and((root, query, cb) -> {
                query.distinct(true);
                return root.join("tags").get("name").in(tags);
            });
        }

        return cafeRepository.findAll(spec);
    }

    public Cafe findCafe(Long id) {
        return cafeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cafe not found"));
    }


}