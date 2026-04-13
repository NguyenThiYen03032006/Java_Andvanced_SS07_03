package ss07.javaweb.it210_ss07_03.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ss07.javaweb.it210_ss07_03.model.Food;
import ss07.javaweb.it210_ss07_03.repository.FoodRepository;

import java.io.File;
import java.io.IOException;

@Service
public class FoodService {
    @Autowired
    private FoodRepository foodRepository;

    public String addFood(String name, double price, String category, MultipartFile file){
        if(file.isEmpty()){
            return "Chua chon anh";
        }
        String fileName=file.getOriginalFilename();
        if(fileName==null || !(fileName.endsWith(".jpg")||fileName.endsWith(".png")||fileName.endsWith(".jpeg"))){
            return "Sai dinh dang anh";
        }
        if(price<0){
            return "Gia khong hop le";
        }

        String uploadDir="C:RikkeiFood_Temp/";
        File dir= new File(uploadDir);
        if(!dir.exists()){
            dir.mkdirs();
        }

        String filePath= uploadDir+fileName;
        try{
            file.transferTo(new File(filePath));
        } catch (IOException e) {
            e.printStackTrace();
            return "Loi luu file";
        }

        Food food= new Food(name, category,price,filePath);
        foodRepository.saveFood(food);
        System.out.println("Them thanh cong");
        System.out.println("Tong mon "+foodRepository.coutSize());

        return "Hoan thanh";
    }
}
