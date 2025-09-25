package com.example.movierec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.List;

@RestController
@CrossOrigin
public class MovieController {
    @Autowired
    private MovieService movieService;

    @GetMapping("/recommendations")
    public List<String> getMovieRecommendations(@RequestParam String industry, @RequestParam String genre) {
        return movieService.getRecommendations(industry.toLowerCase(), genre.toLowerCase());
    }
}