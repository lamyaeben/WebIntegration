package EXERCICE2;

public class Compte {
   private int solde = 1000 ;
     
   public int  getsolde() {
	   return solde ;
   }
  
   public void retirer(int montant) {
	   
		   this.solde = this.solde - montant ;
		   System.out.println(montant + " retiré. Nouveau solde : " + solde);
	   
   } 
}

