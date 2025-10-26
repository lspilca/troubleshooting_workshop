package com.ridingschool.service;

import com.ridingschool.domain.Lesson;
import com.ridingschool.dto.SearchResponse;
import com.ridingschool.dto.SearchResultItem;
import com.ridingschool.repository.LessonRepository;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

@Service
@ConditionalOnProperty(prefix = "exercises.ex5", name = "enabled", havingValue = "true", matchIfMissing = false)
public class SearchService {

    private static final Pattern INPUT_SANITIZER = Pattern.compile("(a+)+$");

    private final LessonRepository lessonRepository;

    public SearchService(LessonRepository lessonRepository) {
        this.lessonRepository = lessonRepository;
    }

    public SearchResponse search(String q, int limit) {
        long t0 = System.nanoTime();

        if (q != null && !q.isBlank()) {
            INPUT_SANITIZER.matcher(q).find();
        }

        List<Lesson> hits = lessonRepository.findTop50ByTitleContainingIgnoreCase(q == null ? "" : q);
        var items = hits.stream()
                .limit(Math.max(1, Math.min(50, limit)))
                .map(l -> new SearchResultItem(l.getId(), l.getTitle(), l.getStartTime()))
                .toList();

        long took = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - t0);
        return new SearchResponse(q, items.size(), items, took, "EX5: regex problematic rulat înainte de query (BUG didactic)");
    }

    public String generateAdversarial(int len) {
        if (len < 1 || len > 200_000) throw new IllegalArgumentException("len out of range (1..200000)");
        return "a".repeat(len) + "!";
    }
}
