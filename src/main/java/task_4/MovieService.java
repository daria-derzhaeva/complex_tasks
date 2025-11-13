package task_4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MovieService<T extends Number> {
    private final Map<Movie, List<Rating<T>>> ratings = new HashMap<>();

    public synchronized void addRating(Movie movie, Rating<T> rating) {
        double val = rating.getValue().doubleValue();
        if (val < 1.0 || val > 10.0) {
            throw new IllegalArgumentException("Rating value must be between 1.0 and 10.0 ");
        }
        ratings.computeIfAbsent(movie, k -> new ArrayList<>()).add(rating);
    }

    public double getAverageRating(Movie movie) {
        List<Rating<T>> movieRatings = ratings.get(movie);
        if (movieRatings == null || movieRatings.isEmpty()) {
            throw new IllegalArgumentException("Movie not found");
        }
        return movieRatings.stream()
                .mapToDouble(r -> r.getValue().doubleValue())
                .average()
                .orElse(0.0);
    }

    public List<Movie> getSortedMoviesByRating() {
        return ratings.entrySet().stream()
                .filter(e -> !e.getValue().isEmpty())
                .sorted((e1, e2) -> Double.compare(
                        average(e2.getValue()),
                        average(e1.getValue())

                ))
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    private double average(List<Rating<T>> ratings) {
        return ratings.stream()
                .mapToDouble(r -> r.getValue().doubleValue())
                .average()
                .orElse(0.0);
    }
}

