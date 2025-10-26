package com.ridingschool.service;

import com.ridingschool.domain.Lesson;
import com.ridingschool.dto.LessonDto;
import com.ridingschool.repository.LessonRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class LessonQueryService {

    private final LessonRepository lessonRepository;

    public LessonQueryService(LessonRepository lessonRepository) {
        this.lessonRepository = lessonRepository;
    }

    public Page<LessonDto> listLessons(boolean includeBookings, Pageable pageable) {
        Page<Lesson> page = lessonRepository.findAll(pageable); // always plain findAll
        return page.map(lesson -> new LessonDto(
                lesson.getId(),
                lesson.getTitle(),
                lesson.getStartTime(),
                lesson.getDurationMin(),
                lesson.getInstructor() != null ? lesson.getInstructor().getId() : null,
                includeBookings ? (
                        lesson.getBookings() != null ? lesson.getBookings().size() : 0
                ) : null
        ));
    }
}
