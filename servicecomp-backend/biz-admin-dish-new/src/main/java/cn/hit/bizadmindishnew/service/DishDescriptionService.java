package cn.hit.bizadmindishnew.service;

import cn.hit.bizadmindishnew.dto.DishDescriptionDTO;
import cn.hit.bizadmindishnew.entity.DishDescription;
import cn.hit.bizadmindishnew.mapper.DishDescriptionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DishDescriptionService  {

    @Autowired
    private DishDescriptionMapper dishDescriptionMapper;


    public List<DishDescriptionDTO> findAll() {
        return dishDescriptionMapper.findAll();
    }


    public DishDescriptionDTO findById(Long id) {
        return dishDescriptionMapper.findById(id);
    }

    @Transactional
    public DishDescriptionDTO create(DishDescription dishDescription) {
        dishDescriptionMapper.insert(dishDescription);
        return dishDescriptionMapper.findById(dishDescription.getDishId());
    }

    @Transactional
    public DishDescriptionDTO update(DishDescription dishDescription) {
        dishDescriptionMapper.update(dishDescription);
        return dishDescriptionMapper.findById(dishDescription.getDishId());
    }

    @Transactional
    public void delete(Long dishId) {
        dishDescriptionMapper.delete(dishId);
    }
}