package com.corporation.pimp.application;

import com.corporation.pimp.entities.Car;
import com.corporation.pimp.entities.CarBrand;
import com.corporation.pimp.entities.CarModel;
import com.corporation.pimp.entities.ModelYear;
import com.corporation.pimp.service.GenericModel;
import com.corporation.pimp.service.GetApi;
import com.corporation.pimp.service.ModelApi;
import com.corporation.pimp.utils.IsPresent;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.ui.Model;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@SpringBootApplication
public class TabelapimpApplication implements CommandLineRunner {
	private static final String ADRESS = "https://parallelum.com.br/fipe/api/v1/carros/marcas";

	public static void main(String[] args) {
		SpringApplication.run(TabelapimpApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Scanner sc = new Scanner(System.in);
		var json = GetApi.get(ADRESS);
		List<CarBrand> carBrands = GenericModel.model(json, new TypeReference<List<CarBrand>>() {});
		carBrands.forEach(System.out::println);
		var chooseCode = sc.nextLine();

		Optional<CarBrand> choosenCar = carBrands.stream()
                .filter(c -> c.getCarDocument().equals(chooseCode))
                .findAny();

		CarBrand carBrand = IsPresent.getValue(choosenCar);

		System.out.println(carBrand);
		var jsonBrandCode  = GetApi.get(ADRESS+ "/" + chooseCode + "/modelos");

		List<CarModel> modelBrands = GenericModel.modelNode(jsonBrandCode, new TypeReference<List<CarModel>>() {});
		modelBrands.forEach(System.out::println);

		var chooseModel = sc.nextInt();
		Optional<CarModel> modelChoose = modelBrands.stream()
				.filter(c-> c.getModelCode().equals(chooseModel))
				.findAny();

		CarModel carModel = IsPresent.getValue(modelChoose);
		System.out.println("\n" + carModel);

		var jsonYears = GetApi.get(ADRESS+ "/" + chooseCode + "/modelos/" + chooseModel + "/anos");
		List<ModelYear> modelYears = GenericModel.model(jsonYears, new TypeReference<List<ModelYear>>() {});


		//var yearChooseClient = sc.next();
		List<Car> cars = new ArrayList<>();
        for (ModelYear modelYear : modelYears) {
            var jsonRelatable = GetApi.get(ADRESS + "/" + chooseCode + "/modelos/" + chooseModel + "/anos/" + modelYear.getYearCode());
            Car car = GenericModel.modelClass(jsonRelatable, Car.class);
            cars.add(car);
        }

		cars.forEach(System.out::println);

		//ModelYear modelYear = IsPresent.getValue(yearChoose);
		//System.out.println("\n" + modelYear);
	}
}
