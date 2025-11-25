public class Manager extends Employe { 
    private String service; 
 
    public Manager(String nom, String prenom, String email, String tel, double salaire, String service) { 
        super(nom, prenom, email, tel, salaire); 
        this.setService(service); 
    } 
 
    @Override 
    public double calculerSalaire() { 
        return salaire * 1.20; 
    }

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	} 
}