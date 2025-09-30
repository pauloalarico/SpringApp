package com.corporation.pimp.service;

import com.corporation.pimp.entities.CarBrand;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.List;

public interface IModelApi {
      <T> T model (String json, Class<T> object);
}
