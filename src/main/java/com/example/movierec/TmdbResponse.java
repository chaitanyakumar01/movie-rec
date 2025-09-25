package com.example.movierec;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TmdbResponse {
    private List<MovieResult> results;

    // Getters and Setters
    public List<MovieResult> getResults() { return results; }
    public void setResults(List<MovieResult> results) { this.results = results; }
}