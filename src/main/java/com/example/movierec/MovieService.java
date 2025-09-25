package com.example.movierec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovieService {

    @Value("${tmdb.api.key}")
    private String apiKey;

    public List<String> getRecommendations(String industry, String genre) {
        
        String genreId = getGenreId(genre);
        if (genreId == null) {
            return Collections.emptyList(); 
        }

        String url = "https://api.themoviedb.org/3/discover/movie?api_key=" + apiKey + "&with_genres=" + genreId + "&language=en-US";

        RestTemplate restTemplate = new RestTemplate();
        TmdbResponse response = restTemplate.getForObject(url, TmdbResponse.class);

        if (response != null && response.getResults() != null) {
            return response.getResults().stream()
                           .map(MovieResult::getTitle)
                           .limit(10) 
                           .collect(Collectors.toList());
        }

        return Collections.emptyList(); 
    }

    private String getGenreId(String genreName) {
        switch (genreName.toLowerCase()) {
            case "action": return "28";
            case "comedy": return "35";
            case "romance": return "10749";
            case "sci-fi": return "878";
            case "horror": return "27";
            default: return null; 
        }
    }
}