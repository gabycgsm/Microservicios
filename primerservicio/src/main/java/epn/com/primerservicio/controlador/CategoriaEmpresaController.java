/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epn.com.primerservicio.controlador;

import epn.com.primerservicio.controlador.exception.ProductoNotFoundException;
import epn.com.primerservicio.modelo.Producto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author CEC
 */
@RestController
@RequestMapping("/datos")
public class CategoriaEmpresaController {

    /*Categoria cat1 = new Categoria(1L, "Tecnología");
    Categoria cat2 = new Categoria(2L, "Alimentos");
    Categoria cat3 = new Categoria(3L, "Farmacia");*/
    
    private List<Categoria> listaCategorias = Arrays.asList(
            new Categoria(1L, "Tecnología"),
            new Categoria(2L, "Alimentos"),
            new Categoria(3L, "Farmacia")
    );

    private List<Empresa> listaEmpresas = Arrays.asList(
            new Empresa(1L, listaCategorias.get(0), "1234567891001", "sur"),
            new Empresa(1L, listaCategorias.get(1), "1234567891001", "norte"),
            new Empresa(1L, listaCategorias.get(2), "1234567891001", "centro"),
            new Empresa(1L, listaCategorias.get(0), "1234567891001", "sur"),
            new Empresa(1L, listaCategorias.get(2), "1234567891001", "norte")
    );
    
    @Operation(
            summary = "Obtiene una categoria por ID", description = "Retorna una categoria específica si existe en la base de datos"
    )
    @ApiResponse(responseCode = "200", description = "Correcto")
    @ApiResponse(responseCode = "404", description = "No existe")
    
    @GetMapping("/{id}")
    public EntityModel<Categoria> getCategoria(@PathVariable Long id) {
        Categoria c = listaCategorias.stream()
                .filter(cat -> cat.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ProductoNotFoundException(id)); // Lanza excepción si no existe

        return EntityModel.of(c,
                linkTo(methodOn(CategoriaEmpresaController.class).getCategoria(id)).withSelfRel(),
                linkTo(methodOn(CategoriaEmpresaController.class).getAll()).withRel("todos"));        
    }
    
    @GetMapping
    public CollectionModel<EntityModel<Categoria>> getAll() {
        List<EntityModel<Categoria>> categorias = listaCategorias.stream()
                .map(cat -> EntityModel.of(cat,
                        linkTo(methodOn(CategoriaEmpresaController.class).getCategoria(cat.getId())).withSelfRel()))
                .toList();

        return CollectionModel.of(categorias,
                linkTo(methodOn(ProductoController.class).getAll()).withSelfRel());
    }
    
    @PostMapping("/crearCategoria")
    public Categoria crearCategoria(@PathVariable Long id, @PathVariable String descripcion){
        listaCategorias.add(new Categoria(id, descripcion));
        return listaCategorias.get(listaCategorias.size());        
    }
    
    @DeleteMapping("/categoria/{id}")
    public void eliminarCategoria(@RequestParam Long id){    
        listaCategorias.removeIf(cat -> Objects.equals(cat.getId(), id));                        
    }
    
    

}
