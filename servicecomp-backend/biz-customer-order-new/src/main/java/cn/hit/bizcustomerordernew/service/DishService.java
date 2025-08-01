package cn.hit.bizcustomerordernew.service;

import cn.hit.bizcustomerordernew.entity.Dish;
import cn.hit.bizcustomerordernew.mapper.DishMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import cn.hit.bizcustomerordernew.dto.TitleRequest;

import java.util.List;

@Service
public class DishService {

    @Autowired
    private DishMapper dishMapper;

    public List<Dish> getAllDishes() {
        return dishMapper.findAll();
    }


    public Dish getDishById(Long id) {
        return dishMapper.findById(id);
    }

    public Dish getDishByTitle(TitleRequest titleRequest) {
        String title = titleRequest.getTitle();
        return dishMapper.findByTitle(title);
    }
}
