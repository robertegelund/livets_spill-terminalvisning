import java.util.Random;

class Verden {
    Rutenett rutenett;
    int genNr = 0;
    
    Verden(int antRader, int antKolonner) {
        this(antRader, antKolonner, new Random());
    }

    Verden(int antRader, int antKolonner, Random tilfeldig) {
        rutenett = new Rutenett(antRader, antKolonner, tilfeldig);
        rutenett.fyllMedTilfeldigeCeller();
        rutenett.kobleAlleCeller();
    }

    public void tegn() {
        System.out.println("\nGenerasjon nr. " + genNr);
        rutenett.tegnRutenett();
        System.out.println("Det er " + rutenett.antallLevende() + " levende celler.\n");
    }

    public void oppdatering() {
        // Alle celler maa telle naboene sine foer noen oppdateres,
        // ellers paavirker nye statuser tellingen i samme generasjon.
        for(int rad = 0; rad < rutenett.antRader; rad++) {
            for(int kol = 0; kol < rutenett.antKolonner; kol++) {
                rutenett.hentCelle(rad, kol).tellLevendeNaboer();
            }
        }
        for(int rad = 0; rad < rutenett.antRader; rad++) {
            for(int kol = 0; kol < rutenett.antKolonner; kol++) {
                rutenett.hentCelle(rad, kol).oppdaterStatus();
            }
        }
        genNr++;
    }
}
