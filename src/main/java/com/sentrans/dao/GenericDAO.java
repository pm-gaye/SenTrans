package com.sentrans.dao;

import java.util.List;


public interface GenericDAO<T> {

	public T findById(int id);

	public List<T> findAll();

	public void persist(T entity);

	public void remove(T entity);

	public void update(T entity);

	public T findByLibelle(String libelle);

	public T findRoleByNom(String nom);
	
	public List<T> getListOfByCompagnieId(int id);
	
	public List<T> getListOfByIds(List<Integer> ids);
		
	public void removeAll(List<T> list);
	
	public T getEntityRefById(int id);
	
	public List<T> getListOfTicketByVoyeurId(int id);

}
