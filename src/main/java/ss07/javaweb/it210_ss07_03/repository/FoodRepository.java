package ss07.javaweb.it210_ss07_03.repository;

import org.springframework.stereotype.Repository;
import ss07.javaweb.it210_ss07_03.model.Food;

import java.util.ArrayList;
import java.util.List;

@Repository
public class FoodRepository {
    private static final List<Food> foodList= new ArrayList<>();

    public void saveFood(Food food){
        foodList.add(food);
    }
    public int coutSize(){
        return foodList.size();
    }
    public List<Food> findAll(){
        return foodList;
    }
}
