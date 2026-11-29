package com.generation.ajoloteygrulla.service;

import com.generation.ajoloteygrulla.model.Categoria;
import com.generation.ajoloteygrulla.repository.CategoriaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository){
        this.categoriaRepository = categoriaRepository;
    }

    // Obtener todas las categorias
    public List<Categoria> obtenerCategorias(){
        return categoriaRepository.findAll();
    }

    // Obtener una categoria por ID
    public Categoria obtenerCategoriaPorId(Integer id){
        return categoriaRepository.findById(id).orElseThrow(() -> new RuntimeException(
                "Categoria no encontrada con ID " + id
        ));
    }

    // Crear una cateogiroa
    public Categoria crearCategoria(Categoria categoria){

        if(categoriaRepository.existsByNombre(categoria.getNombre())){
            throw new RuntimeException("La categoria ya existe");
        }

        categoria.setId(null);

        return categoriaRepository.save(categoria);
    }

    // Actualizar una categoria
    @Transactional
    public Categoria actualizarCategoria(Integer id, Categoria categoria){

        Categoria categoriaExistente = obtenerCategoriaPorId(id);

        if (!categoriaExistente.getNombre().equals(categoria.getNombre())
                && categoriaRepository.existsByNombre(categoria.getNombre())) {
            throw new RuntimeException("El nombre de la categoria ya existe");
        }

        categoriaExistente.setNombre(categoria.getNombre());

        return categoriaRepository.save(categoriaExistente);
    }

    // Eliminar una categoria
    @Transactional
    public void eliminarCategoria(Integer id) {

        Categoria categoria = obtenerCategoriaPorId(id);

        categoriaRepository.delete(categoria);
    }
}
