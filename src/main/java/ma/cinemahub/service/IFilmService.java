package ma.cinemahub.service;

import ma.cinemahub.model.Film;

import java.util.List;

public interface IFilmService {
    Film create(Film film);
    Film update(Long id, Film film);
    void delete(Long id);
    Film findById(Long id);
    List<Film> search(String title, Integer year, String category);

}
