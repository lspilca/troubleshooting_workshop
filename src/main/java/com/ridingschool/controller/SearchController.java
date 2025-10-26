package com.ridingschool.controller;

import com.ridingschool.dto.SearchResponse;
import com.ridingschool.service.SearchService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/ex5")
@Validated
@ConditionalOnProperty(prefix = "exercises.ex5", name = "enabled", havingValue = "true", matchIfMissing = false)
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping("/search")
    public SearchResponse search(@RequestParam("q") @NotBlank String q,
                                 @RequestParam(name = "limit", defaultValue = "50") @Min(1) int limit) {
        return searchService.search(q, limit);
    }

    @GetMapping("/generate")
    public String generate(@RequestParam(name = "len") @Min(1) int len) {
        return searchService.generateAdversarial(len);
    }
}
