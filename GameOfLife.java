class GameOfLife {
    
    public static void main(String[] args) {
        Verden verden = new Verden(8, 12);

        // Tegner 0-te generasjon, deretter oppdaterer og tegner tre generasjoner
        verden.tegn();
        for(int gen = 1; gen <= 3; gen++) {
            verden.oppdatering();
            verden.tegn();
        }
    }   
    
}
