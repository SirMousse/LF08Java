package tag02.uebungen.operatoren;

public class Zelda {
    /*
 * ============================================================
 *           THE LEGEND OF ZELDA - THE JAVA AWAKENING
 * ============================================================
 *
 * Hyrule ist in Gefahr!
 *
 * Ganondorf hat das Triforce des Wissens gestohlen und
 * die mathematische Ordnung des Königreichs zerstört.
 *
 * Zelda hat dich damit beauftragt, die neun Prüfungen
 * der Java-Schreine zu bestehen.
 *
 * Nur wer alle Prüfungen meistert, kann das Master-Schwert
 * der Programmierung führen und Hyrule retten.
 *
 * SPIELREGELN:
 *
 * - Erstelle für jede Prüfung eine eigene Java-Klasse.
 * - Verwende das Package tag02.
 * - Arbeite nach dem EVA-Prinzip.
 * - Verwende sinnvolle Variablennamen.
 * - Verwende passende Datentypen.
 * - Verwende final für Konstanten.
 * - Gib deine Ergebnisse mit System.out.println() aus.
 * - Keine Schleifen, Arrays, Scanner oder If-Abfragen.
 *
 * ============================================================
 * REGION 1 - DAS VERGESSENE PLATEAU
 * ============================================================
 *
 * SCHREIN 1 - Links Erwachen
 *
 * Schwierigkeit: 1/5
 * Belohnung: 100 XP
 * Klassenname: LinksErwachen
 *
 * Du erwachst nach einem langen Schlaf im Schrein des Lebens.
 * Dein Shiekah-Stein muss deine Charakterdaten erfassen.
 *
 * Speichere folgende Werte in passenden Datentypen:
 *
 * - Name: Link
 * - Alter: 17
 * - Gewicht: 65.5 kg
 * - Heldenrang: S
 * - Herzen: 3
 * - Rubine: 100
 * - Ausdauer: 1.5
 * - Master-Schwert vorhanden: false
 *
 * Gib sämtliche Eigenschaften in der Konsole aus.
 *
 * BONUS:
 *
 * Speichere zusätzlich folgende Eigenschaften:
 *
 * - Anzahl der Pfeile: 100 (byte)
 * - Anzahl besiegter Monster: 25000 (short)
 * - Anzahl vergangener Millisekunden: 3000000000 (long)
 * - Windgeschwindigkeit: 4.2 (float)
 *
 * Lernziel:
 * String, int, double, char, boolean, byte, short, long, float
 *
 * ------------------------------------------------------------
 *
 * SCHREIN 2 - Das Kochbuch von Hyrule
 *
 * Schwierigkeit: 1/5
 * Belohnung: 150 XP
 * Klassenname: HyruleKochbuch
 *
 * Link möchte sich auf seine Reise vorbereiten und
 * benötigt ausreichend Proviant.
 *
 * Gegeben:
 *
 * - Anzahl Äpfel: 12
 * - Gewicht pro Apfel: 150 Gramm
 * - Anzahl Hyrule-Pilze: 8
 * - Gewicht pro Pilz: 50 Gramm
 * - 1000 Gramm entsprechen einem Kilogramm.
 *
 * Aufgaben:
 *
 * 1. Berechne das Gesamtgewicht aller Äpfel.
 * 2. Berechne das Gesamtgewicht aller Pilze.
 * 3. Berechne das gesamte Gewicht des Proviants.
 * 4. Rechne das Gesamtgewicht in Kilogramm um.
 * 5. Verwende eine Konstante für die Umrechnung.
 * 6. Gib sämtliche Ergebnisse aus.
 *
 * Kontrollwerte:
 *
 * Äpfel: 1800 g
 * Pilze: 400 g
 * Gesamtgewicht: 2200 g
 * Gesamtgewicht: 2.2 kg
 *
 * Lernziel:
 * EVA-Prinzip, final, Addition, Multiplikation, Division
 *
 * ============================================================
 * REGION 2 - DIE EBENE VON HYRULE
 * ============================================================
 *
 * SCHREIN 3 - Der Schatz der Bokblins
 *
 * Schwierigkeit: 2/5
 * Belohnung: 200 XP
 * Klassenname: BokblinSchatz
 *
 * Du hast ein Bokblin-Lager ausgeräumt und eine
 * Schatztruhe mit 157 Rubinen gefunden.
 *
 * Du möchtest den Schatz unter 6 Abenteurern aufteilen.
 *
 * Aufgaben:
 *
 * 1. Berechne, wie viele ganze Rubine jeder erhält.
 * 2. Berechne, wie viele Rubine übrig bleiben.
 * 3. Berechne die theoretische Verteilung mit double.
 * 4. Dividiere zwei int-Werte und speichere das Ergebnis
 *    in einer double-Variable.
 * 5. Erkläre den Unterschied zwischen Aufgabe 3 und 4.
 *
 * Kontrollwerte:
 *
 * Rubine pro Abenteurer: 26
 * Übrige Rubine: 1
 * Gleitkommadivision: 26.166666666666668
 * Ganzzahlig berechneter double: 26.0
 *
 * Lernziel:
 * Ganzzahlendivision, Gleitkommadivision, Modulo
 *
 * ------------------------------------------------------------
 *
 * SCHREIN 4 - Die Prüfung des Master-Schwerts
 *
 * Schwierigkeit: 2/5
 * Belohnung: 250 XP
 * Klassenname: MasterSchwert
 *
 * Ein gefährlicher Leune versperrt dir den Weg.
 * Berechne den Schaden deiner verschiedenen Angriffe.
 *
 * Gegeben:
 *
 * - Grundschaden: 20
 * - Waffenschaden: 30
 * - Schadensmultiplikator: 2
 * - Rüstung des Leunen: 15
 *
 * Aufgaben:
 *
 * 1. Berechne den normalen Angriff:
 *
 *    Grundschaden + Waffenschaden * Multiplikator
 *
 * 2. Berechne den aufgeladenen Angriff:
 *
 *    (Grundschaden + Waffenschaden) * Multiplikator
 *
 * 3. Berechne den Schaden nach Abzug der Rüstung:
 *
 *    (Grundschaden + Waffenschaden) * Multiplikator
 *    - Rüstung
 *
 * 4. Berechne den Schaden einer Spezialattacke:
 *
 *    120 / 4 * 2 + 10 - 5
 *
 * 5. Erkläre die Operatorenreihenfolge in einem Kommentar.
 *
 * Kontrollwerte:
 *
 * Normaler Angriff: 80
 * Aufgeladener Angriff: 100
 * Schaden nach Rüstung: 85
 * Spezialattacke: 65
 *
 * Lernziel:
 * Operatorenreihenfolge, Klammern, Punkt vor Strich
 *
 * ============================================================
 * REGION 3 - KAKARIKO
 * ============================================================
 *
 * SCHREIN 5 - Links magischer Geldbeutel
 *
 * Schwierigkeit: 3/5
 * Belohnung: 300 XP
 * Klassenname: RubinGeldbeutel
 *
 * Auf deiner Reise durch Kakariko verändert sich
 * dein Rubinbestand ständig.
 *
 * Startbestand: 500 Rubine
 *
 * Ereignisse:
 *
 * 1. Du öffnest eine Truhe mit 250 Rubinen.
 * 2. Du kaufst einen Hylia-Schild für 180 Rubine.
 * 3. Eine Große Fee verdoppelt deine Rubine.
 * 4. Ein Yiga-Bandit stiehlt die Hälfte deiner Rubine.
 * 5. Du findest einen grünen Rubin im Gras.
 * 6. Du verlierst einen Rubin beim Klettern.
 *
 * Verwende dabei folgende Operatoren:
 *
 * +=, -=, *=, /=, ++, --
 *
 * Gib nach jedem Ereignis deinen Rubinbestand aus.
 *
 * Kontrollwerte:
 *
 * Startbestand: 500
 * Nach Schatzfund: 750
 * Nach Schildkauf: 570
 * Nach der Großen Fee: 1140
 * Nach dem Diebstahl: 570
 * Nach Rubin-Fund: 571
 * Nach Rubin-Verlust: 570
 *
 * BONUS:
 *
 * Verteile die Rubine auf 8 Bewohner von Kakariko.
 * Ermittle mit %= den verbleibenden Rest.
 *
 * Kontrollwert: 2 Rubine
 *
 * Lernziel:
 * Zuweisungsoperatoren, Inkrement, Dekrement, Modulo
 *
 * ------------------------------------------------------------
 *
 * SCHREIN 6 - Die Prüfung der Göttin Hylia
 *
 * Schwierigkeit: 3/5
 * Belohnung: 350 XP
 * Klassenname: GoettinnenPruefung
 *
 * Du möchtest deine Herzcontainer und Segenslichter
 * durch verschiedene Abenteuer vermehren.
 *
 * Startwerte:
 *
 * - Herzcontainer: 3
 * - Segenslichter: 0
 *
 * Ereignisse:
 *
 * 1. Du erhältst 4 Segenslichter.
 * 2. Du tauschst 4 Segenslichter gegen einen Herzcontainer.
 * 3. Du erhältst weitere 8 Segenslichter.
 * 4. Die Göttin Hylia verdoppelt deine Segenslichter.
 * 5. Du opferst 4 Segenslichter für einen Herzcontainer.
 * 6. Ein Fluch raubt dir einen Herzcontainer.
 *
 * Verwende Zuweisungsoperatoren, ++ und --.
 *
 * Gib nach jedem Ereignis die veränderten Werte aus.
 *
 * Kontrollwerte am Ende:
 *
 * Herzcontainer: 4
 * Segenslichter: 12
 *
 * GEHEIME ZUSATZAUFGABE:
 *
 * Untersuche den Unterschied zwischen:
 *
 * System.out.println(herzen++);
 * System.out.println(++herzen);
 *
 * Setze die Herzen vor jedem Versuch auf denselben Wert.
 * Erkläre den Unterschied in einem Kommentar.
 *
 * Lernziel:
 * Zuweisungsoperatoren, Inkrement, Dekrement,
 * Präfix und Postfix
 *
 * ============================================================
 * REGION 4 - DER BASAR VON GERUDO
 * ============================================================
 *
 * SCHREIN 7 - Terris geheimnisvoller Laden
 *
 * Schwierigkeit: 4/5
 * Belohnung: 500 XP
 * Klassenname: TerrisLaden
 *
 * Der reisende Händler Terri verkauft seltene Waren.
 * Für diese Prüfung verwendet er eine Sonderwährung,
 * bei der auch Bruchteile von Rubinen erlaubt sind.
 *
 * Rundungsfehler werden nicht akzeptiert!
 *
 * Verwende BigDecimal für sämtliche Geldbeträge.
 * Importiere dafür java.math.BigDecimal.
 *
 * Startguthaben: 100.00 Rubine
 *
 * Einkaufsliste:
 *
 * - 5 Heiltränke zu jeweils 2.99 Rubinen
 * - 3 Ausdauertränke zu jeweils 1.49 Rubinen
 * - 1 antiker Pfeil für 19.99 Rubine
 *
 * Aufgaben:
 *
 * 1. Berechne die Gesamtkosten der Heiltränke.
 * 2. Berechne die Gesamtkosten der Ausdauertränke.
 * 3. Berechne die Gesamtkosten des Einkaufs.
 * 4. Ziehe die Kosten vom Startguthaben ab.
 * 5. Teile dein Restguthaben mit Zelda.
 * 6. Gib sämtliche Ergebnisse aus.
 *
 * Verwende alle vier BigDecimal-Methoden:
 *
 * - add()
 * - subtract()
 * - multiply()
 * - divide()
 *
 * Kontrollwerte:
 *
 * Heiltränke: 14.95
 * Ausdauertränke: 4.47
 * Antiker Pfeil: 19.99
 * Gesamtkosten: 39.41
 * Restguthaben: 60.59
 * Guthaben pro Person: 30.295
 *
 * BONUS:
 *
 * Berechne 0.1 + 0.2 einmal mit double und einmal
 * mit BigDecimal.
 *
 * Erkläre den Unterschied zwischen den Ergebnissen.
 *
 * Lernziel:
 * BigDecimal, Gleitkommazahlen, exakte Dezimalberechnungen
 *
 * ============================================================
 * REGION 5 - DER STALL AM TODESBERG
 * ============================================================
 *
 * SCHREIN 8 - Die Versorgung von Epona
 *
 * Schwierigkeit: 4/5
 * Belohnung: 600 XP
 * Klassenname: HyrulePferdeStall
 *
 * Der Stallmeister benötigt deine Hilfe.
 * Du sollst die Versorgung seiner Pferde sicherstellen.
 *
 * Im Stall befinden sich:
 *
 * - 4 Hylia-Pferde
 * - 3 königliche Pferde
 * - 2 Riesenpferde
 *
 * Täglicher Futterbedarf pro Pferd:
 *
 * - Hylia-Pferd: 12.5 kg
 * - Königliches Pferd: 8.5 kg
 * - Riesenpferd: 15.0 kg
 *
 * Weitere Informationen:
 *
 * - Futtervorrat: 1000 kg
 * - Futterpreis pro kg: 2.40 Rubine
 * - Eine Woche hat 7 Tage.
 * - Ein Kilogramm entspricht 1000 Gramm.
 *
 * Aufgaben:
 *
 * 1. Berechne die Gesamtanzahl aller Pferde.
 * 2. Berechne den Tagesbedarf jeder Pferdeart.
 * 3. Berechne den gesamten täglichen Futterbedarf.
 * 4. Berechne den Futterbedarf für eine Woche.
 * 5. Rechne den Wochenbedarf in Gramm um.
 * 6. Ziehe den Wochenbedarf vom Futtervorrat ab.
 * 7. Berechne die wöchentlichen Futterkosten.
 *    Verwende hierfür BigDecimal.
 * 8. Link bringt Epona in den Stall.
 *    Erhöhe die Anzahl der Hylia-Pferde um 1.
 * 9. Berechne den neuen täglichen Futterbedarf.
 *
 * Verwende Konstanten für unveränderliche Werte.
 * Beachte das EVA-Prinzip.
 *
 * Kontrollwerte:
 *
 * Anzahl Pferde: 9
 * Tagesbedarf Hylia-Pferde: 50.0 kg
 * Tagesbedarf königliche Pferde: 25.5 kg
 * Tagesbedarf Riesenpferde: 30.0 kg
 * Gesamter Tagesbedarf: 105.5 kg
 * Wochenbedarf: 738.5 kg
 * Wochenbedarf in Gramm: 738500.0 g
 * Restvorrat: 261.5 kg
 * Wochenkosten: 1772.40 Rubine
 * Neuer Tagesbedarf: 118.0 kg
 *
 * BONUS:
 *
 * Berechne, für wie viele vollständige Tage der
 * ursprüngliche Futtervorrat bei 9 Pferden ausreicht.
 *
 * Berechne außerdem, wie viel Futter danach übrig bleibt.
 *
 * Kontrollwerte:
 *
 * Vollständige Tage: 9
 * Restfutter: 50.5 kg
 *
 * Lernziel:
 * EVA-Prinzip, Konstanten, Datentypen, Rechenoperatoren,
 * Zuweisungsoperatoren, BigDecimal
 *
 * ============================================================
 * REGION 6 - SCHLOSS HYRULE
 * ============================================================
 *
 * SCHREIN 9 - Die letzte Schlacht gegen Ganondorf
 *
 * Schwierigkeit: 5/5
 * Belohnung: 1000 XP
 * Klassenname: GanondorfEndkampf
 *
 * Du hast alle Schreine gemeistert und das Master-Schwert
 * aus dem verlorenen Wald befreit.
 *
 * Ganondorf erwartet dich unter Schloss Hyrule.
 *
 * Jetzt musst du alles anwenden, was du gelernt hast.
 * Für diesen Kampf gelten eigene vereinfachte Spielregeln.
 *
 * LINKS STARTWERTE:
 *
 * - Name: Link
 * - Titel: Held von Hyrule
 * - Heldenrang: S
 * - Lebenspunkte: 150
 * - Ausdauer: 100
 * - Level: 10
 * - Grundschaden: 25
 * - Master-Schwert-Schaden: 15
 * - Kritischer Schadensmultiplikator: 2.5
 * - Rubine: 250.00
 * - Heiltränke: 3
 * - Master-Schwert vorhanden: true
 * - Zelda gerettet: false
 *
 * GANONDORFS STARTWERTE:
 *
 * - Name: Ganondorf
 * - Lebenspunkte: 250
 * - Rüstung: 10
 *
 * ------------------------------------------------------------
 * PHASE 1 - Der König der Dämonen
 * ------------------------------------------------------------
 *
 * Link greift Ganondorf mit dem Master-Schwert an.
 *
 * Schaden:
 *
 * Grundschaden + Master-Schwert-Schaden - Rüstung
 *
 * Ziehe den verursachten Schaden von Ganondorfs
 * Lebenspunkten ab.
 *
 * Ganondorf kontert und verursacht 45 Schaden.
 *
 * Gib die aktuellen Lebenspunkte beider Kämpfer aus.
 *
 * ------------------------------------------------------------
 * PHASE 2 - Die Macht der Verheerung
 * ------------------------------------------------------------
 *
 * Link benutzt einen Heiltrank.
 *
 * - Regeneriere 30 Lebenspunkte.
 * - Verringere die Anzahl der Heiltränke um 1.
 *
 * Anschließend führt Link einen kritischen Angriff aus.
 *
 * Schaden:
 *
 * (Grundschaden + Master-Schwert-Schaden)
 * multipliziert mit dem kritischen Multiplikator
 * minus Ganondorfs Rüstung.
 *
 * Der Angriff verbraucht 35 Ausdauerpunkte.
 *
 * Ganondorf kontert mit einem Verheerungsangriff.
 * Link verliert weitere 60 Lebenspunkte.
 *
 * Gib sämtliche veränderten Werte aus.
 *
 * ------------------------------------------------------------
 * PHASE 3 - Das Licht des Triforce
 * ------------------------------------------------------------
 *
 * Zelda überträgt die Kraft des Triforce auf Link.
 *
 * Link entfesselt den finalen Lichtangriff.
 *
 * - Schaden: 150
 * - Ausdauerkosten: 50
 *
 * Dieser Angriff ignoriert Ganondorfs Rüstung.
 *
 * Ziehe den Schaden von Ganondorfs Lebenspunkten ab.
 * Ziehe die Ausdauerkosten von Links Ausdauer ab.
 *
 * Ganondorf ist besiegt!
 *
 * ------------------------------------------------------------
 * PHASE 4 - Die Rettung von Hyrule
 * ------------------------------------------------------------
 *
 * - Erhöhe Links Level um 1.
 * - Ändere Zelda gerettet auf true.
 * - Link erhält 175.50 Rubine als Belohnung.
 * - Verwende BigDecimal für die Rubinberechnung.
 *
 * Link kehrt nach Kakariko zurück.
 * Dort kauft er zwei Heiltränke für jeweils 12.99 Rubine.
 *
 * - Berechne die Gesamtkosten der Heiltränke.
 * - Ziehe die Kosten von Links Rubinen ab.
 * - Erhöhe die Anzahl der Heiltränke.
 *
 * ------------------------------------------------------------
 * ABSCHLUSS - STATUS DES HELDEN
 * ------------------------------------------------------------
 *
 * Erstelle eine vollständige Statusübersicht.
 *
 * Erwartete Endausgabe:
 *
 * ========================================
 *       THE LEGEND OF ZELDA
 *         THE JAVA AWAKENING
 * ========================================
 *
 * Held: Link
 * Titel: Held von Hyrule
 * Heldenrang: S
 *
 * Level: 11
 * Lebenspunkte: 75
 * Ausdauer: 15
 * Heiltränke: 4
 * Rubine: 399.52
 *
 * Ganondorfs Lebenspunkte: -20.0
 * Master-Schwert vorhanden: true
 * Zelda gerettet: true
 *
 * ========================================
 *          HYRULE IST GERETTET!
 * ========================================
 *
 * ============================================================
 * MASTER-MODUS - GEHEIME ZUSATZAUFGABEN
 * ============================================================
 *
 * 1. Berechne, wie viel Prozent von Links ursprünglichen
 *    Lebenspunkten noch vorhanden sind.
 *
 * 2. Berechne, wie viel Prozent seiner ursprünglichen
 *    Ausdauer noch vorhanden sind.
 *
 * 3. Berechne den gesamten verursachten Schaden.
 *
 * 4. Berechne den durchschnittlichen Schaden pro Angriff.
 *
 * 5. Berechne, wie viele ganze Heiltränke Link sich mit
 *    seinen verbleibenden Rubinen noch kaufen könnte.
 *
 * 6. Berechne, wie viele Rubine nach diesem Einkauf
 *    übrig bleiben würden.
 *
 * Kontrollwerte:
 *
 * Verbleibende Lebenspunkte: 50.0 %
 * Verbleibende Ausdauer: 15.0 %
 * Gesamtschaden: 270.0
 * Durchschnittlicher Schaden: 90.0
 * Kaufbare Heiltränke: 30
 * Übrige Rubine: 9.82
 *
 * Hinweis für Aufgabe 5:
 *
 * Rechne mit ganzen Hundertstel-Rubinen, wenn du
 * ausschließlich die bisherigen Operatoren nutzen möchtest.
 *
 * ============================================================
 *              SHIEKAH-STEIN - QUESTLOG
 * ============================================================
 *
 * [ ] Schrein 1 - Links Erwachen              100 XP
 * [ ] Schrein 2 - Kochbuch von Hyrule         150 XP
 * [ ] Schrein 3 - Schatz der Bokblins         200 XP
 * [ ] Schrein 4 - Prüfung des Master-Schwerts 250 XP
 * [ ] Schrein 5 - Magischer Geldbeutel        300 XP
 * [ ] Schrein 6 - Prüfung der Göttin Hylia    350 XP
 * [ ] Schrein 7 - Terris Laden                500 XP
 * [ ] Schrein 8 - Versorgung von Epona        600 XP
 * [ ] Schrein 9 - Ganondorf                   1000 XP
 *
 * Abgeschlossene Schreine: 0 / 9
 * Gesammelte Erfahrungspunkte: 0 / 3450 XP
 *
 * ============================================================
 *                   DEIN HELDENRANG
 * ============================================================
 *
 *    0 XP - Bewohner von Hyrule
 *  250 XP - Reisender Abenteurer
 *  700 XP - Ritter von Hyrule
 * 1350 XP - Auserwählter der Göttin
 * 2450 XP - Träger des Master-Schwerts
 * 3450 XP - Legendärer Held des Triforce
 *
 * ============================================================
 *
 *                    /\
 *                   /  \
 *                  /____\
 *                 /\    /\
 *                /  \  /  \
 *               /____\/____\
 *
 *                  TRIFORCE
 *
 *             MUT - WEISHEIT - KRAFT
 *
 * ============================================================
 *               MAY THE TRIFORCE BE WITH YOU!
 * ============================================================
 */
}
