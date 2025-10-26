package com.ridingschool.controller;

import com.ridingschool.dto.LessonDto;
import com.ridingschool.dto.PageResult;
import com.ridingschool.service.LessonQueryService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/ex2")
@Validated
@ConditionalOnProperty(prefix = "exercises.ex2", name = "enabled", havingValue = "true")
public class LessonQueryController {

    private final LessonQueryService lessonQueryService;

    public LessonQueryController(LessonQueryService lessonQueryService) {
        this.lessonQueryService = lessonQueryService;
    }

    @GetMapping("/lessons")
    public PageResult list(@RequestParam(defaultValue = "false") boolean includeBookings,
                           @RequestParam @NotNull @Min(0) Integer page,
                           @RequestParam @NotNull @Min(1) Integer size) {

        Page<LessonDto> result = lessonQueryService.listLessons(includeBookings, PageRequest.of(page, size));
        return new PageResult(result.getContent(), result.getNumber(), result.getSize(), result.getTotalElements());
    }


}
