package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {
    public final List<Car> listCars = new ArrayList<>(List.of(
            new Car("LadaGranta", 2010, 399999),
            new Car("LadaVesta", 2013, 599999),
            new Car("LadaKalina", 2006, 299999),
            new Car("LadaAura", 2023, 2199999),
            new Car("LadaVaz2115", 2007, 199999)
    ));

    @Override
    public List<Car> getCars(Integer count) {
        count = (count == null || count > 5) ? 5 : count < 0 ? 0 : count;
        return listCars.stream().limit(count).toList();
    }
}
