package ma.cinemahub.service;

import ma.cinemahub.model.Category;

import java.util.List;

public interface ICategoryService {
    Category save(Category category);
    Category update(Category category);
    void delete(Long id);
    Category findById(Long id);
    List<Category> findAll();
}
