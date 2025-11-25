public class Ingénieur extends Employe { 
    private String specialite; 
 
    public Ingénieur(String nom, String prenom, String email, String tel, double salaire, String specialite) { 
        super(nom, prenom, email, tel, salaire); 
        this.setSpecialite(specialite); 
    } 
 
    @Override 
    public double calculerSalaire() { 
        return salaire * 1.15; 
    }

	public String getSpecialite() {
		return specialite;
	}

	public void setSpecialite(String specialite) {
		this.specialite = specialite;
	} 
} 
 