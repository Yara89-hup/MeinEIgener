package business;

import java.util.ArrayList;

public class Moebelstueck {
	
    private String name;
    private String wohnraum;
    private String stil;
    private float preis;
    //private String[] materialien;
    
    private ArrayList<String> materialien; 
    
    
 

	public ArrayList<String> getMaterialien() {
		return materialien;
	}

	public void setMaterialien(String[] materialien) {
		//this.materialien = materialien;
		//Aufruf
		setMaterialienAusStringArray(materialien);
		
	}

	public Moebelstueck(String name, String wohnraum, String stil, float preis, String[] materialien){
    	this.name = name;
      	this.wohnraum = wohnraum;
       	this.stil = stil;
       	this.preis = preis;
       	
       	
       	//this.materialien = materialien;
       	//Aufruf
       	setMaterialienAusStringArray(materialien);

    }

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getWohnraum() {
		return wohnraum;
	}

	public void setWohnraum(String wohnraum) {
		this.wohnraum = wohnraum;
	}

	public String getStil() {
		return stil;
	}

	public void setStil(String stil) {
		this.stil = stil;
	}

	public float getPreis() {
		return preis;
	}

	public void setPreis(float preis) {
		this.preis = preis;
	}

	
 	public String getMaterialienAlsString(char trenner) {
		String ergebnis = "";
		int i = 0;
		//ändern
		for(i = 0; i < this.getMaterialien().size() - 1; i++) {
			//ändern
			ergebnis = ergebnis + this.getMaterialien().get(i) + trenner; 
		}
		//ändern
		return ergebnis	+ this.getMaterialien().get(i) ;
	}
	
	public String gibMoebelstueckZurueck(char trenner){
  		return this.getName() + trenner 
  			+ this.getWohnraum() + trenner
  			+ this.getStil() + trenner
  		    + this.getPreis() + trenner + "\n"
  		    + this.getMaterialienAlsString(trenner) + "\n";
  	}
	
	
	private void setMaterialienAusStringArray (String[] materialien ){
		this.materialien = new ArrayList<String>(); 
		for(int i = 0; i<materialien.length; i++) {
			//add
			this.materialien.add(materialien[i]); 
		}
		
		
		
	}
}

