package EXERCICE2;

public class JobAhmedEtFatima implements Runnable {
	Compte compte ;
	private String nom ;
	
	public JobAhmedEtFatima(Compte compte,String name  ) {
		this.compte= compte ;
		this.nom = name;
	}
	
	public void run() {
		for (int i = 0; i < 10; i++) { 
	        doRetrait(10);              
	    }
	
	}
	public void doRetrait(int montant) {
		try {
		if(compte.getsolde()<montant) {
			   System.out.println(nom + "solde insuffisant");
		   }
		   else { 
			Thread.sleep(200); 
			System.out.println(nom + " retire " + montant);
            compte.retirer(montant);}
		}catch(Exception e ) {}
	}
		
}
