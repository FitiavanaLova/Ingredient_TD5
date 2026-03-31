package hei.school.ingredient.controller;

import hei.school.ingredient.dto.CreateDishDTO;
import hei.school.ingredient.entity.Dish;
import hei.school.ingredient.entity.Ingredient;
import hei.school.ingredient.exception.DishNotFoundException;
import hei.school.ingredient.service.DishService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dishes")
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    /**
     * GET /dishes
     * Supporte désormais le filtrage par prix (inférieur/supérieur) et par nom.
     */
    @GetMapping
    public List<Dish> getDishes(
            @RequestParam(required = false) Double priceUnder,
            @RequestParam(required = false) Double priceOver,
            @RequestParam(required = false, name = "name") String n) {

        // Si aucun paramètre n'est fourni, le service retournera la liste complète
        return dishService.getFilteredDishes(priceUnder, priceOver, n);
    }

    /**
     * POST /dishes
     * Permet de créer une liste de plats à partir d'objets simplifiés (CreateDishDTO).
     */
    @PostMapping
    public ResponseEntity<?> createDishes(@RequestBody List<CreateDishDTO> dishesToCreate) {
        try {
            List<Dish> created = dishService.createDishes(dishesToCreate);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            // Gestion spécifique du message d'erreur si le nom existe déjà
            if (e.getMessage() != null && e.getMessage().contains("already exists")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
            }
            // Cas d'autres exceptions (Erreur 500)
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    /**
     * PUT /dishes/{id}/ingredients
     * Met à jour les ingrédients d'un plat existant.
     */
    @PutMapping("/{id}/ingredients")
    public ResponseEntity<?> updateIngredients(
            @PathVariable int id,
            @RequestBody(required = false) List<Ingredient> ingredients) {

        if (ingredients == null) {
            return ResponseEntity.badRequest()
                    .body("Request body is required");
        }

        if (ingredients.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Ingredient list must not be empty");
        }

        try {
            dishService.updateDishIngredients(id, ingredients);
            return ResponseEntity.ok().build();
        } catch (DishNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}