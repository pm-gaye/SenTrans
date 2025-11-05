package com.sentrans.converter.facesconverter;

import com.sentrans.metier.users.Voyageur;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;
import jakarta.faces.convert.FacesConverter;

@FacesConverter( value = "voyageurConverter", managed = true)
public class VoyageurConverter implements Converter<Voyageur>{

	@Override
	public Voyageur getAsObject(FacesContext arg0, UIComponent arg1, String VoyageurAsString) throws ConverterException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getAsString(FacesContext arg0, UIComponent arg1, Voyageur voyageur) throws ConverterException {
		// TODO Auto-generated method stub
		return null;
	}

}
