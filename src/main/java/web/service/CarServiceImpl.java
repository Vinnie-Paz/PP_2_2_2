package web.service;

import org.springframework.stereotype.Service;
import web.dao.CarDao;
import web.model.Car;

import java.util.List;

@Service
public class CarServiceImpl implements CarService {
    private final CarDao carDao;

    public CarServiceImpl(CarDao carDao) {
        this.carDao = carDao;
    }

    @Override
    public List<Car> getCars(Integer count) {
        List<Car> allCars = carDao.getCars();
        count = (count == null || count > 5) ? 5 : count < 0 ? 0 : count;
        return allCars.stream()
                .limit(count)
                .toList();
    }
}
