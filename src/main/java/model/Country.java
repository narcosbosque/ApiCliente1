package model;

import java.util.Map;

public class Country {

	private Name name;
	private String region;
	private String subregion;
	private long population;
	private Map<String, String> flags;
	private String[] capital;

	public static class Name {
		public String common;
		public String official;
		
		public String getCommon() {
	        return common;
	    }

	    public void setCommon(String common) {
	        this.common = common;
	    }

	    public String getOfficial() {
	        return official;
	    }

	    public void setOfficial(String official) {
	        this.official = official;
	    }
	}

	public Name getName() {
		return name;
	}

	public void setName(Name name) {
		this.name = name;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public String getSubregion() {
		return subregion;
	}

	public void setSubregion(String subregion) {
		this.subregion = subregion;
	}

	public long getPopulation() {
		return population;
	}

	public void setPopulation(long population) {
		this.population = population;
	}

	public Map<String, String> getFlags() {
		return flags;
	}

	public void setFlags(Map<String, String> flags) {
		this.flags = flags;
	}

	public String[] getCapital() {
		return capital;
	}

	public void setCapital(String[] capital) {
		this.capital = capital;
	}
}
