package tag02.uebungen.operatoren;

public class Tierheim {
    /*
 * ============================================================
 *           TIERHEIM PFOTENRETTUNG - JAVA EDITION
 * ============================================================
 *
 * Willkommen im Tierheim Pfotenrettung!
 *
 * Dein erster Arbeitstag beginnt. Die Hunde bellen,
 * die Katzen warten auf ihr Futter und der alte Computer
 * des Tierheims hat endgültig den Geist aufgegeben.
 *
 * Deine Mission:
 * Entwickle Schritt für Schritt eine Tierheimsoftware.
 * Rette Tiere, verwalte Vorräte und finde ein neues Zuhause
 * für deine vierbeinigen Freunde.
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
 *
 * ============================================================
 * KAPITEL 1 - DEIN ERSTER ARBEITSTAG
 * ============================================================
 *
 * MISSION 1 - Willkommen, Root!
 *
 * Schwierigkeit: 1/5
 * Belohnung: 100 XP
 * Klassenname: TierSteckbrief
 *
 * Ein kleiner Hund wurde vor dem Tierheim gefunden.
 * Er trägt ein Halsband mit dem Namen Root.
 *
 * Erstelle einen digitalen Steckbrief für ihn.
 *
 * Speichere folgende Eigenschaften:
 *
 * - Name: Root
 * - Tierart: Hund
 * - Rasse: Mischling
 * - Alter: 7 Jahre
 * - Gewicht: 6.5 kg
 * - Gehege: A
 * - Geimpft: true
 * - Vermittelt: false
 * - Lieblingsspielzeug: Tennisball
 *
 * Entscheide selbst, welche Datentypen geeignet sind.
 *
 * Gib alle Eigenschaften übersichtlich in der Konsole aus.
 *
 * BONUS:
 *
 * Speichere zusätzlich folgende Eigenschaften:
 *
 * - Anzahl Spielzeuge: 12 (byte)
 * - Registrierungsnummer: 25000 (short)
 * - Chipnummer: 276098123456789 (long)
 * - Körpertemperatur: 38.5 (float)
 *
 * Lernziel:
 * String, int, double, char, boolean, byte, short, long, float
 *
 * ------------------------------------------------------------
 *
 * MISSION 2 - Die hungrige Meute
 *
 * Schwierigkeit: 1/5
 * Belohnung: 150 XP
 * Klassenname: FutterRechner
 *
 * Es ist 8 Uhr morgens.
 * Alle Hunde warten ungeduldig auf ihr Frühstück.
 *
 * Gegeben:
 *
 * - Anzahl Hunde: 15
 * - Tagesportion pro Hund: 350 Gramm
 * - Eine Woche hat 7 Tage.
 * - Ein Kilogramm entspricht 1000 Gramm.
 *
 * Aufgaben:
 *
 * 1. Berechne den täglichen Futterbedarf in Gramm.
 * 2. Berechne den wöchentlichen Futterbedarf in Gramm.
 * 3. Rechne beide Ergebnisse in Kilogramm um.
 * 4. Berechne den Futterbedarf für 30 Tage.
 * 5. Verwende Konstanten für unveränderliche Werte.
 * 6. Gib alle Ergebnisse aus.
 *
 * Kontrollwerte:
 *
 * Tagesbedarf: 5250 g
 * Tagesbedarf: 5.25 kg
 * Wochenbedarf: 36750 g
 * Wochenbedarf: 36.75 kg
 * Monatsbedarf: 157.5 kg
 *
 * Lernziel:
 * EVA-Prinzip, final, Multiplikation, Division
 *
 * ============================================================
 * KAPITEL 2 - DAS GEHEIMNIS DER FUTTERKAMMER
 * ============================================================
 *
 * MISSION 3 - Die verschwundenen Leckerlis
 *
 * Schwierigkeit: 2/5
 * Belohnung: 200 XP
 * Klassenname: LeckerliVerteilung
 *
 * Eigentlich sollten 200 Leckerlis im Vorratsschrank sein.
 * Doch jemand hat heimlich davon genascht.
 *
 * Root schaut verdächtig unschuldig.
 *
 * Gegeben:
 *
 * - Ursprüngliche Leckerlis: 200
 * - Fehlende Leckerlis: 43
 * - Anzahl Hunde: 6
 *
 * Aufgaben:
 *
 * 1. Berechne die verbliebenen Leckerlis.
 * 2. Berechne, wie viele ganze Leckerlis jeder Hund bekommt.
 * 3. Berechne, wie viele Leckerlis übrig bleiben.
 * 4. Berechne die theoretische Verteilung mit double.
 * 5. Dividiere zwei int-Werte und speichere das Ergebnis
 *    in einer double-Variable.
 * 6. Erkläre den Unterschied zwischen Aufgabe 4 und 5.
 *
 * Kontrollwerte:
 *
 * Verbliebene Leckerlis: 157
 * Leckerlis pro Hund: 26
 * Übrige Leckerlis: 1
 * Gleitkommadivision: 26.166666666666668
 * Ganzzahlig berechneter double: 26.0
 *
 * Lernziel:
 * Subtraktion, Ganzzahlendivision, Gleitkommadivision, Modulo
 *
 * ------------------------------------------------------------
 *
 * MISSION 4 - Das Chaos im Katzenhaus
 *
 * Schwierigkeit: 2/5
 * Belohnung: 250 XP
 * Klassenname: KatzenHaus
 *
 * Im Katzenhaus wurden die Futterbestellungen verwechselt.
 * Der alte Computer hatte wohl ein Problem mit Klammern.
 *
 * Gegeben:
 *
 * - Erwachsene Katzen: 8
 * - Junge Katzen: 4
 * - Futterdosen pro Katze für den Planungszeitraum: 3
 *
 * Aufgaben:
 *
 * 1. Berechne folgende fehlerhafte Formel:
 *
 *    Erwachsene Katzen + Junge Katzen * Futterdosen
 *
 * 2. Berechne die korrekte Formel:
 *
 *    (Erwachsene Katzen + Junge Katzen) * Futterdosen
 *
 * 3. Berechne, wie viele Dosen bei der falschen
 *    Berechnung fehlen würden.
 *
 * 4. Berechne zusätzlich folgende Lagerformel:
 *
 *    120 / 5 * 2 + 10 - 4
 *
 * 5. Erkläre die Operatorenreihenfolge in einem Kommentar.
 *
 * Kontrollwerte:
 *
 * Fehlerhafte Bestellung: 20
 * Richtige Bestellung: 36
 * Fehlende Dosen: 16
 * Lagerformel: 54
 *
 * Lernziel:
 * Operatorenreihenfolge, Klammern, Punkt vor Strich
 *
 * ============================================================
 * KAPITEL 3 - EIN TURBULENTER TAG IM TIERHEIM
 * ============================================================
 *
 * MISSION 5 - Die magische Futterlieferung
 *
 * Schwierigkeit: 3/5
 * Belohnung: 300 XP
 * Klassenname: FutterLager
 *
 * Ein anonymer Spender hat eine große Futterlieferung
 * angekündigt. Gleichzeitig herrscht Chaos im Lager.
 *
 * Startvorrat: 20000 Gramm
 *
 * Ereignisse:
 *
 * 1. Eine Lieferung bringt 15000 Gramm Futter.
 * 2. Bei der Fütterung werden 5250 Gramm verbraucht.
 * 3. Ein Sponsor spendet noch einmal so viel Futter,
 *    wie sich gerade im Lager befindet.
 * 4. Die Hälfte des Vorrats geht an ein anderes Tierheim.
 * 5. Ein Besucher spendet weitere 2500 Gramm.
 * 6. Beim Umfüllen gehen 750 Gramm verloren.
 *
 * Verwende möglichst kurze Zuweisungsoperatoren:
 *
 * +=, -=, *=, /=
 *
 * Gib nach jedem Ereignis den aktuellen Vorrat aus.
 *
 * Kontrollwerte:
 *
 * Startvorrat: 20000 g
 * Nach Lieferung: 35000 g
 * Nach Fütterung: 29750 g
 * Nach Sponsorenspende: 59500 g
 * Nach Weitergabe: 29750 g
 * Nach Besucherspende: 32250 g
 * Nach Umfüllen: 31500 g
 *
 * BONUS:
 *
 * Das Futter soll in Beutel mit jeweils 400 Gramm
 * abgefüllt werden.
 *
 * Berechne die Anzahl vollständig gefüllter Beutel.
 * Ermittle mit %= den verbleibenden Rest.
 *
 * Kontrollwerte:
 *
 * Volle Beutel: 78
 * Restfutter: 300 g
 *
 * Lernziel:
 * Zuweisungsoperatoren, Division, Modulo
 *
 * ------------------------------------------------------------
 *
 * MISSION 6 - Endlich ein neues Zuhause
 *
 * Schwierigkeit: 3/5
 * Belohnung: 350 XP
 * Klassenname: TierVermittlung
 *
 * Heute ist Vermittlungstag!
 * Viele Familien besuchen das Tierheim.
 *
 * Startwerte:
 *
 * - Hunde: 12
 * - Katzen: 8
 * - Kaninchen: 5
 * - Vermittelte Tiere: 0
 *
 * Ereignisse:
 *
 * 1. Ein Hund wird aufgenommen.
 * 2. Drei Katzen werden aufgenommen.
 * 3. Zwei Hunde werden vermittelt.
 * 4. Eine Katze wird vermittelt.
 * 5. Ein Kaninchen wird aufgenommen.
 * 6. Zwei Kaninchen werden vermittelt.
 * 7. Root findet endlich ein neues Zuhause!
 *    Verringere die Hundeanzahl um 1.
 * 8. Aktualisiere bei jeder Vermittlung den Zähler
 *    für vermittelte Tiere.
 *
 * Verwende:
 *
 * ++, --, +=, -=
 *
 * Gib nach jedem Ereignis den aktuellen Tierbestand aus.
 *
 * Berechne am Ende die Gesamtanzahl aller Tiere.
 *
 * Kontrollwerte:
 *
 * Hunde: 10
 * Katzen: 10
 * Kaninchen: 4
 * Gesamtanzahl: 24
 * Vermittelte Tiere: 6
 *
 * GEHEIME ZUSATZAUFGABE:
 *
 * Teste den Unterschied zwischen:
 *
 * System.out.println(hunde++);
 * System.out.println(++hunde);
 *
 * Setze die Hundeanzahl vor jedem Test auf 10.
 * Gib danach jeweils die Hundeanzahl erneut aus.
 * Erkläre den Unterschied in einem Kommentar.
 *
 * Lernziel:
 * Inkrement, Dekrement, Präfix, Postfix, Zuweisungsoperatoren
 *
 * ============================================================
 * KAPITEL 4 - DIE SCHATZKAMMER DES TIERHEIMS
 * ============================================================
 *
 * MISSION 7 - Der Einkauf beim Tierbedarf
 *
 * Schwierigkeit: 4/5
 * Belohnung: 500 XP
 * Klassenname: TierheimEinkauf
 *
 * Das Tierheim benötigt dringend neue Ausstattung.
 * Allerdings ist das Budget begrenzt.
 *
 * Die Buchhaltung erlaubt keine Rundungsfehler!
 *
 * Verwende BigDecimal für sämtliche Geldbeträge.
 * Importiere java.math.BigDecimal.
 *
 * Startbudget: 500.00 Euro
 *
 * Einkaufsliste:
 *
 * - 6 Hundeleinen zu jeweils 12.99 Euro
 * - 4 Katzenbetten zu jeweils 19.95 Euro
 * - 8 Futternäpfe zu jeweils 4.50 Euro
 * - 5 Spielzeuge zu jeweils 3.99 Euro
 *
 * Aufgaben:
 *
 * 1. Berechne den Gesamtpreis jeder Produktart.
 * 2. Berechne die Kosten des gesamten Einkaufs.
 * 3. Ziehe die Gesamtkosten vom Startbudget ab.
 * 4. Ein Spender überweist zusätzlich 100.00 Euro.
 * 5. Addiere die Spende zum verbleibenden Budget.
 * 6. Teile das neue Budget gleichmäßig auf zwei
 *    Rücklagenkonten auf.
 *
 * Verwende folgende Methoden:
 *
 * add()
 * subtract()
 * multiply()
 * divide()
 *
 * Kontrollwerte:
 *
 * Hundeleinen: 77.94 Euro
 * Katzenbetten: 79.80 Euro
 * Futternäpfe: 36.00 Euro
 * Spielzeuge: 19.95 Euro
 *
 * Gesamtkosten: 213.69 Euro
 * Restbudget: 286.31 Euro
 * Budget nach Spende: 386.31 Euro
 * Rechnerischer Anteil pro Konto: 193.155 Euro
 *
 * Hinweis:
 *
 * Der Anteil pro Konto ist zunächst nur ein theoretischer
 * Rechenwert. Echte Eurobeträge haben zwei Nachkommastellen.
 *
 * BONUS 1:
 *
 * Berechne 0.1 + 0.2 mit double und mit BigDecimal.
 * Vergleiche die Ergebnisse.
 *
 * BONUS 2:
 *
 * Berechne beide Rücklagen mit ganzen Centbeträgen.
 * Verteile den übrigen Cent auf das erste Konto.
 *
 * Kontrollwerte:
 *
 * Konto 1: 193.16 Euro
 * Konto 2: 193.15 Euro
 *
 * Lernziel:
 * BigDecimal, alle vier Rechenmethoden, Geldberechnung
 *
 * ============================================================
 * KAPITEL 5 - DER WINTER NAHT
 * ============================================================
 *
 * MISSION 8 - Operation Wintervorrat
 *
 * Schwierigkeit: 4/5
 * Belohnung: 600 XP
 * Klassenname: WinterVorrat
 *
 * Ein Schneesturm wurde angekündigt.
 * Das Tierheim muss ausreichend Futter einlagern.
 *
 * Tierbestand:
 *
 * - Große Hunde: 8
 * - Kleine Hunde: 6
 * - Katzen: 12
 * - Kaninchen: 5
 *
 * Täglicher Futterbedarf pro Tier:
 *
 * - Großer Hund: 600 Gramm
 * - Kleiner Hund: 300 Gramm
 * - Katze: 200 Gramm
 * - Kaninchen: 100 Gramm
 *
 * Weitere Informationen:
 *
 * - Aktueller Futtervorrat: 150000 Gramm
 * - Planungszeitraum: 14 Tage
 * - Durchschnittlicher Futterpreis: 3.50 Euro pro kg
 * - Ein Kilogramm entspricht 1000 Gramm.
 *
 * Aufgaben:
 *
 * 1. Berechne die Gesamtanzahl aller Tiere.
 * 2. Berechne den Tagesbedarf jeder Tiergruppe.
 * 3. Berechne den gesamten täglichen Futterbedarf.
 * 4. Berechne den Bedarf für 14 Tage.
 * 5. Rechne den Bedarf in Kilogramm um.
 * 6. Berechne den verbleibenden Futtervorrat.
 * 7. Berechne die Futterkosten für 14 Tage.
 *    Verwende hierfür BigDecimal.
 * 8. Berechne, für wie viele vollständige Tage der
 *    ursprüngliche Futtervorrat insgesamt ausreicht.
 * 9. Ermittle das danach verbleibende Restfutter.
 * 10. Zwei weitere große Hunde werden aufgenommen.
 *     Berechne den neuen täglichen Futterbedarf.
 *
 * Verwende Konstanten für unveränderliche Werte.
 * Arbeite nach dem EVA-Prinzip.
 *
 * Kontrollwerte:
 *
 * Gesamtanzahl Tiere: 31
 *
 * Tagesbedarf große Hunde: 4800 g
 * Tagesbedarf kleine Hunde: 1800 g
 * Tagesbedarf Katzen: 2400 g
 * Tagesbedarf Kaninchen: 500 g
 *
 * Gesamter Tagesbedarf: 9500 g
 * Bedarf für 14 Tage: 133000 g
 * Bedarf für 14 Tage: 133.0 kg
 * Restvorrat nach 14 Tagen: 17000 g
 * Futterkosten: 465.50 Euro
 *
 * Vollständige Futtertage: 15
 * Restfutter danach: 7500 g
 *
 * Neuer Tagesbedarf: 10700 g
 * Neuer Tagesbedarf: 10.7 kg
 *
 * BONUS:
 *
 * Berechne, um wie viel Prozent der tägliche
 * Futterbedarf durch die neuen Hunde gestiegen ist.
 *
 * Lernziel:
 * EVA-Prinzip, Konstanten, Datentypen, Rechenoperatoren,
 * Modulo, Zuweisungsoperatoren, BigDecimal
 *
 * ============================================================
 * KAPITEL 6 - DIE GROSSE TIERRETTUNG
 * ============================================================
 *
 * MISSION 9 - Operation Pfotenschutz
 *
 * Schwierigkeit: 5/5
 * Belohnung: 1000 XP
 * Klassenname: TierheimManager
 *
 * Es ist mitten in der Nacht.
 * Das Telefon des Tierheims klingelt.
 *
 * Ein anderes Tierheim wurde durch ein Unwetter beschädigt.
 * Zahlreiche Tiere benötigen dringend eine Unterkunft.
 *
 * Du musst die Rettungsaktion koordinieren, die Versorgung
 * sicherstellen und das Budget im Auge behalten.
 *
 * Jetzt musst du alles anwenden, was du gelernt hast.
 *
 * ------------------------------------------------------------
 * PHASE 1 - Die Ausgangssituation
 * ------------------------------------------------------------
 *
 * Stammdaten:
 *
 * - Tierheimname: Pfotenrettung
 * - Einsatzleiter: Alex
 * - Einsatznummer: 2026000123456
 * - Einsatzgebiet: B
 * - Außentemperatur: 2.5 Grad
 * - Notfallmodus: true
 * - Rettungsaktion abgeschlossen: false
 *
 * Tierbestand:
 *
 * - Hunde: 12
 * - Katzen: 8
 * - Kaninchen: 4
 * - Maximale Tierkapazität: 50
 *
 * Ressourcen:
 *
 * - Futtervorrat: 100000 Gramm
 * - Decken: 30
 * - Transportboxen: 10
 * - Transporter: 2
 * - Budget: 1500.00 Euro
 * - Vermittelte Tiere: 0
 *
 * Aufgaben:
 *
 * 1. Speichere alle Werte in passenden Datentypen.
 * 2. Verwende final für unveränderliche Werte.
 * 3. Berechne die Gesamtanzahl aller Tiere.
 * 4. Berechne die Anzahl freier Tierplätze.
 * 5. Gib den vollständigen Ausgangsstatus aus.
 *
 * Kontrollwerte:
 *
 * Tiere: 24
 * Freie Plätze: 26
 *
 * ------------------------------------------------------------
 * PHASE 2 - Die Rettungsaktion
 * ------------------------------------------------------------
 *
 * Deine Helfer retten folgende Tiere:
 *
 * - 7 Hunde
 * - 5 Katzen
 * - 3 Kaninchen
 *
 * Aufgaben:
 *
 * 1. Aktualisiere den Bestand aller Tierarten.
 * 2. Berechne die Anzahl geretteter Tiere.
 * 3. Berechne den neuen Gesamttierbestand.
 * 4. Berechne die verbleibenden freien Plätze.
 * 5. Verteile die geretteten Tiere rechnerisch auf
 *    die beiden Transporter.
 * 6. Berechne mit Modulo, wie viele Tiere bei einer
 *    gleichmäßigen ganzzahligen Verteilung übrig bleiben.
 *
 * Kontrollwerte:
 *
 * Gerettete Tiere: 15
 * Hunde: 19
 * Katzen: 13
 * Kaninchen: 7
 * Gesamttierbestand: 39
 * Freie Plätze: 11
 * Tiere pro Transporter: 7
 * Übrige Tiere: 1
 *
 * ------------------------------------------------------------
 * PHASE 3 - Die Versorgung
 * ------------------------------------------------------------
 *
 * Alle Tiere sind sicher angekommen und brauchen Futter.
 *
 * Täglicher Futterbedarf:
 *
 * - Hund: 400 Gramm
 * - Katze: 200 Gramm
 * - Kaninchen: 100 Gramm
 *
 * Aufgaben:
 *
 * 1. Berechne den täglichen Futterbedarf jeder Tierart.
 * 2. Berechne den gesamten täglichen Futterbedarf.
 * 3. Berechne den Futterbedarf für 7 Tage.
 * 4. Ziehe den Wochenbedarf vom Futtervorrat ab.
 * 5. Ein Sponsor liefert zusätzlich 50000 Gramm Futter.
 * 6. Aktualisiere den Futtervorrat.
 * 7. Rechne den verbleibenden Vorrat in Kilogramm um.
 *
 * Kontrollwerte:
 *
 * Tagesbedarf Hunde: 7600 g
 * Tagesbedarf Katzen: 2600 g
 * Tagesbedarf Kaninchen: 700 g
 * Gesamter Tagesbedarf: 10900 g
 * Wochenbedarf: 76300 g
 * Restvorrat vor Spende: 23700 g
 * Restvorrat nach Spende: 73700 g
 * Restvorrat in Kilogramm: 73.7 kg
 *
 * ------------------------------------------------------------
 * PHASE 4 - Die Notfallausstattung
 * ------------------------------------------------------------
 *
 * Die geretteten Tiere benötigen neue Ausstattung.
 *
 * Einkaufsliste:
 *
 * - 15 Decken zu jeweils 8.99 Euro
 * - 8 Transportboxen zu jeweils 24.50 Euro
 * - 10 Futternäpfe zu jeweils 4.75 Euro
 *
 * Zusätzlich:
 *
 * - Tierarztkosten: 350.00 Euro
 * - Spendeneinnahmen: 625.50 Euro
 *
 * Aufgaben:
 *
 * 1. Berechne die Kosten jeder Produktart.
 * 2. Berechne die gesamten Einkaufskosten.
 * 3. Addiere die Tierarztkosten.
 * 4. Ziehe sämtliche Ausgaben vom Budget ab.
 * 5. Addiere die Spendeneinnahmen.
 * 6. Aktualisiere die Anzahl der Decken.
 * 7. Aktualisiere die Anzahl der Transportboxen.
 *
 * Verwende BigDecimal für alle Geldbeträge.
 *
 * Kontrollwerte:
 *
 * Decken: 134.85 Euro
 * Transportboxen: 196.00 Euro
 * Futternäpfe: 47.50 Euro
 *
 * Einkaufskosten: 378.35 Euro
 * Gesamtausgaben: 728.35 Euro
 * Budget vor Spenden: 771.65 Euro
 * Budget nach Spenden: 1397.15 Euro
 *
 * Anzahl Decken: 45
 * Anzahl Transportboxen: 18
 *
 * ------------------------------------------------------------
 * PHASE 5 - Ein neues Zuhause
 * ------------------------------------------------------------
 *
 * Die Rettungsaktion hat sich herumgesprochen.
 * Viele Menschen möchten den Tieren ein Zuhause geben.
 *
 * Ereignisse:
 *
 * 1. Vier Hunde werden vermittelt.
 * 2. Drei Katzen werden vermittelt.
 * 3. Ein Kaninchen wird vermittelt.
 * 4. Ein neuer Hund wird aufgenommen.
 *    Verwende hierfür ++.
 * 5. Aktualisiere die Anzahl vermittelter Tiere.
 * 6. Berechne den endgültigen Tierbestand.
 * 7. Berechne die verbleibenden freien Plätze.
 * 8. Berechne den neuen täglichen Futterbedarf.
 * 9. Setze den Notfallmodus auf false.
 * 10. Setze Rettungsaktion abgeschlossen auf true.
 *
 * Kontrollwerte:
 *
 * Hunde: 16
 * Katzen: 10
 * Kaninchen: 6
 * Gesamttierbestand: 32
 * Vermittelte Tiere: 8
 * Freie Plätze: 18
 * Neuer Tagesbedarf: 9000 g
 *
 * ------------------------------------------------------------
 * PHASE 6 - Der Abschlussbericht
 * ------------------------------------------------------------
 *
 * Erstelle eine übersichtliche Konsolenausgabe mit
 * sämtlichen wichtigen Daten der Rettungsaktion.
 *
 * Erwartete Endausgabe:
 *
 * ========================================
 *        TIERHEIM PFOTENRETTUNG
 *          OPERATION PFOTENSCHUTZ
 * ========================================
 *
 * Einsatzleiter: Alex
 * Einsatzgebiet: B
 *
 * === TIERBESTAND ===
 *
 * Hunde: 16
 * Katzen: 10
 * Kaninchen: 6
 * Tiere insgesamt: 32
 * Freie Plätze: 18
 *
 * === RETTUNGSSTATISTIK ===
 *
 * Gerettete Tiere: 15
 * Vermittelte Tiere: 8
 *
 * === LAGERBESTAND ===
 *
 * Futtervorrat: 73.7 kg
 * Tagesbedarf: 9.0 kg
 * Decken: 45
 * Transportboxen: 18
 *
 * === FINANZEN ===
 *
 * Startbudget: 1500.00 Euro
 * Gesamtausgaben: 728.35 Euro
 * Spendeneinnahmen: 625.50 Euro
 * Restbudget: 1397.15 Euro
 *
 * === EINSATZSTATUS ===
 *
 * Notfallmodus: false
 * Rettungsaktion abgeschlossen: true
 *
 * ========================================
 *          ALLE TIERE SIND SICHER!
 * ========================================
 *
 * ============================================================
 * HARDCORE-MODUS - DER PERFEKTE TIERHEIMLEITER
 * ============================================================
 *
 * Schwierigkeit: 5/5+
 * Belohnung: 500 zusätzliche XP
 *
 * Ergänze deinen TierheimManager um folgende Berechnungen:
 *
 * 1. Berechne die prozentuale Auslastung des Tierheims.
 *
 * 2. Berechne den prozentualen Anteil der Hunde
 *    am gesamten aktuellen Tierbestand.
 *
 * 3. Berechne den prozentualen Anteil der Katzen
 *    am gesamten aktuellen Tierbestand.
 *
 * 4. Berechne den prozentualen Anteil der Kaninchen
 *    am gesamten aktuellen Tierbestand.
 *
 * 5. Berechne, für wie viele vollständige Tage der
 *    aktuelle Futtervorrat ausreicht.
 *
 * 6. Berechne, wie viel Futter danach übrig bleibt.
 *
 * 7. Berechne den Futterbedarf für die nächsten 30 Tage.
 *
 * 8. Berechne, wie viel Futter zusätzlich bestellt
 *    werden muss, um diese 30 Tage abzudecken.
 *
 * 9. Berechne die Kosten der zusätzlichen Futterbestellung
 *    bei einem Preis von 2.50 Euro pro Kilogramm.
 *
 * 10. Berechne das verbleibende Budget nach der Bestellung.
 *
 * Kontrollwerte:
 *
 * Auslastung: 64.0 %
 * Anteil Hunde: 50.0 %
 * Anteil Katzen: 31.25 %
 * Anteil Kaninchen: 18.75 %
 *
 * Vollständige Futtertage: 8
 * Restfutter: 1700 g
 *
 * Futterbedarf für 30 Tage: 270.0 kg
 * Zusätzlich benötigtes Futter: 196.3 kg
 * Bestellkosten: 490.75 Euro
 * Verbleibendes Budget: 906.40 Euro
 *
 * ============================================================
 *                 PERSÖNLICHES MISSIONSTAGEBUCH
 * ============================================================
 *
 * [ ] Mission 1 - TierSteckbrief           100 XP
 * [ ] Mission 2 - FutterRechner            150 XP
 * [ ] Mission 3 - LeckerliVerteilung       200 XP
 * [ ] Mission 4 - KatzenHaus               250 XP
 * [ ] Mission 5 - FutterLager              300 XP
 * [ ] Mission 6 - TierVermittlung          350 XP
 * [ ] Mission 7 - TierheimEinkauf          500 XP
 * [ ] Mission 8 - WinterVorrat             600 XP
 * [ ] Mission 9 - TierheimManager         1000 XP
 * [ ] Hardcore-Modus                      500 XP
 *
 * Abgeschlossene Missionen: 0 / 10
 * Gesammelte Erfahrungspunkte: 0 / 3950 XP
 *
 * ============================================================
 *                      KARRIERESYSTEM
 * ============================================================
 *
 *    0 XP - Tierheim-Praktikant
 *  250 XP - Leckerli-Beauftragter
 *  700 XP - Zertifizierter Fellnasenpfleger
 * 1350 XP - Futterlager-Großmeister
 * 1850 XP - Stellvertretender Tierheimleiter
 * 2450 XP - Professioneller Tierrettungsmanager
 * 3450 XP - Leiter des Tierheims
 * 3950 XP - Legendärer Pfotenbeschützer
 *
 * ============================================================
 *                     DEINE JAVA-SKILLS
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
 *                       /\_/\
 *                      ( o.o )
 *                       > ^ <
 *
 *              KEINE PFOTE WIRD ZURÜCKGELASSEN!
 *
 * ============================================================
 */
}
