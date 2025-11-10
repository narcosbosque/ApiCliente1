package controller;

import java.io.Serializable;

import org.omnifaces.cdi.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import model.Country;
import service.PaisService;

@Named("copo")
@ViewScoped
public class CienteBean implements Serializable{

	 private static final long serialVersionUID = 1L;
	 
	@Inject
	private PaisService paisService;
	private String countryName;
    private Country country;

	public String getMensaje() {
		return "Ok Funciona";
	}
	
    public void buscar() {
        country = paisService.getCountryByName(countryName);
    }

    // Getters y setters
    public String getCountryName() { return countryName; }
    public void setCountryName(String countryName) { this.countryName = countryName; }

    public Country getCountry() { return country; }

}
