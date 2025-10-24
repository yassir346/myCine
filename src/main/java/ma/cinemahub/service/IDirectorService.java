package ma.cinemahub.service;

import ma.cinemahub.model.Director;

import java.util.List;

public interface IDirectorService {
    Director create(Director director);
    Director update(Long id, Director director);
    void delete(Long id);
    Director findById(Long id);
    List<Director> findAll();
}
