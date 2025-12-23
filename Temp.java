package td2;

public class Temp {

	    private int heure, minute, seconde;

	  
	    public Temp(int heure) {
	        this.heure = heure;
	        this.minute = 0;
	        this.seconde = 0;
	    }

	    public Temp(int heure, int minute) {
	        this(heure);
	        this.minute = minute;
	    }

	    public Temp(int heure, int minute, int seconde) {
	        this(heure, minute);
	        this.seconde = seconde;
	    }

	    void affiche() {
	        System.out.println(
	            "Il est " + heure + " heures " + minute + " minutes " + seconde + " secondes"
	        );
	    }

	    public static void main(String[] args) {
	        Temp t = new Temp(10);
	        t.affiche();

	        t = new Temp(10, 12);
	        t.affiche();

	        t = new Temp(10, 12, 45);
	        t.affiche();
	    }
	}


