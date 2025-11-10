package service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.MediaType;
import model.Country;

@ApplicationScoped
public class PaisService {

	private static final String BASE_URL = "https://restcountries.com/v3.1/name/";

	public Country getCountryByName(String name) {
		try {
			Client client = ClientBuilder.newClient();
			WebTarget target = client.target(BASE_URL + name);

			Country[] countries = target.request(MediaType.APPLICATION_JSON).get(Country[].class);

			if (countries != null && countries.length > 0) {
				System.out.println(">>> País encontrado: " + countries[0].getName().getOfficial());
				return countries[0];
			} else {
				System.out.println(">>> No se encontró el país: " + name);
			}
		} catch (Exception e) {
			System.out.println("error al obtener data " + e.getMessage());
			e.printStackTrace();
		}
		return null;
	}
}
