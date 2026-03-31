package hei.school.ingredient.repository;

import hei.school.ingredient.entity.Dish;
import hei.school.ingredient.entity.DishTypeEnum;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class DishRepository {

    private final JdbcTemplate jdbc;

    public DishRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // GET /dishes
    public List<Dish> findAll() {
        String sql = "SELECT id, name, selling_price FROM dish";

        return jdbc.query(sql, (rs, rowNum) -> {
            Dish dish = new Dish();
            dish.setId(rs.getInt("id"));
            dish.setName(rs.getString("name"));
            dish.setSellingPrice(rs.getDouble("selling_price"));
            return dish;
        });
    }

    // findById
    public Optional<Dish> findById(int id) {
        String sql = "SELECT id, name, selling_price FROM dish WHERE id = ?";

        List<Dish> result = jdbc.query(sql, (rs, rowNum) -> {
            Dish dish = new Dish();
            dish.setId(rs.getInt("id"));
            dish.setName(rs.getString("name"));
            dish.setSellingPrice(rs.getDouble("selling_price"));
            return dish;
        }, id);

        return result.isEmpty()
                ? Optional.empty()
                : Optional.of(result.get(0));
    }

    // Supprimer les ingrédients d’un plat
    public void deleteIngredientsByDishId(int dishId) {
        String sql = "DELETE FROM dish_ingredient WHERE id_dish = ?";
        jdbc.update(sql, dishId);
    }

    // Ajouter un ingrédient à un plat
    public void addIngredientToDish(int dishId, int ingredientId) {
        String sql = "INSERT INTO dish_ingredient (id_dish, id_ingredient) VALUES (?, ?)";
        jdbc.update(sql, dishId, ingredientId);
    }
    public Optional<Dish> findByName(String name) {
        String sql = "SELECT id, name, selling_price FROM dish WHERE name = ?";
        return jdbc.query(sql, (rs, rowNum) -> {
            Dish d = new Dish();
            d.setId(rs.getInt("id"));
            d.setName(rs.getString("name"));
            d.setSellingPrice(rs.getDouble("selling_price"));
            return d;
        }, name).stream().findFirst();
    }

    public Dish save(Dish dish, DishTypeEnum type) {
        String sql = "INSERT INTO dish (name, dish_type, selling_price) VALUES (?, ?::dish_type, ?) RETURNING id";
        Integer id = jdbc.queryForObject(sql, Integer.class, dish.getName(), type.name(), dish.getPrice());
        dish.setId(id);
        return dish;
    }

    public List<Dish> findByCriteria(Double pMax, Double pMin, String name) {
        StringBuilder sql = new StringBuilder("SELECT id, name, selling_price FROM dish WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (pMax != null) {
            sql.append(" AND selling_price <= ?");
            params.add(pMax);
        }
        if (pMin != null) {
            sql.append(" AND selling_price >= ?");
            params.add(pMin);
        }
        if (name != null && !name.isEmpty()) {
            sql.append(" AND name ILIKE ?"); // ILIKE pour être insensible à la casse
            params.add("%" + name + "%");
        }

        return jdbc.query(sql.toString(), (rs, rowNum) -> {
            Dish dish = new Dish();
            dish.setId(rs.getInt("id"));
            dish.setName(rs.getString("name"));
            dish.setSellingPrice(rs.getDouble("selling_price"));
            return dish;
        }, params.toArray());
    }
}