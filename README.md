# Livets spill (terminal)

Skoleoppgave (Oblig 1) i Java: Conways Game of Life som tegnes som tekst i terminalen. Det finnes også en [versjon med grafisk grensesnitt](https://github.com/robertegelund/livets_spill-GUI).

## Hva programmet gjør

`GameOfLife` lager et rutenett på 8 x 12 celler der hver celle tilfeldig starter som levende eller død. Programmet tegner generasjon 0, oppdaterer brettet tre ganger og tegner hver generasjon med antall levende celler.

Reglene er Conways klassiske: en levende celle overlever med 2 eller 3 levende naboer, og en død celle blir levende med nøyaktig 3.

## Klasser

| Klasse | Rolle |
|---|---|
| `Celle` | En celle med status, naboer og overlevelsesregler |
| `Rutenett` | Rutenettet av celler, kobling av naboer og tegning |
| `Verden` | Holder rutenettet og generasjonsnummeret, og oppdaterer én generasjon om gangen |
| `GameOfLife` | Hovedprogram |
| `TestCelle`, `TestRutenett`, `TestVerden` | Utleverte testprogrammer fra oppgaven |

## Kjøre programmet

Krever bare en JDK.

```bash
javac -d out *.java
java -cp out GameOfLife

# testene
java -cp out TestCelle
java -cp out TestRutenett
java -cp out TestVerden
```

`TestVerden` skriver ut brettet, og ber deg selv sjekke om resultatet er riktig.

## Merk

Feltene i klassene er ikke `private`, fordi de utleverte testene leser dem direkte.
