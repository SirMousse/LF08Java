package tag05.uebungen.schleifen;

import java.util.Scanner;

public class Tierheim {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        /*
         * =====================================================
         *          TIERHEIM 404 – HUMAN NOT FOUND
         *             THE RISE OF THE PFOTEN
         * =====================================================
         *
         * Bearbeitungszeit: 45 Minuten
         *
         * Willkommen im Tierheim "Zur wilden Pfote".
         *
         * Die bisherige Verwaltungssoftware wurde von einem
         * Hamster entwickelt, der während der Programmierung
         * permanent im Laufrad saß.
         *
         * Das erklärt zumindest die vielen Endlosschleifen.
         *
         * Die aktuelle Situation:
         *
         * - Die Hunde haben den Paketboten adoptiert.
         * - Die Kaninchen vermehren sich exponentiell.
         * - Der Papagei kennt das Administratorpasswort.
         * - Der Hamster betreibt einen illegalen Saatenhandel.
         * - Die Katzen verweigern sämtliche Arbeitsanweisungen.
         *
         * Günther, ein leicht übergewichtiger Kater,
         * hat die Geschäftsführung übernommen.
         *
         * Seine Qualifikationen:
         *
         * Schlafen:             100 Punkte
         * Fressen:             100 Punkte
         * Mitarbeiterführung:    0 Punkte
         * Selbstbewusstsein:  9000 Punkte
         *
         * Deine Mission:
         *
         * Entwickle ein Tierheim-Verwaltungssystem,
         * bevor Günther sämtliche Mitarbeiter entlässt.
         *
         * Möge die Pfote mit dir sein!
         */


        // =====================================================
        // LEVEL 1 – THE HUNGER GAMES
        // Schwierigkeit: ★☆☆☆☆ | 3 Minuten
        // =====================================================

        System.out.println("\n=== FÜTTERUNGSCOUNTDOWN ===");

        /*
         * Es ist morgens um 7 Uhr.
         *
         * Die Katzen haben seit ungefähr 12 Minuten
         * nichts gefressen und betrachten dies als
         * humanitäre Katastrophe.
         *
         * Aufgaben:
         *
         * 1. Erstelle eine while-Schleife.
         * 2. Zähle von 5 bis 1 herunter.
         * 3. Gib anschließend eine Erfolgsmeldung aus.
         *
         * Erwartete Ausgabe:
         *
         * Fütterung beginnt in: 5
         * Fütterung beginnt in: 4
         * Fütterung beginnt in: 3
         * Fütterung beginnt in: 2
         * Fütterung beginnt in: 1
         *
         * FUTTER WIRD SERVIERT!
         *
         * Günther: Endlich! Ich war kurz vor dem Verhungern.
         *
         * Letzte Mahlzeit: vor 12 Minuten.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 2 – ACCESS DENIED: NO PAWS ALLOWED
        // Schwierigkeit: ★★☆☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== ZUGANG ZUM FUTTERLAGER ===");

        /*
         * Das Futterlager wurde mit einem digitalen
         * Sicherheitssystem ausgestattet.
         *
         * Der korrekte Zugangscode lautet 4711.
         *
         * Günther versucht regelmäßig, das System zu hacken.
         * Leider besteht seine Tastatureingabe hauptsächlich
         * aus zufälligen Zeichen und Katzenhaaren.
         *
         * Aufgaben:
         *
         * 1. Frage den Benutzer nach dem Zugangscode.
         * 2. Verwende eine do-while-Schleife.
         * 3. Wiederhole die Abfrage bei falschem Code.
         * 4. Zähle die Anzahl der Anmeldeversuche.
         * 5. Gib nach erfolgreicher Anmeldung die Versuche aus.
         * 6. Bei mehr als 3 Versuchen erscheint eine Warnung.
         *
         * Beispiel:
         *
         * Zugangscode: 1234
         * ACCESS DENIED!
         *
         * Zugangscode: 42
         * Falsch! Das ist kein intergalaktisches Tierheim.
         *
         * Zugangscode: 4711
         * Zugang gewährt!
         * Benötigte Versuche: 3
         *
         * Warnung bei mehr als 3 Versuchen:
         *
         * VERDÄCHTIGE AKTIVITÄT ERKANNT!
         * Vermutlich sitzt wieder eine Katze auf der Tastatur.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 3 – ANIMAL DATABASE 2.0
        // Schwierigkeit: ★★☆☆☆ | 7 Minuten
        // =====================================================

        System.out.println("\n=== TIERREGISTRIERUNG ===");

        /*
         * Neue Tiere sind im Tierheim angekommen.
         *
         * Die alte Tierdatenbank wurde auf Papier geführt.
         * Leider hat ein Labrador die gesamte Datenbank
         * gefressen.
         *
         * Der Datenschutzbeauftragte ist begeistert.
         *
         * Aufgaben:
         *
         * 1. Frage nach der Anzahl der neuen Tiere.
         * 2. Erlaube ausschließlich Werte zwischen 1 und 20.
         * 3. Wiederhole die Abfrage bei ungültiger Anzahl.
         * 4. Erstelle ein String-Array für die Tiernamen.
         * 5. Erstelle ein zweites String-Array für die Tierarten.
         * 6. Befülle beide Arrays mit einer for-Schleife.
         * 7. Gib alle Tiere mit Namen und Tierart aus.
         *
         * Erlaubte Tierarten:
         *
         * Hund, Katze, Kaninchen, Hamster, Papagei
         *
         * Andere Tierarten müssen erneut eingegeben werden.
         * Ignoriere dabei Groß- und Kleinschreibung.
         *
         * Beispiel:
         *
         * Anzahl der Tiere: 5
         *
         * Name von Tier 1: Bello
         * Tierart: Hund
         *
         * Name von Tier 2: Günther
         * Tierart: Katze
         *
         * Name von Tier 3: Professor Mümmel
         * Tierart: Kaninchen
         *
         * Name von Tier 4: Darth Hamster
         * Tierart: Hamster
         *
         * Name von Tier 5: Kevin
         * Tierart: Papagei
         *
         * === TIERHEIMBEWOHNER ===
         *
         * Bello - Hund
         * Günther - Katze
         * Professor Mümmel - Kaninchen
         * Darth Hamster - Hamster
         * Kevin - Papagei
         *
         * Registrierung erfolgreich!
         *
         * Darth Hamster plant bereits die Weltherrschaft.
         *
         * Tipp:
         * Beide Arrays verwenden denselben Index.
         * Denke an den Zeilenumbruch nach nextInt().
         *
         * WICHTIG:
         * Beide Arrays werden in den nächsten Leveln benötigt!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 4 – FINDING GÜNTHER
        // Schwierigkeit: ★★★☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== TIERSUCHSYSTEM ===");

        /*
         * Ein Besucher möchte ein bestimmtes Tier finden.
         *
         * Die bisherige Suchfunktion bestand darin,
         * laut durch das Tierheim zu brüllen.
         *
         * Das funktionierte bei Hunden hervorragend.
         * Die Katzen haben es grundsätzlich ignoriert.
         *
         * Aufgaben:
         *
         * 1. Frage nach dem Namen des gesuchten Tieres.
         * 2. Durchsuche das Namensarray aus Level 3.
         * 3. Gib jeden überprüften Namen aus.
         * 4. Ignoriere Groß- und Kleinschreibung.
         * 5. Gib bei einem Treffer Name und Tierart aus.
         * 6. Beende die Suche sofort mit break.
         * 7. Verwende eine boolean-Variable, um zu speichern,
         *    ob das Tier gefunden wurde.
         * 8. Gib eine Fehlermeldung aus, falls das Tier
         *    nicht gefunden wurde.
         *
         * Beispiel:
         *
         * Gesuchtes Tier: günther
         *
         * Überprüfe: Bello
         * Überprüfe: Günther
         *
         * TIER GEFUNDEN!
         *
         * Name: Günther
         * Tierart: Katze
         *
         * Günther ist momentan nicht verfügbar.
         * Grund: strategischer Mittagsschlaf.
         *
         * Falls das Tier nicht gefunden wurde:
         *
         * ERROR 404: ANIMAL NOT FOUND
         *
         * Bitte überprüfen Sie Ihre Eingabe.
         * Oder schauen Sie unter dem Sofa nach.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 5 – FUTTERVERTEILUNG: MEOW CALCULATOR
        // Schwierigkeit: ★★★☆☆ | 5 Minuten
        // =====================================================

        System.out.println("\n=== FUTTERBEDARFSBERECHNUNG ===");

        /*
         * Die Tiere benötigen ihre tägliche Futterversorgung.
         *
         * Für unsere Spielsimulation gelten folgende
         * frei erfundene Futterpunkte:
         *
         * Hund:       5 Futterpunkte
         * Katze:      3 Futterpunkte
         * Kaninchen:  2 Futterpunkte
         * Hamster:    1 Futterpunkt
         * Papagei:    2 Futterpunkte
         *
         * Sonderregel:
         *
         * Günther beansprucht 10 Futterpunkte.
         * Diese ersetzen seinen normalen Bedarf.
         *
         * Die Geschäftsführung nennt das einen Managerbonus.
         *
         * Papageien erhalten ihr Futter aus einem separaten
         * Vorrat und werden bei dieser Berechnung übersprungen.
         *
         * Aufgaben:
         *
         * 1. Durchlaufe die Arrays mit einer for-Schleife.
         * 2. Überspringe Papageien mithilfe von continue.
         * 3. Ermittle den Futterbedarf anhand der Tierart.
         * 4. Berücksichtige Günthers Sonderregel.
         * 5. Ignoriere Groß- und Kleinschreibung.
         * 6. Berechne den gesamten täglichen Futterbedarf.
         * 7. Zähle die berücksichtigten Tiere.
         * 8. Zähle die separat versorgten Papageien.
         *
         * Beispiel:
         *
         * Bello benötigt 5 Futterpunkte.
         * Günther benötigt 10 Futterpunkte.
         * Professor Mümmel benötigt 2 Futterpunkte.
         * Darth Hamster benötigt 1 Futterpunkt.
         * Kevin wird separat versorgt.
         *
         * Berücksichtigte Tiere: 4
         * Separat versorgte Papageien: 1
         * Tagesbedarf: 18 Futterpunkte
         *
         * Kevin: ICH WILL EINEN KEKS!
         * Günther: Personalabteilung, bitte übernehmen.
         *
         * WICHTIG:
         * Der Tagesbedarf wird in Level 6 benötigt!
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 6 – FOOD STOCK SURVIVAL SIMULATOR
        // Schwierigkeit: ★★★★☆ | 8 Minuten
        // =====================================================

        System.out.println("\n=== FUTTERVORRATSSIMULATION ===");

        /*
         * Das Tierheim besitzt zu Beginn einen virtuellen
         * Vorrat von 200 Futterpunkten.
         *
         * Der Lieferant hat seinen LKW versehentlich
         * an einen Golden Retriever verkauft.
         *
         * Simuliere deshalb die Vorratsentwicklung.
         *
         *
         * ZUSÄTZLICHE EREIGNISSE:
         *
         * Jeden dritten Tag:
         *
         * Ein Besucher spendet 10 Futterpunkte.
         *
         * Jeden fünften Tag:
         *
         * Günther plündert heimlich das Futterlager.
         * Dadurch werden 8 zusätzliche Futterpunkte benötigt.
         *
         * Treffen beide Ereignisse am selben Tag ein,
         * müssen beide berücksichtigt werden.
         *
         *
         * AUFGABEN:
         *
         * 1. Erstelle eine Variable für 200 Futterpunkte.
         * 2. Frage nach der Anzahl der zu simulierenden Tage.
         * 3. Erlaube ausschließlich Werte zwischen 1 und 30.
         * 4. Verwende eine for-Schleife für die Simulation.
         * 5. Verwende den Tagesbedarf aus Level 5.
         * 6. Berücksichtige zuerst mögliche Futterspenden.
         * 7. Berechne anschließend den gesamten Tagesbedarf
         *    einschließlich Günthers möglicher Plünderung.
         * 8. Prüfe, ob genügend Futter vorhanden ist.
         * 9. Ziehe nur bei ausreichendem Vorrat den Bedarf ab.
         * 10. Gib nach jedem erfolgreichen Tag den Vorrat aus.
         * 11. Beende die Simulation mit break, wenn der
         *     Vorrat für den nächsten Bedarf nicht ausreicht.
         * 12. Zähle die erfolgreich versorgten Tage.
         * 13. Berechne die Summe aller erhaltenen Spenden.
         *
         * Tipp:
         * Verwende den Modulo-Operator (%).
         *
         * Beispiel bei 18 Futterpunkten Tagesbedarf:
         *
         * Tag 1 | Restbestand: 182
         * Tag 2 | Restbestand: 164
         *
         * FUTTERSPENDE: +10 Futterpunkte
         * Tag 3 | Restbestand: 156
         *
         * Tag 4 | Restbestand: 138
         *
         * Günther wurde beim Plündern erwischt!
         * Zusätzlicher Verbrauch: 8
         * Tag 5 | Restbestand: 112
         *
         * FUTTERSPENDE: +10 Futterpunkte
         * Tag 6 | Restbestand: 104
         *
         * ... usw.
         *
         * === ABSCHLIESSENDER FUTTERBERICHT ===
         *
         * Erfolgreich versorgte Tage: ...
         * Erhaltene Futterspenden: ...
         * Verbleibender Vorrat: ...
         *
         * Falls der Vorrat nicht ausreicht:
         *
         * FOOD_OUT_OF_STOCK_EXCEPTION
         *
         * Nachschub erforderlich!
         * Günther wird vorübergehend vom Lager suspendiert.
         *
         * ACHTUNG:
         * Der Vorrat darf niemals negativ werden.
         *
         * Alle Werte dienen nur der Programmierübung
         * und sind keine echten Fütterungsempfehlungen.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // LEVEL 7 – FINAL BOSS: ESCAPE FROM THE TIERHEIM
        // Schwierigkeit: ★★★★★ | 12 Minuten
        // =====================================================

        System.out.println("\n=== TIERHEIM-INSPEKTION ===");

        /*
         * Darth Hamster hat während der Mittagspause
         * einen Gefängnisausbruch organisiert.
         *
         * Mehrere Tiere haben ihre Gehege verlassen.
         *
         * Der Papagei behauptet, er habe nichts gesehen.
         * Gleichzeitig ruft er ständig:
         *
         * "OPERATION FREIHEIT WAR EIN ERFOLG!"
         *
         * Das Tierheim besteht aus 4 Abteilungen
         * mit jeweils 6 Gehegen.
         *
         * Insgesamt gibt es 24 Gehege.
         *
         *
         * BEKANNTE EREIGNISSE:
         *
         * Abteilung 1, Gehege 2:
         * Hund ausgebüxt
         *
         * Abteilung 1, Gehege 5:
         * Wassernapf leer
         *
         * Abteilung 2, Gehege 3:
         * Kaninchen ausgebüxt
         *
         * Abteilung 2, Gehege 6:
         * Gehegetür defekt
         *
         * Abteilung 3, Gehege 1:
         * Hamster ausgebüxt
         *
         * Abteilung 3, Gehege 4:
         * Wassernapf leer
         *
         * Abteilung 4, Gehege 2:
         * Gehegetür defekt
         *
         * Abteilung 4, Gehege 6:
         * Günthers privates Luxusapartment
         *
         * Alle anderen Gehege sind in Ordnung.
         *
         *
         * AUFGABEN:
         *
         * 1. Verwende zwei verschachtelte for-Schleifen.
         * 2. Durchlaufe alle Abteilungen und Gehege.
         * 3. Gib beim Betreten einer Abteilung eine Meldung aus.
         * 4. Überprüfe jedes Gehege mit Bedingungen.
         * 5. Zähle alle unauffälligen Gehege.
         * 6. Zähle die ausgebüxten Tiere.
         * 7. Zähle die leeren Wassernäpfe.
         * 8. Zähle die defekten Gehegetüren.
         * 9. Überspringe Günthers Apartment mit continue.
         * 10. Zähle die übersprungenen Gehege.
         * 11. Berechne den Anteil unauffälliger Gehege
         *     in Prozent, bezogen auf alle 24 Gehege.
         *
         *
         * INDIVIDUELLE MELDUNGEN:
         *
         * Hund ausgebüxt:
         *
         * DOG_NOT_FOUND_EXCEPTION
         * Vermutlich verfolgt er den Postboten.
         *
         * Kaninchen ausgebüxt:
         *
         * RABBIT ESCAPE DETECTED!
         * Professor Mümmel befindet sich auf Forschungsreise.
         *
         * Hamster ausgebüxt:
         *
         * DARTH HAMSTER HAS ESCAPED!
         * Die dunkle Seite der Macht ist unterwegs.
         *
         * Wassernapf leer:
         *
         * WATER_REFILL_REQUIRED
         * Bitte Wassernapf auffüllen.
         *
         * Gehegetür defekt:
         *
         * DOOR.EXE HAS STOPPED WORKING
         * Technischer Service erforderlich.
         *
         * Günthers Apartment:
         *
         * ACCESS DENIED!
         * Zutritt ausschließlich für zahlende Premiumkatzen.
         *
         *
         * BEISPIELAUSGABE:
         *
         * Betrete Abteilung 1
         *
         * Abteilung 1 | Gehege 1: In Ordnung
         * Abteilung 1 | Gehege 2: HUND AUSGEBÜXT!
         * Abteilung 1 | Gehege 3: In Ordnung
         * Abteilung 1 | Gehege 4: In Ordnung
         * Abteilung 1 | Gehege 5: WASSERNAPF LEER!
         * Abteilung 1 | Gehege 6: In Ordnung
         *
         * Betrete Abteilung 2
         *
         * ... usw.
         *
         * === ABSCHLIESSENDER TIERHEIMBERICHT ===
         *
         * Gehege insgesamt: 24
         * Unauffällige Gehege: 16
         * Ausgebüxte Tiere: 3
         * Leere Wassernäpfe: 2
         * Defekte Gehegetüren: 2
         * Übersprungene Gehege: 1
         *
         * Anteil unauffälliger Gehege: ca. 66.67 %
         *
         *
         * ZUSÄTZLICHE HERAUSFORDERUNG:
         *
         * Berechne einen Chaos-Score für das Tierheim.
         *
         * Ausgebüxtes Tier:    20 Chaospunkte
         * Leerer Wassernapf:   10 Chaospunkte
         * Defekte Gehegetür:   15 Chaospunkte
         * Günthers Apartment:  0 Chaospunkte
         *
         * Erwarteter Chaos-Score: 110 Punkte
         *
         *
         * BEWERTUNG:
         *
         * Unter 30 Punkten:
         * FRIEDLICHES TIERPARADIES
         *
         * Ab 30 Punkten:
         * TYPISCHER MONTAG IM TIERHEIM
         *
         * Ab 70 Punkten:
         * PFOTEN-CHAOS AUF LEVEL 9000
         *
         * Ab 100 Punkten:
         * DARTH HAMSTER HAT DIE KONTROLLE ÜBERNOMMEN
         *
         * Gib nur die jeweils passende Bewertung aus.
         *
         * Hinweis:
         * Achte auf die Reihenfolge deiner Bedingungen
         * und die Datentypen bei der Prozentberechnung.
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // BONUSLEVEL – NIGHTMARE MODE: ADOPT DON'T SHOP
        // Schwierigkeit: ★★★★★★
        // =====================================================

        /*
         * Du hast alle Aufgaben erfolgreich abgeschlossen?
         *
         * Dann entwickle ein vollständiges Verwaltungsmenü
         * für das Tierheim.
         *
         * === TIERHEIM OPERATING SYSTEM ===
         *
         * [1] Alle Tiere anzeigen
         * [2] Tier nach Namen suchen
         * [3] Futtervorrat anzeigen
         * [4] Futterspende entgegennehmen
         * [5] Tier vermitteln
         * [6] Günther streicheln
         * [7] Ausgebüxtes Tier zurückbringen
         * [8] Tierheimstatistik anzeigen
         * [0] Feierabend machen
         *
         * Deine Auswahl:
         *
         *
         * ALLGEMEINE ANFORDERUNGEN:
         *
         * - Das Menü wird nach jeder Aktion erneut angezeigt.
         * - Verwende die bisherigen Arrays und Variablen.
         * - Fange ungültige Menünummern ab.
         * - Änderungen bleiben während der Laufzeit erhalten.
         * - Nur die Auswahl 0 beendet das Programm.
         *
         *
         * FUNKTION 1 – TIERE ANZEIGEN:
         *
         * Gib alle noch nicht vermittelten Tiere
         * mit Namen und Tierart aus.
         *
         *
         * FUNKTION 2 – TIER SUCHEN:
         *
         * Verwende die Suchfunktion aus Level 4.
         * Bereits vermittelte Tiere werden übersprungen.
         *
         *
         * FUNKTION 4 – FUTTERSPENDE:
         *
         * Frage nach der Anzahl gespendeter Futterpunkte.
         *
         * Erlaube ausschließlich positive Werte.
         * Addiere die Spende zum bisherigen Vorrat.
         *
         * Bei einer Spende ab 100 Futterpunkten:
         *
         * ACHIEVEMENT UNLOCKED!
         * "Legendary Animal Supporter"
         *
         * Günther bietet dir einen Händedruck an.
         * Allerdings nur gegen eine Bearbeitungsgebühr.
         *
         *
         * FUNKTION 5 – TIERVERMITTLUNG:
         *
         * Erstelle ein boolean-Array mit derselben Größe
         * wie die beiden Arrays aus Level 3.
         *
         * false = Tier wartet auf Vermittlung
         * true  = Tier wurde bereits vermittelt
         *
         * Frage nach dem Namen des gewünschten Tieres.
         *
         * Suche das Tier im Array.
         * Prüfe, ob es bereits vermittelt wurde.
         *
         * Günther darf nicht vermittelt werden.
         * Er besitzt schließlich das Tierheim.
         *
         * Bei erfolgreicher Vermittlung:
         *
         * - Setze den passenden boolean-Wert auf true.
         * - Erhöhe die Anzahl vermittelter Tiere.
         * - Berechne den täglichen Futterbedarf neu.
         * - Berücksichtige nur noch nicht vermittelte Tiere.
         * - Behalte die Futterregeln aus Level 5 bei.
         *
         * Beispiel:
         *
         * Welches Tier möchtest du adoptieren? Bello
         *
         * HERZLICHEN GLÜCKWUNSCH!
         * Bello hat ein neues Zuhause gefunden.
         *
         * ACHIEVEMENT UNLOCKED!
         * "A New Best Friend"
         *
         * Bei erneuter Vermittlung desselben Tieres:
         *
         * ERROR: ANIMAL ALREADY ADOPTED
         *
         * Bei Günther:
         *
         * ACCESS DENIED!
         * Man adoptiert nicht Günther.
         * Günther adoptiert Personal.
         *
         *
         * FUNKTION 6 – GÜNTHER STREICHELN:
         *
         * Günther besitzt zu Beginn 0 Zuneigungspunkte.
         *
         * Jede erfolgreiche Streicheleinheit erhöht
         * seine Zuneigung um 10 Punkte.
         *
         * Die Zuneigung darf maximal 100 betragen.
         *
         * Ab 30 Punkten:
         *
         * Günther toleriert deine Anwesenheit.
         *
         * Ab 60 Punkten:
         *
         * Günther schnurrt.
         * Vermutlich ein Softwarefehler.
         *
         * Bei erstmaligem Erreichen von 100 Punkten:
         *
         * ACHIEVEMENT UNLOCKED!
         * "The Chosen Human"
         *
         * Günther hat dich als Haustier akzeptiert.
         *
         * Du erhältst lebenslang unbezahlte Überstunden.
         *
         *
         * FUNKTION 7 – TIERE ZURÜCKBRINGEN:
         *
         * Bei jeder Auswahl wird ein ausgebüxtes Tier
         * aus Level 7 als zurückgebracht markiert.
         *
         * - Reduziere die Anzahl ausgebüxter Tiere um 1.
         * - Erhöhe die Anzahl unauffälliger Gehege um 1.
         * - Reduziere den Chaos-Score um 20 Punkte.
         *
         * Prüfe vorher, ob noch Tiere vermisst werden.
         *
         * Sobald das letzte Tier zurückgebracht wurde:
         *
         * ACHIEVEMENT UNLOCKED!
         * "Mission Impawssible"
         *
         * Darth Hamster wurde im Futterlager gefunden.
         * Er bestreitet sämtliche Vorwürfe.
         *
         *
         * FUNKTION 8 – TIERHEIMSTATISTIK:
         *
         * Gib folgende Informationen aus:
         *
         * - Anzahl registrierter Tiere
         * - Anzahl noch nicht vermittelter Tiere
         * - Anzahl erfolgreich vermittelter Tiere
         * - Aktueller täglicher Futterbedarf
         * - Aktueller Futtervorrat
         * - Anzahl noch vermisster Tiere
         * - Aktueller Chaos-Score
         * - Günthers Zuneigungspunkte
         *
         *
         * GEHEIMES ACHIEVEMENT:
         *
         * Wenn alle Tiere außer Günther vermittelt wurden
         * und Günther das einzige verbliebene Tier ist:
         *
         * ACHIEVEMENT UNLOCKED!
         * "The Last Cat Standing"
         *
         * Günther benennt das Tierheim um in:
         *
         * GÜNTHER'S FIVE STAR WELLNESS RESORT
         *
         * Du wirst zum persönlichen Dosenöffner befördert.
         *
         * Das Achievement soll nur einmal erscheinen.
         *
         *
         * BEIM BEENDEN DES PROGRAMMS:
         *
         * Speichere Tierdaten ...
         * Speichere Vermittlungen ...
         * Speichere Futtervorräte ...
         * Speichere Günthers Beschwerden ...
         *
         * ERROR: JAVA HEAP SPACE
         *
         * Zu viele Katzenbilder im Arbeitsspeicher.
         *
         * Feierabend!
         *
         * Günther: Wer hat Feierabend genehmigt?
         */

        // TODO: Schreibe hier deinen Code.





        // =====================================================
        // ENDE DER ARBEITSSCHICHT
        // =====================================================

        scanner.close();

        /*
         * =====================================================
         * ERLAUBTE HILFSMITTEL
         * =====================================================
         *
         * - Variablen und Datentypen
         * - Scanner
         * - Rechenoperatoren
         * - Modulo
         * - Vergleichsoperatoren
         * - Logische Operatoren
         * - if / else if / else
         * - Arrays
         * - boolean-Variablen
         * - while-Schleifen
         * - do-while-Schleifen
         * - for-Schleifen
         * - for-each-Schleifen
         * - break und continue
         * - Verschachtelte Schleifen
         *
         * NICHT ERFORDERLICH:
         *
         * - ArrayLists
         * - Eigene Methoden
         * - Objektorientierte Programmierung
         * - Zusätzliche Bibliotheken
         * - Ein Studium der Tiermedizin
         * - Ein Abschluss in Katzenpsychologie
         * - Eine Haftpflichtversicherung für Hamster
         * - Ein Übersetzer für passiv-aggressives Miauen
         *
         * =====================================================
         * GÜNTHERS MITARBEITERBEWERTUNG
         * =====================================================
         *
         * Saubere Einrückungen:       +10 Pfotenpunkte
         * Sinnvolle Variablennamen:   +10 Pfotenpunkte
         * Funktionierende Schleifen:  +20 Pfotenpunkte
         * Fehlendes Semikolon:        -10 Pfotenpunkte
         * Negativer Array-Index:      -20 Pfotenpunkte
         * Endlosschleife:             Hamsterrad-Dienst
         * Futter vergessen:           Fristlose Kündigung
         * Günther gestreichelt:       Beförderung
         *
         * =====================================================
         * ACHIEVEMENTS
         * =====================================================
         *
         * "Hello Kitty World"
         * Erste funktionierende Schleife.
         *
         * "The Pawssword Hacker"
         * Erfolgreiche Eingabevalidierung.
         *
         * "Array of Animals"
         * Erfolgreiche Tierregistrierung.
         *
         * "Finding Meow"
         * break korrekt eingesetzt.
         *
         * "Skip the Parrot"
         * continue korrekt eingesetzt.
         *
         * "Lord of the Fleas"
         * Verschachtelte Schleifen gemeistert.
         *
         * "The Hamster Loop"
         * Versehentlich eine Endlosschleife erstellt.
         *
         * "Pawgramming Master"
         * Alle Hauptlevel erfolgreich abgeschlossen.
         *
         * "Java Cat Edition"
         * Bonuslevel erfolgreich abgeschlossen.
         *
         * =====================================================
         *
         * Vielen Dank für deine Arbeit im Tierheim.
         *
         * Die Hunde lieben dich.
         * Die Kaninchen respektieren dich.
         * Der Papagei imitiert dich.
         * Darth Hamster überwacht dich.
         *
         * Günther findet dich akzeptabel.
         *
         * Das ist das höchste Lob, das eine Katze
         * einem Menschen aussprechen kann.
         *
         * MAY THE PAWS BE WITH YOU!
         *
         * =====================================================
         */

    }
}


