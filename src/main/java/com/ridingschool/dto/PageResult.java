package com.ridingschool.dto;

import java.util.List;

public record PageResult(List<LessonDto> content, int page, int size, long total) {}
