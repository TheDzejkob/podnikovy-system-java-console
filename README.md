# Podnikovy system (jednoducha verze bez UI)

Tento projekt je jednoducha maturitni varianta podnikoveho systemu v Java 17.

- Bez GUI (bez JavaFX/Swing)
- Bez SQL databaze
- Ukladani dat do jednoho souboru (serializace)
- Data v pameti jsou vedena jako List kolekce

## Funkce

### 1) Evidence pracovniku
- Pridani, vypsani, uprava, smazani pracovnika
- Udaje: jmeno, prijmeni, pozice, kontakt

### 2) Sprava zasob
- Pridani, vypsani, uprava, smazani polozky
- Udaje: nazev, kod, mnozstvi, umisteni, cena

### 3) Projekty a ukoly
- Pridani, vypsani, uprava, smazani projektu
- Prirazeni pracovnika do projektu
- Pridani ukolu k projektu
- Oznaceni ukolu jako hotovy

### 4) Dochazka
- Zapis dochazky pracovnika (datum + pritomen/nepritomen)
- Vypis dochazky

### 5) Jednoduche reporty
- Pocet pracovniku podle pozice (textovy graf)
- Polozky s nizkym stavem skladu
- Souhrn projektu (pocet pracovniku a ukolu)

## Architektura

Minimalni 3 vrstvy:

- model: datove tridy
- database: nacitani/ukladani do souboru
- service: business logika a CRUD

## Persistovana data

Data se ukladaji do souboru:

- data/system-data.ser

## Spusteni

1. Build + test:

mvn test

2. Spusteni aplikace:

mvn -q exec:java -Dexec.mainClass=com.firma.App

Poznamka: pokud nemas plugin exec, muzes spustit i pres IDE nebo vytvorit jar.
