package tag02.uebungen.operatoren;

public class Zombies {
    /*
 * ============================================================
 *                  Z O M B I E  O U T B R E A K
 *                        PROJECT ZERO
 * ============================================================
 *
 * TAG 47 NACH DEM AUSBRUCH
 *
 * > INITIALIZING SURVIVAL TERMINAL...
 * > NETWORK CONNECTION LOST.
 * > CIVILIZATION STATUS: COLLAPSED.
 * > SURVIVAL PROTOCOL ACTIVATED.
 *
 * Eine mysteriöse Infektion hat die Menschheit
 * an den Rand des Untergangs gebracht.
 *
 * Du bist der letzte Softwareentwickler im Bunker 13.
 * Das alte Verwaltungssystem ist ausgefallen.
 *
 * Ohne funktionierende Software können die Überlebenden
 * ihre Vorräte und Rettungsaktionen nicht koordinieren.
 *
 * Deine Mission: Programmiere das Überleben.
 *
 * SPIELREGELN:
 *
 * - Erstelle für jede Mission eine eigene Java-Klasse.
 * - Verwende das Package tag02.
 * - Arbeite nach dem EVA-Prinzip.
 * - Verwende sinnvolle Variablennamen.
 * - Verwende passende Datentypen.
 * - Verwende final für Konstanten.
 * - Nutze System.out.println() für deine Ausgaben.
 * - Keine Schleifen, Arrays, Scanner oder If-Abfragen.
 * - Verwende BigDecimal für Geldbeträge.
 * - Alle Werte sind fiktive Simulationswerte.
 *
 * ============================================================
 * KAPITEL 1 - THE AWAKENING
 * ============================================================
 *
 * MISSION 01 - Der letzte Überlebende
 *
 * Schwierigkeit: 1/5
 * Belohnung: 100 XP
 * Klassenname: UeberlebenderProfil
 *
 * Du erwachst in einem verlassenen Krankenhaus.
 * Neben dir liegt ein funktionierendes Datenterminal.
 *
 * Registriere deinen Charakter im Überlebenssystem.
 *
 * Speichere folgende Eigenschaften:
 *
 * - Codename: Root
 * - Alter: 27
 * - Gewicht: 78.5 kg
 * - Beruf: Softwareentwickler
 * - Blutgruppe: A
 * - Lebenspunkte: 100
 * - Ausdauer: 85.5
 * - Infiziert: false
 * - Lebendig: true
 * - Überlebenslevel: 1
 *
 * Entscheide selbst, welche Datentypen geeignet sind.
 *
 * Gib sämtliche Eigenschaften in der Konsole aus.
 *
 * BONUS:
 *
 * Speichere zusätzlich folgende Eigenschaften:
 *
 * - Anzahl Batterien: 12 (byte)
 * - Registrierte Zombies im Stadtarchiv: 25000 (short)
 * - Überlebenden-ID: 2087000123456 (long)
 * - Körpertemperatur: 36.8 (float)
 *
 * Lernziel:
 * String, int, double, char, boolean, byte, short, long, float
 *
 * ------------------------------------------------------------
 *
 * MISSION 02 - Die letzten Vorräte
 *
 * Schwierigkeit: 1/5
 * Belohnung: 150 XP
 * Klassenname: BunkerVorrat
 *
 * Du erreichst Bunker 13.
 * Dort befinden sich weitere Überlebende.
 *
 * Die Vorräte müssen für die nächsten Tage geplant werden.
 *
 * Gegeben:
 *
 * - Überlebende: 12
 * - Tägliche Essensration pro Person: 650 Gramm
 * - Tägliche Wasserration pro Person: 2500 Milliliter
 * - Planungszeitraum: 7 Tage
 * - 1000 Gramm entsprechen einem Kilogramm.
 * - 1000 Milliliter entsprechen einem Liter.
 *
 * Aufgaben:
 *
 * 1. Berechne den täglichen Nahrungsbedarf.
 * 2. Berechne den Nahrungsbedarf für eine Woche.
 * 3. Rechne beide Ergebnisse in Kilogramm um.
 * 4. Berechne den täglichen Wasserbedarf.
 * 5. Berechne den Wasserbedarf für eine Woche.
 * 6. Rechne beide Wasserwerte in Liter um.
 * 7. Verwende Konstanten für unveränderliche Werte.
 * 8. Gib alle Ergebnisse aus.
 *
 * Kontrollwerte:
 *
 * Tagesbedarf Nahrung: 7800 g
 * Tagesbedarf Nahrung: 7.8 kg
 * Wochenbedarf Nahrung: 54600 g
 * Wochenbedarf Nahrung: 54.6 kg
 *
 * Tagesbedarf Wasser: 30000 ml
 * Tagesbedarf Wasser: 30.0 Liter
 * Wochenbedarf Wasser: 210000 ml
 * Wochenbedarf Wasser: 210.0 Liter
 *
 * Lernziel:
 * EVA-Prinzip, final, Multiplikation, Division
 *
 * ============================================================
 * KAPITEL 2 - THE DEAD CITY
 * ============================================================
 *
 * MISSION 03 - Der verlassene Supermarkt
 *
 * Schwierigkeit: 2/5
 * Belohnung: 200 XP
 * Klassenname: BeuteVerteilung
 *
 * Deine Gruppe entdeckt einen verlassenen Supermarkt.
 * Im Lager befinden sich zahlreiche Konservendosen.
 *
 * Einige davon sind allerdings beschädigt.
 *
 * Gegeben:
 *
 * - Gefundene Konservendosen: 250
 * - Beschädigte Konservendosen: 37
 * - Anzahl Überlebende: 8
 *
 * Aufgaben:
 *
 * 1. Berechne die Anzahl unbeschädigter Dosen.
 * 2. Berechne, wie viele ganze Dosen jeder erhält.
 * 3. Berechne die übrig gebliebenen Dosen.
 * 4. Berechne die theoretische Verteilung mit double.
 * 5. Dividiere zwei int-Werte und speichere das Ergebnis
 *    in einer double-Variable.
 * 6. Erkläre den Unterschied zwischen Aufgabe 4 und 5.
 *
 * Kontrollwerte:
 *
 * Unbeschädigte Dosen: 213
 * Dosen pro Person: 26
 * Übrige Dosen: 5
 * Gleitkommadivision: 26.625
 * Ganzzahlig berechneter double: 26.0
 *
 * Lernziel:
 * Subtraktion, Ganzzahlendivision, Gleitkommadivision, Modulo
 *
 * ------------------------------------------------------------
 *
 * MISSION 04 - Die Zombie-Horde
 *
 * Schwierigkeit: 2/5
 * Belohnung: 250 XP
 * Klassenname: ZombieSimulation
 *
 * Das Überwachungssystem entdeckt eine virtuelle
 * Zombie-Horde vor den Toren des Bunkers.
 *
 * Dein Computer soll die Gefahrenpunkte innerhalb
 * eines fiktiven Spielsystems berechnen.
 *
 * Gegeben:
 *
 * - Normale Zombies: 40
 * - Mutierte Zombies: 15
 * - Gefahrenmultiplikator: 3
 * - Schutzbonus des Bunkers: 20
 *
 * Aufgaben:
 *
 * 1. Berechne folgende Formel:
 *
 *    Normale Zombies + Mutierte Zombies * Multiplikator
 *
 * 2. Berechne folgende Formel:
 *
 *    (Normale Zombies + Mutierte Zombies) * Multiplikator
 *
 * 3. Ziehe vom zweiten Ergebnis den Schutzbonus ab.
 *
 * 4. Berechne folgende zusätzliche Formel:
 *
 *    240 / 6 * 2 + 15 - 5
 *
 * 5. Erkläre die Operatorenreihenfolge in einem Kommentar.
 *
 * Kontrollwerte:
 *
 * Gefahrenwert 1: 85
 * Gefahrenwert 2: 165
 * Gefahrenwert nach Schutzbonus: 145
 * Zusatzberechnung: 90
 *
 * Lernziel:
 * Operatorenreihenfolge, Klammern, Punkt vor Strich
 *
 * ============================================================
 * KAPITEL 3 - SURVIVAL MODE
 * ============================================================
 *
 * MISSION 05 - Das Lager der Überlebenden
 *
 * Schwierigkeit: 3/5
 * Belohnung: 300 XP
 * Klassenname: RessourcenLager
 *
 * Deine Gruppe hat ein provisorisches Lager errichtet.
 * Die Nahrungsvorräte verändern sich ständig.
 *
 * Startvorrat: 40000 Gramm Nahrung
 *
 * Ereignisse:
 *
 * 1. Eine Expedition findet 15000 Gramm Nahrung.
 * 2. Die Überlebenden verbrauchen 7800 Gramm.
 * 3. Ein Versorgungspaket verdoppelt den Vorrat.
 * 4. Die Hälfte wird an ein anderes Lager abgegeben.
 * 5. Eine weitere Expedition findet 12500 Gramm.
 * 6. Durch einen Wasserschaden gehen 3200 Gramm verloren.
 *
 * Verwende möglichst kurze Zuweisungsoperatoren:
 *
 * +=, -=, *=, /=
 *
 * Gib nach jedem Ereignis den aktuellen Vorrat aus.
 *
 * Kontrollwerte:
 *
 * Startvorrat: 40000 g
 * Nach Expedition: 55000 g
 * Nach Verbrauch: 47200 g
 * Nach Versorgungspaket: 94400 g
 * Nach Weitergabe: 47200 g
 * Nach zweiter Expedition: 59700 g
 * Nach Wasserschaden: 56500 g
 *
 * BONUS:
 *
 * Eine vollständige Essensration wiegt 650 Gramm.
 *
 * Berechne die Anzahl vollständiger Rationen.
 * Ermittle mit %= den verbleibenden Rest.
 *
 * Kontrollwerte:
 *
 * Vollständige Rationen: 86
 * Restnahrung: 600 g
 *
 * Lernziel:
 * Zuweisungsoperatoren, Ganzzahlendivision, Modulo
 *
 * ------------------------------------------------------------
 *
 * MISSION 06 - Niemand wird zurückgelassen
 *
 * Schwierigkeit: 3/5
 * Belohnung: 350 XP
 * Klassenname: UeberlebendenVerwaltung
 *
 * Immer mehr Menschen suchen Schutz in Bunker 13.
 * Andere verlassen den Bunker in Richtung einer
 * sicheren Evakuierungszone.
 *
 * Startwerte:
 *
 * - Überlebende im Bunker: 20
 * - Gerettete Personen: 0
 * - Evakuierte Personen: 0
 * - Überlebenslevel: 3
 * - Erfahrungspunkte: 200
 *
 * Ereignisse:
 *
 * 1. Ein Überlebender wird gerettet.
 * 2. Vier weitere Überlebende werden gerettet.
 * 3. Drei Personen werden evakuiert.
 * 4. Ein weiterer Überlebender wird gerettet.
 * 5. Zwei Personen werden evakuiert.
 * 6. Du erhältst 600 Erfahrungspunkte.
 * 7. Ein Missionsbonus verdoppelt deine gesamten XP.
 * 8. Dein Überlebenslevel steigt um 1.
 *
 * Aktualisiere bei jeder Aktion alle betroffenen Zähler.
 *
 * Verwende:
 *
 * ++, --, +=, -=, *=
 *
 * Kontrollwerte:
 *
 * Überlebende im Bunker: 21
 * Gerettete Personen: 6
 * Evakuierte Personen: 5
 * Überlebenslevel: 4
 * Erfahrungspunkte: 1600
 *
 * GEHEIME ZUSATZAUFGABE:
 *
 * Teste den Unterschied zwischen:
 *
 * System.out.println(level++);
 * System.out.println(++level);
 *
 * Setze das Level vor jedem Versuch auf 4.
 * Gib danach das aktuelle Level erneut aus.
 * Erkläre den Unterschied in einem Kommentar.
 *
 * Lernziel:
 * Inkrement, Dekrement, Präfix, Postfix, Zuweisungsoperatoren
 *
 * ============================================================
 * KAPITEL 4 - THE BLACK MARKET
 * ============================================================
 *
 * MISSION 07 - Der mysteriöse Händler
 *
 * Schwierigkeit: 4/5
 * Belohnung: 500 XP
 * Klassenname: ApokalypseHaendler
 *
 * In einer verlassenen U-Bahn-Station betreibt ein
 * mysteriöser Händler einen kleinen Versorgungsladen.
 *
 * Bezahlt wird mit digitalen Bunker-Credits.
 * Rundungsfehler werden nicht akzeptiert!
 *
 * Verwende BigDecimal für sämtliche Geldbeträge.
 * Importiere java.math.BigDecimal.
 *
 * Startguthaben: 500.00 Credits
 *
 * Einkaufsliste:
 *
 * - 4 Erste-Hilfe-Sets zu jeweils 24.99 Credits
 * - 6 Wasserfilter zu jeweils 12.50 Credits
 * - 8 Konservendosen zu jeweils 3.49 Credits
 * - 3 Taschenlampen zu jeweils 14.95 Credits
 *
 * Aufgaben:
 *
 * 1. Berechne die Gesamtkosten jeder Produktart.
 * 2. Berechne die gesamten Einkaufskosten.
 * 3. Ziehe die Kosten vom Startguthaben ab.
 * 4. Du erhältst eine Belohnung von 125.50 Credits.
 * 5. Addiere die Belohnung zu deinem Guthaben.
 * 6. Teile das Guthaben gleichmäßig auf zwei Gruppen auf.
 *
 * Verwende sämtliche BigDecimal-Methoden:
 *
 * add()
 * subtract()
 * multiply()
 * divide()
 *
 * Kontrollwerte:
 *
 * Erste-Hilfe-Sets: 99.96 Credits
 * Wasserfilter: 75.00 Credits
 * Konservendosen: 27.92 Credits
 * Taschenlampen: 44.85 Credits
 *
 * Gesamtkosten: 247.73 Credits
 * Restguthaben: 252.27 Credits
 * Guthaben nach Belohnung: 377.77 Credits
 * Rechnerischer Anteil pro Gruppe: 188.885 Credits
 *
 * BONUS:
 *
 * Berechne folgende Ausdrücke einmal mit double
 * und einmal mit BigDecimal:
 *
 * 0.1 + 0.2
 * 0.3 - 0.1
 * 0.1 * 0.2
 *
 * Vergleiche die Ergebnisse.
 *
 * Lernziel:
 * BigDecimal, exakte Dezimalberechnungen, Methoden
 *
 * ============================================================
 * KAPITEL 5 - THE LAST SHELTER
 * ============================================================
 *
 * MISSION 08 - Der Winter der Untoten
 *
 * Schwierigkeit: 4/5
 * Belohnung: 600 XP
 * Klassenname: BunkerVersorgung
 *
 * Der Winter steht bevor.
 * Die Überlebenden müssen mehrere Wochen im Bunker bleiben.
 *
 * Personenbestand:
 *
 * - Erwachsene: 18
 * - Jugendliche: 8
 * - Kinder: 6
 *
 * Fiktive tägliche Nahrungsrationen:
 *
 * - Erwachsene: 750 Gramm
 * - Jugendliche: 600 Gramm
 * - Kinder: 400 Gramm
 *
 * Weitere Informationen:
 *
 * - Nahrungsvorrat: 500000 Gramm
 * - Planungszeitraum: 14 Tage
 * - Nahrungspreis: 4.50 Credits pro kg
 * - 1000 Gramm entsprechen einem Kilogramm.
 *
 * Aufgaben:
 *
 * 1. Berechne die Gesamtanzahl aller Personen.
 * 2. Berechne den Tagesbedarf jeder Personengruppe.
 * 3. Berechne den gesamten täglichen Nahrungsbedarf.
 * 4. Berechne den Bedarf für 14 Tage.
 * 5. Rechne den Bedarf in Kilogramm um.
 * 6. Berechne den verbleibenden Nahrungsvorrat.
 * 7. Berechne den Wert der verbrauchten Nahrung.
 *    Verwende hierfür BigDecimal.
 * 8. Berechne, für wie viele vollständige Tage
 *    der ursprüngliche Nahrungsvorrat ausreicht.
 * 9. Berechne die danach verbleibende Nahrung.
 * 10. Drei weitere Erwachsene erreichen den Bunker.
 * 11. Berechne den neuen täglichen Nahrungsbedarf.
 *
 * Kontrollwerte:
 *
 * Gesamtanzahl Personen: 32
 *
 * Tagesbedarf Erwachsene: 13500 g
 * Tagesbedarf Jugendliche: 4800 g
 * Tagesbedarf Kinder: 2400 g
 *
 * Gesamter Tagesbedarf: 20700 g
 * Bedarf für 14 Tage: 289800 g
 * Bedarf für 14 Tage: 289.8 kg
 * Restvorrat: 210200 g
 * Wert der Nahrung: 1304.10 Credits
 *
 * Vollständige Versorgungstage: 24
 * Restnahrung danach: 3200 g
 *
 * Neuer Tagesbedarf: 22950 g
 * Neuer Tagesbedarf: 22.95 kg
 *
 * BONUS:
 *
 * Berechne, um wie viel Prozent der tägliche
 * Nahrungsbedarf durch die neuen Personen gestiegen ist.
 *
 * Lernziel:
 * EVA-Prinzip, Konstanten, Datentypen, Rechenoperatoren,
 * Modulo, Zuweisungsoperatoren, BigDecimal
 *
 * ============================================================
 * KAPITEL 6 - THE FINAL OUTBREAK
 * ============================================================
 *
 * MISSION 09 - OPERATION LAST HOPE
 *
 * Schwierigkeit: 5/5
 * Belohnung: 1000 XP
 * Klassenname: OperationLastHope
 *
 * > WARNING!
 * > ZOMBIE HORDE DETECTED.
 * > BUNKER EVACUATION REQUIRED.
 *
 * Ein Funkspruch erreicht Bunker 13.
 *
 * Im Norden befindet sich eine sichere Siedlung.
 * Ein Rettungskonvoi ist auf dem Weg.
 *
 * Du hast nur noch wenige Stunden, um die Vorräte,
 * Überlebenden und Transportmittel zu koordinieren.
 *
 * Jetzt musst du alles anwenden, was du gelernt hast.
 *
 * ------------------------------------------------------------
 * PHASE 1 - INITIALIZE SURVIVAL SYSTEM
 * ------------------------------------------------------------
 *
 * Stammdaten:
 *
 * - Codename: Root
 * - Bunkername: Bunker 13
 * - Missionsname: Last Hope
 * - Missions-ID: 2087000098765
 * - Sicherheitsbereich: S
 * - Überlebenslevel: 10
 * - Erfahrungspunkte: 2500
 * - Außentemperatur: -4.5 Grad
 * - Notfallmodus: true
 * - Evakuierung abgeschlossen: false
 *
 * Personenbestand:
 *
 * - Erwachsene: 20
 * - Jugendliche: 10
 * - Kinder: 6
 * - Maximale Bunkerkapazität: 60
 *
 * Ressourcen:
 *
 * - Nahrungsvorrat: 200000 Gramm
 * - Wasservorrat: 300000 Milliliter
 * - Transportfahrzeuge: 3
 * - Sitzplätze pro Fahrzeug: 8
 * - Energiereserve: 500 Einheiten
 * - Gerettete Personen: 0
 * - Evakuierte Personen: 0
 * - Budget: 2000.00 Credits
 *
 * Aufgaben:
 *
 * 1. Speichere alle Werte in passenden Datentypen.
 * 2. Verwende final für unveränderliche Werte.
 * 3. Berechne die Gesamtanzahl aller Personen.
 * 4. Berechne die freien Plätze im Bunker.
 * 5. Gib den vollständigen Ausgangsstatus aus.
 *
 * Kontrollwerte:
 *
 * Personen im Bunker: 36
 * Freie Plätze: 24
 *
 * ------------------------------------------------------------
 * PHASE 2 - THE RESCUE MISSION
 * ------------------------------------------------------------
 *
 * > SURVIVORS DETECTED.
 * > RESCUE TEAM RETURNING.
 *
 * Deine Gruppe rettet weitere Menschen.
 *
 * - 8 Erwachsene
 * - 4 Jugendliche
 * - 2 Kinder
 *
 * Aufgaben:
 *
 * 1. Aktualisiere alle Personengruppen.
 * 2. Berechne die Anzahl geretteter Personen.
 * 3. Berechne die neue Gesamtanzahl.
 * 4. Berechne die verbleibenden freien Bunkerplätze.
 * 5. Die Rettungsmission verbraucht 75 Energieeinheiten.
 * 6. Aktualisiere die Energiereserve.
 *
 * Kontrollwerte:
 *
 * Gerettete Personen: 14
 * Erwachsene: 28
 * Jugendliche: 14
 * Kinder: 8
 * Personen insgesamt: 50
 * Freie Bunkerplätze: 10
 * Energiereserve: 425
 *
 * ------------------------------------------------------------
 * PHASE 3 - FOOD AND WATER
 * ------------------------------------------------------------
 *
 * Alle Überlebenden benötigen Nahrung und Wasser.
 *
 * Fiktive tägliche Nahrungsrationen:
 *
 * - Erwachsene: 750 Gramm
 * - Jugendliche: 600 Gramm
 * - Kinder: 400 Gramm
 *
 * Fiktive tägliche Wasserration:
 *
 * - Pro Person: 2500 Milliliter
 *
 * Aufgaben:
 *
 * 1. Berechne den Nahrungsbedarf jeder Personengruppe.
 * 2. Berechne den gesamten täglichen Nahrungsbedarf.
 * 3. Berechne den täglichen Wasserbedarf.
 * 4. Ziehe den Tagesbedarf von beiden Vorräten ab.
 * 5. Eine Lieferung bringt 50000 Gramm Nahrung.
 * 6. Die Lieferung enthält außerdem 100000 ml Wasser.
 * 7. Aktualisiere beide Vorräte.
 * 8. Rechne die Vorräte in Kilogramm und Liter um.
 *
 * Kontrollwerte:
 *
 * Tagesbedarf Erwachsene: 21000 g
 * Tagesbedarf Jugendliche: 8400 g
 * Tagesbedarf Kinder: 3200 g
 *
 * Gesamter Nahrungsbedarf: 32600 g
 * Gesamter Wasserbedarf: 125000 ml
 *
 * Nahrung nach Verbrauch: 167400 g
 * Wasser nach Verbrauch: 175000 ml
 *
 * Nahrung nach Lieferung: 217400 g
 * Wasser nach Lieferung: 275000 ml
 *
 * Nahrungsvorrat: 217.4 kg
 * Wasservorrat: 275.0 Liter
 *
 * ------------------------------------------------------------
 * PHASE 4 - THE FINAL SUPPLY DROP
 * ------------------------------------------------------------
 *
 * Vor der Evakuierung müssen zusätzliche
 * Ausrüstungsgegenstände gekauft werden.
 *
 * Einkaufsliste:
 *
 * - 10 Erste-Hilfe-Sets zu jeweils 24.99 Credits
 * - 8 Rucksäcke zu jeweils 39.95 Credits
 * - 12 Wasserfilter zu jeweils 12.50 Credits
 * - 6 Taschenlampen zu jeweils 14.95 Credits
 *
 * Zusätzlich:
 *
 * - Fahrzeugwartung: 250.00 Credits
 * - Unterstützung durch ein anderes Lager: 500.00 Credits
 *
 * Aufgaben:
 *
 * 1. Berechne die Kosten jeder Produktart.
 * 2. Berechne die gesamten Einkaufskosten.
 * 3. Addiere die Fahrzeugwartung.
 * 4. Ziehe sämtliche Ausgaben vom Budget ab.
 * 5. Addiere die finanzielle Unterstützung.
 *
 * Verwende BigDecimal für sämtliche Geldbeträge.
 *
 * Kontrollwerte:
 *
 * Erste-Hilfe-Sets: 249.90 Credits
 * Rucksäcke: 319.60 Credits
 * Wasserfilter: 150.00 Credits
 * Taschenlampen: 89.70 Credits
 *
 * Einkaufskosten: 809.20 Credits
 * Gesamtausgaben: 1059.20 Credits
 * Budget vor Unterstützung: 940.80 Credits
 * Budget nach Unterstützung: 1440.80 Credits
 *
 * ------------------------------------------------------------
 * PHASE 5 - THE EVACUATION
 * ------------------------------------------------------------
 *
 * > EVACUATION CONVOY ARRIVED.
 * > PREPARING TRANSPORT.
 *
 * Drei Transportfahrzeuge stehen zur Verfügung.
 * Jedes Fahrzeug besitzt acht Plätze.
 *
 * Aufgaben:
 *
 * 1. Berechne die gesamte Transportkapazität
 *    pro gemeinsamer Fahrt aller Fahrzeuge.
 *
 * 2. Berechne mit Ganzzahlendivision, wie viele
 *    vollständig besetzte gemeinsame Fahrten möglich sind.
 *
 * 3. Berechne mit Modulo, wie viele Personen
 *    danach noch transportiert werden müssen.
 *
 * 4. Plane für die übrigen Personen eine zusätzliche Fahrt.
 *
 * 5. Führe die Evakuierung rechnerisch durch:
 *
 *    Erste Fahrt: 24 Personen
 *    Zweite Fahrt: 24 Personen
 *    Dritte Fahrt: verbleibende Personen
 *
 * 6. Aktualisiere nach jeder Fahrt die Anzahl
 *    der Personen im Bunker und der Evakuierten.
 *
 * 7. Jede gemeinsame Fahrt verbraucht
 *    60 virtuelle Energieeinheiten.
 *
 * 8. Eine mobile Versorgungseinheit liefert
 *    zusätzlich 100 Energieeinheiten.
 *
 * 9. Du erhältst 1500 Erfahrungspunkte.
 *
 * 10. Ein Missionsbonus verdoppelt deine gesamten XP.
 *
 * 11. Dein Überlebenslevel steigt um 1.
 *
 * 12. Du erhältst 750.50 Credits als Belohnung.
 *
 * 13. Setze den Notfallmodus auf false.
 *
 * 14. Setze Evakuierung abgeschlossen auf true.
 *
 * Kontrollwerte:
 *
 * Transportkapazität: 24 Personen
 * Vollständig besetzte gemeinsame Fahrten: 2
 * Übrige Personen: 2
 * Benötigte gemeinsame Fahrten insgesamt: 3
 *
 * Personen im Bunker nach Fahrt 1: 26
 * Personen im Bunker nach Fahrt 2: 2
 * Personen im Bunker nach Fahrt 3: 0
 *
 * Evakuierte Personen: 50
 * Energiereserve: 345
 * Erfahrungspunkte: 8000
 * Überlebenslevel: 11
 * Budget: 2191.30 Credits
 *
 * ------------------------------------------------------------
 * PHASE 6 - THE FINAL REPORT
 * ------------------------------------------------------------
 *
 * Erstelle eine vollständige Konsolenausgabe.
 *
 * Erwartete Endausgabe:
 *
 * ========================================
 *          Z O M B I E  O U T B R E A K
 *             OPERATION LAST HOPE
 * ========================================
 *
 * > SURVIVAL PROTOCOL COMPLETE.
 *
 * Codename: Root
 * Überlebenslevel: 11
 * Erfahrungspunkte: 8000
 *
 * === SURVIVOR STATUS ===
 *
 * Ursprüngliche Überlebende: 36
 * Zusätzlich gerettete Personen: 14
 * Evakuierte Personen: 50
 * Verbliebene Personen im Bunker: 0
 *
 * === RESOURCES ===
 *
 * Nahrungsvorrat: 217.4 kg
 * Wasservorrat: 275.0 Liter
 * Energiereserve: 345
 *
 * === TRANSPORT ===
 *
 * Fahrzeuge: 3
 * Transportkapazität: 24
 * Durchgeführte gemeinsame Fahrten: 3
 *
 * === FINANCIAL STATUS ===
 *
 * Startbudget: 2000.00 Credits
 * Gesamtausgaben: 1059.20 Credits
 * Gesamte Einnahmen: 1250.50 Credits
 * Restbudget: 2191.30 Credits
 *
 * === MISSION STATUS ===
 *
 * Notfallmodus: false
 * Evakuierung abgeschlossen: true
 *
 * > ALL SURVIVORS EVACUATED.
 * > HUMANITY STILL HAS A CHANCE.
 *
 * ========================================
 *            MISSION COMPLETE
 * ========================================
 *
 * ============================================================
 * NIGHTMARE MODE - 28 DAYS LATER
 * ============================================================
 *
 * Schwierigkeit: 5/5+
 * Belohnung: 500 zusätzliche XP
 *
 * Die Überlebenden haben eine sichere Siedlung erreicht.
 * Doch das Abenteuer ist noch lange nicht vorbei.
 *
 * Ergänze deinen OperationLastHope-Code.
 *
 * Die verbliebenen Vorräte werden in die Siedlung gebracht.
 * Dort leben nun alle 50 evakuierten Personen.
 *
 * Aufgaben:
 *
 * 1. Berechne die prozentuale Auslastung des Bunkers
 *    unmittelbar vor der Evakuierung.
 *
 * 2. Berechne den prozentualen Anteil der Erwachsenen.
 *
 * 3. Berechne den prozentualen Anteil der Jugendlichen.
 *
 * 4. Berechne den prozentualen Anteil der Kinder.
 *
 * 5. Berechne, wie viel Prozent der ursprünglichen
 *    Energiereserve noch vorhanden sind.
 *
 * 6. Berechne, für wie viele vollständige Tage
 *    der verbleibende Nahrungsvorrat ausreicht.
 *
 * 7. Berechne die danach verbleibende Nahrung.
 *
 * 8. Berechne, für wie viele vollständige Tage
 *    der verbleibende Wasservorrat ausreicht.
 *
 * 9. Berechne das danach verbleibende Wasser.
 *
 * 10. Berechne den Nahrungsbedarf für 28 Tage.
 *
 * 11. Berechne, wie viel zusätzliche Nahrung
 *     für diesen Zeitraum benötigt wird.
 *
 * 12. Ein Sponsor bietet Nahrung für 2.50 Credits
 *     pro Kilogramm an.
 *
 * 13. Berechne die zusätzlichen Nahrungskosten
 *     mit BigDecimal.
 *
 * 14. Berechne das verbleibende Budget.
 *
 * Kontrollwerte:
 *
 * Bunkerauslastung: ca. 83.33 %
 * Anteil Erwachsene: 56.0 %
 * Anteil Jugendliche: 28.0 %
 * Anteil Kinder: 16.0 %
 * Verbleibende Energiereserve: 69.0 %
 *
 * Vollständige Nahrungstage: 6
 * Restnahrung: 21800 g
 *
 * Vollständige Wassertage: 2
 * Restwasser: 25000 ml
 *
 * Nahrungsbedarf für 28 Tage: 912.8 kg
 * Zusätzlich benötigte Nahrung: 695.4 kg
 * Bestellkosten: 1738.50 Credits
 * Verbleibendes Budget: 452.80 Credits
 *
 * ============================================================
 * SECRET MISSION - THE LOST LABORATORY
 * ============================================================
 *
 * Schwierigkeit: 5/5+
 * Belohnung: 250 zusätzliche XP
 * Klassenname: LaborGeheimnis
 *
 * In einem verlassenen Forschungslabor entdeckst du
 * ein altes Datenterminal.
 *
 * Auf einem Zettel steht eine mysteriöse Rätselzahl:
 *
 *                    7398
 *
 * Zerlege die Zahl ausschließlich mithilfe von
 * Ganzzahlendivision und Modulo in ihre einzelnen Ziffern.
 *
 * Aufgaben:
 *
 * 1. Ermittle die erste Ziffer.
 * 2. Ermittle die zweite Ziffer.
 * 3. Ermittle die dritte Ziffer.
 * 4. Ermittle die vierte Ziffer.
 * 5. Berechne die Quersumme.
 * 6. Berechne das Produkt aller Ziffern.
 * 7. Setze die Ziffern in umgekehrter Reihenfolge
 *    wieder zu einer ganzen Zahl zusammen.
 *
 * Keine Strings zur Zerlegung verwenden.
 * Keine Arrays verwenden.
 * Keine Schleifen verwenden.
 *
 * Kontrollwerte:
 *
 * Erste Ziffer: 7
 * Zweite Ziffer: 3
 * Dritte Ziffer: 9
 * Vierte Ziffer: 8
 * Quersumme: 27
 * Produkt: 1512
 * Umgekehrte Zahl: 8937
 *
 * Lernziel:
 * Ganzzahlendivision, Modulo, mathematisches Denken
 *
 * ============================================================
 *                   SURVIVAL MISSION LOG
 * ============================================================
 *
 * [ ] 01 - UeberlebenderProfil           100 XP
 * [ ] 02 - BunkerVorrat                  150 XP
 * [ ] 03 - BeuteVerteilung               200 XP
 * [ ] 04 - ZombieSimulation              250 XP
 * [ ] 05 - RessourcenLager               300 XP
 * [ ] 06 - UeberlebendenVerwaltung       350 XP
 * [ ] 07 - ApokalypseHaendler            500 XP
 * [ ] 08 - BunkerVersorgung              600 XP
 * [ ] 09 - OperationLastHope            1000 XP
 * [ ] Nightmare Mode                     500 XP
 * [ ] Secret Mission                     250 XP
 *
 * Abgeschlossene Missionen: 0 / 11
 * Gesammelte Erfahrungspunkte: 0 / 4200 XP
 *
 * ============================================================
 *                      SURVIVOR RANKS
 * ============================================================
 *
 *    0 XP - Fresh Spawn
 *  250 XP - Scavenger
 *  700 XP - Survivor
 * 1350 XP - Bunker Guardian
 * 1850 XP - Wasteland Engineer
 * 2450 XP - Apocalypse Veteran
 * 3450 XP - Last Hope
 * 3950 XP - Nightmare Survivor
 * 4200 XP - Legend of the Wasteland
 *
 * ============================================================
 *                      JAVA SKILL TREE
 * ============================================================
 *
 * [ ] EVA-Prinzip
 * [ ] String
 * [ ] byte
 * [ ] short
 * [ ] int
 * [ ] long
 * [ ] float
 * [ ] double
 * [ ] char
 * [ ] boolean
 * [ ] final
 * [ ] Addition
 * [ ] Subtraktion
 * [ ] Multiplikation
 * [ ] Ganzzahlendivision
 * [ ] Gleitkommadivision
 * [ ] Modulo
 * [ ] Operatorenreihenfolge
 * [ ] Zuweisungsoperatoren
 * [ ] Inkrement
 * [ ] Dekrement
 * [ ] Präfix und Postfix
 * [ ] BigDecimal
 * [ ] Konsolenausgabe
 *
 * ============================================================
 *
 *                       _______
 *                     /         \
 *                    |  X     X  |
 *                    |     ^     |
 *                    |   _____   |
 *                     \  |_|_|  /
 *                      |_______|
 *
 *                    ZOMBIE OUTBREAK
 *
 *                  THE WORLD IS DEAD.
 *                   YOUR CODE IS NOT.
 *
 *                     STAY ALIVE.
 *                     KEEP CODING.
 *
 * ============================================================
 */
}
