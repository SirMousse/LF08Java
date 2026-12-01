package tag02.uebungen.operatoren;

public class Abenteuer {
    /*
 * ============================================================
 *          JAVA QUEST - DIE CHRONIKEN VON BYTEHAVEN
 * ============================================================
 *
 * Du bist ein junger Code-Magier im Königreich Bytehaven.
 * Ein uralter Bug namens NullPointer bedroht die gesamte Welt.
 * Um ihn zu besiegen, musst du deine Programmierkünste
 * verbessern und verschiedene Abenteuer bestehen.
 *
 * SPIELREGELN:
 *
 * - Erstelle für jede Quest eine eigene Java-Klasse.
 * - Verwende das Package tag02.
 * - Arbeite nach dem EVA-Prinzip.
 * - Verwende sinnvolle Variablennamen.
 * - Verwende passende Datentypen.
 * - Verwende final für Konstanten.
 * - Gib deine Ergebnisse mit System.out.println() aus.
 * - Keine Schleifen, Arrays, Scanner oder If-Abfragen notwendig.
 *
 * ============================================================
 * KAPITEL 1 - DER LEHRLING
 * ============================================================
 *
 * QUEST 1 - Erstelle deinen Helden
 * Schwierigkeit: 1/5
 * Belohnung: 100 XP
 * Klassenname: HeldenErstellung
 *
 * Bevor du deine Reise beginnst, benötigst du einen Charakter.
 *
 * Speichere folgende Eigenschaften in passenden Datentypen:
 *
 * - Name: ShadowByte
 * - Alter: 24
 * - Gewicht: 78.5 kg
 * - Gildenrang: S
 * - Magier: true
 * - Level: 1
 * - Gold: 150
 *
 * Gib anschließend alle Eigenschaften in der Konsole aus.
 *
 * BONUS:
 * Erfinde weitere Charaktereigenschaften, für die du
 * byte, short, long und float verwendest.
 *
 * Lernziel:
 * String, int, double, char, boolean, byte, short, long, float
 *
 * ------------------------------------------------------------
 *
 * QUEST 2 - Der Alchemist
 * Schwierigkeit: 1/5
 * Belohnung: 150 XP
 * Klassenname: ManaRechner
 *
 * Der Alchemist benötigt deine Hilfe bei der Herstellung
 * von magischen Manatränken.
 *
 * Gegeben:
 *
 * - Anzahl der Manatränke: 8
 * - Mana pro Trank: 250 ml
 * - 1000 ml entsprechen einem Liter.
 *
 * Aufgaben:
 *
 * 1. Berechne die gesamte Manamenge in Millilitern.
 * 2. Rechne die gesamte Manamenge in Liter um.
 * 3. Verwende eine Konstante für die Umrechnung.
 * 4. Gib alle Werte in der Konsole aus.
 *
 * Kontrollwerte:
 *
 * Gesamtmenge in ml: 2000
 * Gesamtmenge in Liter: 2.0
 *
 * Lernziel:
 * EVA-Prinzip, int, double, final, Multiplikation, Division
 *
 * ============================================================
 * KAPITEL 2 - DIE REISE BEGINNT
 * ============================================================
 *
 * QUEST 3 - Der Schatz der Goblins
 * Schwierigkeit: 2/5
 * Belohnung: 200 XP
 * Klassenname: SchatzVerteilung
 *
 * Deine Gruppe hat eine versteckte Schatztruhe entdeckt.
 * Nun muss das Gold gerecht verteilt werden.
 *
 * Gegeben:
 *
 * - Goldmünzen: 157
 * - Abenteurer: 6
 *
 * Aufgaben:
 *
 * 1. Berechne, wie viele ganze Goldmünzen jeder erhält.
 * 2. Berechne, wie viele Goldmünzen übrig bleiben.
 * 3. Berechne die Verteilung mit einer Gleitkommadivision.
 * 4. Dividiere zwei int-Werte und speichere das Ergebnis
 *    in einer double-Variable.
 * 5. Erkläre den Unterschied zwischen Aufgabe 3 und 4
 *    in einem eigenen Kommentar.
 *
 * Kontrollwerte:
 *
 * Gold pro Abenteurer: 26
 * Übriges Gold: 1
 * Gleitkommadivision: 26.166666666666668
 * Ganzzahlig berechneter double: 26.0
 *
 * Lernziel:
 * Ganzzahlendivision, Gleitkommadivision, Modulo
 *
 * ------------------------------------------------------------
 *
 * QUEST 4 - Die Schadensformel
 * Schwierigkeit: 2/5
 * Belohnung: 250 XP
 * Klassenname: SchadensRechner
 *
 * Ein wildes Monster versperrt dir den Weg.
 * Berechne den Schaden deiner verschiedenen Angriffe.
 *
 * Gegeben:
 *
 * - Grundschaden: 20
 * - Waffenschaden: 15
 * - Schadensmultiplikator: 3
 * - Gegnerrüstung: 10
 *
 * Aufgaben:
 *
 * 1. Berechne folgenden Angriff:
 *    Grundschaden + Waffenschaden * Multiplikator
 *
 * 2. Berechne folgenden Angriff:
 *    (Grundschaden + Waffenschaden) * Multiplikator
 *
 * 3. Berechne folgenden Angriff:
 *    (Grundschaden + Waffenschaden) * Multiplikator
 *    - Gegnerrüstung
 *
 * 4. Berechne zusätzlich folgende Formel:
 *    120 / 4 * 2 + 10 - 5
 *
 * 5. Gib alle Ergebnisse aus.
 *
 * Kontrollwerte:
 *
 * Angriff 1: 65
 * Angriff 2: 105
 * Angriff 3: 95
 * Zusatzformel: 65
 *
 * BONUS:
 * Erkläre, warum Angriff 1 und Angriff 2 unterschiedliche
 * Ergebnisse liefern.
 *
 * Lernziel:
 * Operatorenreihenfolge, Klammern, Punkt vor Strich
 *
 * ============================================================
 * KAPITEL 3 - DIE GILDE DER PROGRAMMIERER
 * ============================================================
 *
 * QUEST 5 - Das magische Inventar
 * Schwierigkeit: 3/5
 * Belohnung: 300 XP
 * Klassenname: MagischesInventar
 *
 * Während deiner Reise verändert sich dein Goldbestand.
 *
 * Startgold: 500
 *
 * Führe folgende Ereignisse nacheinander aus:
 *
 * 1. Du findest 250 Goldmünzen.          (+=)
 * 2. Du kaufst ein Schwert für 180 Gold. (-=)
 * 3. Ein Zauber verdoppelt dein Gold.    (*=)
 * 4. Ein Dieb stiehlt die Hälfte.       (/=)
 * 5. Du findest eine einzelne Münze.    (++)
 * 6. Du verlierst eine einzelne Münze.   (--)
 *
 * Gib nach jedem Ereignis deinen aktuellen Goldbestand aus.
 *
 * Kontrollwerte:
 *
 * Startgold: 500
 * Nach Schatzfund: 750
 * Nach Schwertkauf: 570
 * Nach Zauber: 1140
 * Nach Diebstahl: 570
 * Nach Münzfund: 571
 * Nach Münzverlust: 570
 *
 * BONUS:
 * Verteile das restliche Gold auf 8 Gildenmitglieder.
 * Ermittle mit %= den verbleibenden Rest.
 *
 * Kontrollwert Bonus: 2
 *
 * Lernziel:
 * Zuweisungsoperatoren, Inkrement, Dekrement
 *
 * ------------------------------------------------------------
 *
 * QUEST 6 - Der Aufstieg zum Großmeister
 * Schwierigkeit: 3/5
 * Belohnung: 350 XP
 * Klassenname: LevelSystem
 *
 * Dein Charakter sammelt Erfahrungspunkte und steigt im
 * Level auf. Doch nicht jedes Abenteuer endet erfolgreich.
 *
 * Startwerte:
 *
 * - Level: 1
 * - Erfahrungspunkte: 0
 *
 * Ereignisse:
 *
 * 1. Du besiegst einen Schleim und erhältst 120 XP.
 * 2. Du besiegst einen Goblin und erhältst 180 XP.
 * 3. Du steigst ein Level auf.
 * 4. Du besiegst einen Boss und erhältst 500 XP.
 * 5. Ein magischer Bonus verdoppelt deine gesamten XP.
 * 6. Eine Todesstrafe kostet dich 150 XP.
 * 7. Ein Fluch verringert dein Level um 1.
 *
 * Verwende möglichst kurze Zuweisungsoperatoren sowie
 * Inkrement und Dekrement.
 *
 * Gib nach jedem Ereignis die veränderten Werte aus.
 *
 * Kontrollwerte am Ende:
 *
 * Level: 1
 * Erfahrungspunkte: 1450
 *
 * GEHEIME ZUSATZAUFGABE:
 *
 * Untersuche den Unterschied zwischen:
 *
 * System.out.println(level++);
 * System.out.println(++level);
 *
 * Setze das Level vor jedem Versuch auf denselben Wert.
 * Erkläre den Unterschied in einem Kommentar.
 *
 * Lernziel:
 * Zuweisungsoperatoren, Präfix und Postfix
 *
 * ============================================================
 * KAPITEL 4 - DIE WIRTSCHAFT VON BYTEHAVEN
 * ============================================================
 *
 * QUEST 7 - Der zwielichtige Händler
 * Schwierigkeit: 4/5
 * Belohnung: 500 XP
 * Klassenname: MagischerHaendler
 *
 * Ein Händler bietet dir seltene Gegenstände an.
 * Er akzeptiert keine Rundungsfehler bei Geldbeträgen!
 *
 * Verwende BigDecimal für sämtliche Geldbeträge.
 * Importiere dafür java.math.BigDecimal.
 *
 * Startguthaben: 100.00 Gold
 *
 * Einkaufsliste:
 *
 * - 5 Heiltränke zu jeweils 2.99 Gold
 * - 3 Manatränke zu jeweils 1.49 Gold
 * - 1 magisches Schwert für 19.99 Gold
 *
 * Aufgaben:
 *
 * 1. Berechne die Gesamtkosten der Heiltränke.
 * 2. Berechne die Gesamtkosten der Manatränke.
 * 3. Berechne die Kosten des gesamten Einkaufs.
 * 4. Ziehe die Kosten vom Startguthaben ab.
 * 5. Teile das verbleibende Guthaben durch zwei.
 * 6. Gib alle Ergebnisse in der Konsole aus.
 *
 * Verwende folgende BigDecimal-Methoden:
 *
 * - add()
 * - subtract()
 * - multiply()
 * - divide()
 *
 * Kontrollwerte:
 *
 * Heiltränke: 14.95
 * Manatränke: 4.47
 * Schwert: 19.99
 * Gesamtkosten: 39.41
 * Restguthaben: 60.59
 * Geteiltes Guthaben: 30.295
 *
 * BONUS:
 *
 * Berechne 0.1 + 0.2 einmal mit double und einmal
 * mit BigDecimal.
 *
 * Vergleiche beide Ergebnisse und erkläre den Unterschied.
 *
 * Lernziel:
 * BigDecimal, exakte Dezimalberechnungen, Methoden
 *
 * ============================================================
 * KAPITEL 5 - DIE VERSORGUNG DER DRACHEN
 * ============================================================
 *
 * QUEST 8 - Der Drachenzüchter
 * Schwierigkeit: 4/5
 * Belohnung: 600 XP
 * Klassenname: DrachenFutterRechner
 *
 * Der König hat dich zum Verwalter seiner Drachenstation
 * ernannt. Deine Aufgabe ist es, die Versorgung aller
 * Drachen sicherzustellen.
 *
 * Gegeben:
 *
 * - Feuerdrachen: 4
 * - Eisdrachen: 3
 * - Schattendrachen: 2
 *
 * Täglicher Futterbedarf pro Drache:
 *
 * - Feuerdrache: 12.5 kg
 * - Eisdrache: 8.5 kg
 * - Schattendrache: 15.0 kg
 *
 * Weitere Informationen:
 *
 * - Futtervorrat: 1000 kg
 * - Futterpreis pro kg: 2.40 Gold
 * - Eine Woche hat 7 Tage.
 * - Ein Kilogramm entspricht 1000 Gramm.
 *
 * Aufgaben:
 *
 * 1. Berechne die Gesamtanzahl aller Drachen.
 * 2. Berechne den Tagesbedarf jeder Drachenart.
 * 3. Berechne den gesamten täglichen Futterbedarf.
 * 4. Berechne den Futterbedarf für eine Woche.
 * 5. Rechne den Wochenbedarf in Gramm um.
 * 6. Ziehe den Wochenbedarf vom Futtervorrat ab.
 * 7. Berechne die wöchentlichen Futterkosten.
 *    Verwende hierfür BigDecimal.
 * 8. Ein neuer Feuerdrache schlüpft.
 *    Erhöhe die Anzahl der Feuerdrachen mit ++.
 * 9. Berechne den neuen täglichen Futterbedarf.
 *
 * Verwende Konstanten für unveränderliche Werte.
 * Beachte das EVA-Prinzip.
 *
 * Kontrollwerte:
 *
 * Anzahl Drachen: 9
 * Tagesbedarf Feuerdrachen: 50.0 kg
 * Tagesbedarf Eisdrachen: 25.5 kg
 * Tagesbedarf Schattendrachen: 30.0 kg
 * Gesamter Tagesbedarf: 105.5 kg
 * Wochenbedarf: 738.5 kg
 * Wochenbedarf in Gramm: 738500.0 g
 * Restvorrat: 261.5 kg
 * Wochenkosten: 1772.40 Gold
 * Neuer Tagesbedarf: 118.0 kg
 *
 * BONUS:
 *
 * Berechne, für wie viele vollständige Tage der
 * ursprüngliche Futtervorrat bei 9 Drachen ausreicht.
 * Berechne außerdem, wie viel Futter danach übrig bleibt.
 *
 * Lernziel:
 * EVA-Prinzip, Konstanten, Datentypen, Rechenoperatoren,
 * Zuweisungsoperatoren, BigDecimal
 *
 * ============================================================
 * KAPITEL 6 - DER ENDBOSS
 * ============================================================
 *
 * QUEST 9 - NullPointer, der Weltenzerstörer
 * Schwierigkeit: 5/5
 * Belohnung: 1000 XP
 * Klassenname: EndbossKampf
 *
 * Du hast die letzte Festung erreicht.
 * NullPointer wartet bereits auf dich.
 *
 * Jetzt musst du alles anwenden, was du bisher gelernt hast.
 *
 * DEINE STARTWERTE:
 *
 * - Heldenname: ShadowByte
 * - Charakterklasse: Code-Magier
 * - Gildenrang: S
 * - Lebenspunkte: 150
 * - Mana: 100
 * - Level: 10
 * - Grundschaden: 25
 * - Waffenschaden: 15
 * - Kritischer Schadensmultiplikator: 2.5
 * - Gold: 250.00
 * - Heiltränke: 3
 * - Legendärer Held: true
 *
 * WERTE DES BOSSES:
 *
 * - Name: NullPointer
 * - Lebenspunkte: 250
 * - Rüstung: 10
 *
 * KAMPFABLAUF:
 *
 * RUNDE 1:
 *
 * Du greifst den Boss mit einem normalen Angriff an.
 *
 * Schaden:
 * Grundschaden + Waffenschaden - Boss-Rüstung
 *
 * Ziehe den Schaden von den Lebenspunkten des Bosses ab.
 *
 * RUNDE 2:
 *
 * Der Boss greift dich an und verursacht 45 Schaden.
 * Ziehe den Schaden von deinen Lebenspunkten ab.
 *
 * RUNDE 3:
 *
 * Du benutzt einen Heiltrank.
 * Ein Heiltrank regeneriert 30 Lebenspunkte.
 * Verringere die Anzahl deiner Heiltränke um 1.
 *
 * RUNDE 4:
 *
 * Du wirkst einen kritischen Angriff.
 *
 * Schaden:
 * (Grundschaden + Waffenschaden) * kritischer Multiplikator
 * - Boss-Rüstung
 *
 * Der Angriff verbraucht zusätzlich 35 Mana.
 *
 * RUNDE 5:
 *
 * Der Boss entfesselt einen mächtigen Angriff.
 * Du verlierst weitere 60 Lebenspunkte.
 *
 * RUNDE 6:
 *
 * Du wirkst deinen finalen Zauber.
 *
 * - Schaden: 150
 * - Manakosten: 50
 *
 * Dieser Zauber ignoriert die Rüstung des Bosses.
 *
 * RUNDE 7:
 *
 * Der Boss ist besiegt!
 *
 * - Erhöhe dein Level um 1.
 * - Du erhältst 175.50 Gold als Belohnung.
 * - Verwende BigDecimal für die Goldberechnung.
 *
 * RUNDE 8:
 *
 * Du kehrst in die Stadt zurück.
 * Kaufe zwei Heiltränke für jeweils 12.99 Gold.
 *
 * - Berechne die Kosten mit BigDecimal.
 * - Ziehe die Kosten von deinem Gold ab.
 * - Erhöhe die Anzahl deiner Heiltränke.
 *
 * AUSGABE:
 *
 * Gib nach jeder Runde die veränderten Werte aus.
 * Erstelle anschließend eine vollständige Statusübersicht.
 *
 * Erwartete Endausgabe:
 *
 * ========================================
 *          NULLPOINTER BESIEGT
 * ========================================
 *
 * Held: ShadowByte
 * Klasse: Code-Magier
 * Gildenrang: S
 *
 * Level: 11
 * Lebenspunkte: 75
 * Mana: 15
 * Heiltränke: 4
 * Gold: 399.52
 *
 * Boss-Lebenspunkte: -20.0
 * Legendärer Held: true
 *
 * ========================================
 *          QUEST ABGESCHLOSSEN
 * ========================================
 *
 * HARDCORE-BONUS:
 *
 * 1. Berechne, wie viel Prozent deiner ursprünglichen
 *    Lebenspunkte noch vorhanden sind.
 *
 * 2. Berechne, wie viel Prozent deines ursprünglichen
 *    Manas noch vorhanden sind.
 *
 * 3. Berechne den gesamten verursachten Schaden.
 *
 * 4. Berechne den durchschnittlichen Schaden pro Angriff.
 *
 * 5. Berechne, wie viele Heiltränke du dir mit deinem
 *    verbleibenden Gold theoretisch kaufen könntest.
 *
 * Kontrollwerte für Bonus 1 bis 4:
 *
 * Verbleibende Lebenspunkte: 50.0 %
 * Verbleibendes Mana: 15.0 %
 * Gesamtschaden: 270.0
 * Durchschnittlicher Schaden: 90.0
 *
 * ============================================================
 *                    PERSÖNLICHES QUESTLOG
 * ============================================================
 *
 * [ ] Quest 1 - HeldenErstellung          100 XP
 * [ ] Quest 2 - ManaRechner               150 XP
 * [ ] Quest 3 - SchatzVerteilung          200 XP
 * [ ] Quest 4 - SchadensRechner           250 XP
 * [ ] Quest 5 - MagischesInventar         300 XP
 * [ ] Quest 6 - LevelSystem               350 XP
 * [ ] Quest 7 - MagischerHaendler         500 XP
 * [ ] Quest 8 - DrachenFutterRechner      600 XP
 * [ ] Quest 9 - EndbossKampf             1000 XP
 *
 * Gesammelte Erfahrungspunkte: 0 / 3450 XP
 *
 * RÄNGE:
 *
 *    0 XP - Java-Lehrling
 *  450 XP - Abenteurer
 * 1250 XP - Kampfmagier
 * 2450 XP - Großmeister
 * 3450 XP - Legendärer Code-Magier
 *
 * ============================================================
 *                    VIEL ERFOLG, ABENTEURER!
 * ============================================================
 */
}
