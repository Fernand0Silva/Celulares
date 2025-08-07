package com.LojaCelulares.Celular.Repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.LojaCelulares.Celular.Models.CelularModel;

@Repository
public interface ICelular  extends CrudRepository <CelularModel, Integer>{

}
