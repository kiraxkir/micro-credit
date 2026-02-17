import com.model.*;


static void main(String[] args) {

    Client client = new Client("kira", "victoire", "06", "bolingo");

    Client victoire = new Client("vic", "kongolo", "06", "bolingo");


    victoire.demanderPret(1400);

    System.out.println(victoire.getPret().calculMontantRestant());
    victoire.rembourserPret(400);


    System.out.println(victoire.getPret().calculMontantRestant());




}

