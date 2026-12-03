package tag04.uebungen.arrays;

public class Zelda {
    /*
 * =============================================================
 * ÜBUNG: THE LEGEND OF ZELDA - THE ARRAY OF TIME
 * =============================================================
 *
 * Bearbeitungszeit: ca. 30 Minuten
 *
 * LERNZIELE:
 *
 * - Arrays erstellen und befüllen
 * - Array-Elemente auslesen und verändern
 * - Array-Länge und Indizes verstehen
 * - Benutzereingaben mit Scanner
 * - Variablen und Datentypen
 * - Bedingungen und logische Operatoren
 * - Einfache for-Schleifen
 * - Zusammengehörige Arrays
 * - Arrays kopieren und ersetzen
 *
 * =============================================================
 * DIE GESCHICHTE
 * =============================================================
 *
 * Willkommen in Hyrule!
 *
 * Ganondorf hat erneut versucht, die Weltherrschaft
 * an sich zu reißen.
 *
 * Dieses Mal hat er allerdings nicht das Triforce gestohlen,
 * sondern Links Inventardatenbank gelöscht.
 *
 * Der aktuelle Zustand von Hyrule:
 *
 * - Link zerstört sämtliche Töpfe im Königreich.
 * - Zelda versucht, das letzte Backup wiederherzustellen.
 * - Ganondorf hat Administratorrechte.
 * - Navi wiederholt ununterbrochen Fehlermeldungen.
 * - Die Krogs verstecken sich vor dem IT-Support.
 * - Das Master-Schwert benötigt ein Firmware-Update.
 *
 * Das letzte Backup befindet sich im Tempel der Zeit.
 * Leider ist es 100 Jahre alt.
 *
 * Prinzessin Zelda hat euch deshalb beauftragt,
 * ein neues Inventarsystem für Link zu entwickeln.
 *
 * Projektname: HyruleOS
 * Betriebssystem: Triforce/Linux
 * Serverstandort: Schloss Hyrule
 * Entwicklungszeit: 30 Minuten
 * Startguthaben: 200 Rubine
 * Projektleiter: Eine sehr nervige Fee
 *
 * Navi:
 *
 * "HEY! LISTEN! YOUR CODE DOES NOT COMPILE!"
 *
 * =============================================================
 * AUFGABE 1 - LINKS INVENTAR (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens Hyrule
 * im Package tag04.
 *
 * Erstellt einen Scanner.
 *
 * Links Inventar besitzt insgesamt fünf Plätze.
 *
 * Erstellt ein String-Array mit fünf Plätzen.
 *
 * Die ersten drei Plätze sind bereits belegt:
 *
 * Index 0: Master-Schwert
 * Index 1: Hylia-Schild
 * Index 2: Bogen
 * Index 3: Frei
 * Index 4: Frei
 *
 * Erstellt zusätzlich folgende Variablen:
 *
 * - Anzahl der Gegenstände: 3    (int)
 * - Rubine: 200.0                (double)
 * - Lebensherzen: 10             (int)
 *
 * Gebt alle vorhandenen Gegenstände mithilfe
 * einer for-Schleife aus.
 *
 * Achtet darauf, nur die tatsächlich belegten
 * Array-Plätze auszugeben.
 *
 * Berechnet außerdem die Anzahl der freien Plätze.
 *
 * BEISPIELAUSGABE:
 *
 * ========================================
 *             HYRULE OS 1.0
 * ========================================
 *
 * [OK] Inventar geladen
 * [OK] Master-Schwert verbunden
 * [OK] Triforce erkannt
 * [WARNUNG] Navi kann nicht deaktiviert werden
 * [ERROR] Ganondorf besitzt Root-Rechte
 *
 * Links Inventar:
 *
 * 1. Master-Schwert
 * 2. Hylia-Schild
 * 3. Bogen
 *
 * Gegenstände: 3
 * Gesamtkapazität: 5
 * Freie Plätze: 2
 * Rubine: 200.0
 * Lebensherzen: 10
 *
 * =============================================================
 * AUFGABE 2 - DER HÄNDLER VON HYRULE (7 Minuten)
 * =============================================================
 *
 * Link besucht einen Händler.
 *
 * Der Händler bietet folgende Gegenstände an:
 *
 * ----------------------------------------
 * 1. Heiltrank              30 Rubine
 * 2. Bombentasche           50 Rubine
 * 3. Feuerpfeile            40 Rubine
 * 4. Magische Flasche       80 Rubine
 * 5. Krog-Samen              5 Rubine
 * 0. Nichts kaufen
 * ----------------------------------------
 *
 * Fragt den Benutzer, welchen Gegenstand
 * er kaufen möchte.
 *
 * Speichert die Auswahl als int.
 *
 * Erstellt zwei weitere Variablen:
 *
 * - Name des ausgewählten Gegenstands (String)
 * - Preis des Gegenstands             (double)
 *
 * Verwendet if, else if und else, um der Auswahl
 * den richtigen Gegenstand und Preis zuzuweisen.
 *
 * Ein Gegenstand darf nur gekauft werden, wenn:
 *
 * - Die Auswahl gültig ist.
 * - Link genügend Rubine besitzt.
 * - Noch ein Platz im Inventar frei ist.
 *
 * Verwendet dafür logische Operatoren.
 *
 * Bei erfolgreichem Kauf:
 *
 * - Speichert den Gegenstand am nächsten freien Index.
 * - Erhöht die Anzahl der Gegenstände um 1.
 * - Zieht den Preis von Links Rubinen ab.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Bei zu wenig Rubinen:
 *
 * "ERROR 402: Insufficient Rupees."
 *
 * Wenn das Inventar voll ist:
 *
 * "ERROR 507: Inventory storage exhausted."
 *
 * Bei einer ungültigen Auswahl:
 *
 * "ERROR 404: Item not found."
 *
 * Bei Auswahl 0 wird nichts gekauft.
 *
 * Wiederholt den Einkauf mithilfe einer for-Schleife
 * für insgesamt zwei Einkaufsmöglichkeiten.
 *
 * BEISPIEL:
 *
 * Welchen Gegenstand möchtest du kaufen? 1
 *
 * Heiltrank wurde gekauft!
 *
 * Inventar: 4/5
 * Verbleibende Rubine: 170.0
 *
 * Welchen Gegenstand möchtest du kaufen? 2
 *
 * Bombentasche wurde gekauft!
 *
 * Inventar: 5/5
 * Verbleibende Rubine: 120.0
 *
 * Navi:
 *
 * "HEY! LISTEN! Dein Inventar ist jetzt voll!"
 *
 * =============================================================
 * AUFGABE 3 - DAS MAGISCHE WAFFEN-UPGRADE (5 Minuten)
 * =============================================================
 *
 * Link besucht einen Schmied.
 *
 * Der Schmied kann einem Gegenstand einen neuen
 * legendären Namen geben.
 *
 * Gebt zunächst alle Gegenstände mit ihrer
 * Inventarnummer aus.
 *
 * Beispiel:
 *
 * 1. Master-Schwert
 * 2. Hylia-Schild
 * 3. Bogen
 * 4. Heiltrank
 * 5. Bombentasche
 *
 * Fragt anschließend:
 *
 * Welchen Gegenstand möchtest du verbessern?
 *
 * Speichert die Auswahl als int.
 *
 * Überprüft, ob die eingegebene Inventarnummer
 * gültig ist.
 *
 * Sie muss zwischen 1 und der Anzahl der
 * vorhandenen Gegenstände liegen.
 *
 * Bei einer gültigen Auswahl:
 *
 * - Gebt den bisherigen Namen aus.
 * - Fragt nach dem neuen Namen.
 * - Überschreibt das entsprechende Array-Element.
 * - Gebt eine Erfolgsmeldung aus.
 *
 * Das Upgrade ist in dieser Übung kostenlos.
 * Es verändert ausschließlich den Namen.
 *
 * Bei einer ungültigen Auswahl:
 *
 * "ERROR 404: Legendary item not found."
 *
 * ACHTUNG:
 *
 * Inventarnummern beginnen bei 1.
 * Array-Indizes beginnen bei 0.
 *
 * Rechnet die eingegebene Nummer entsprechend um.
 *
 * Der neue Name darf aus mehreren Wörtern bestehen.
 * Verwendet deshalb nextLine().
 *
 * Denkt an die nextLine()-Falle nach nextInt().
 *
 * BEISPIEL:
 *
 * Inventarnummer: 1
 *
 * Bisheriger Name: Master-Schwert
 * Neuer Name: Master-Schwert RGB Gaming Edition
 *
 * [OK] Waffe erfolgreich aktualisiert.
 * [OK] RGB-Beleuchtung aktiviert.
 * [OK] Ganondorf beeindruckt.
 *
 * =============================================================
 * AUFGABE 4 - DIE KAMPFKRAFT DES INVENTARS (8 Minuten)
 * =============================================================
 *
 * Link möchte sich auf den nächsten Dungeon vorbereiten.
 *
 * Jeder Gegenstand erhält dafür einen virtuellen
 * Stärkewert zwischen 0 und 100.
 *
 * Erstellt ein int-Array, in dem die Stärkewerte
 * der Gegenstände gespeichert werden.
 *
 * Das Array soll genauso viele Plätze besitzen
 * wie das Array mit den Gegenstandsnamen.
 *
 * Beide Arrays gehören logisch zusammen.
 *
 * Beispiel:
 *
 * Index   Gegenstand                          Stärke
 * ---------------------------------------------------
 *   0     Master-Schwert RGB Gaming Edition     80
 *   1     Hylia-Schild                          50
 *   2     Bogen                                 30
 *   3     Heiltrank                             20
 *   4     Bombentasche                          40
 *
 * Mithilfe des gleichen Index können wir auf
 * einen Gegenstand und seinen Stärkewert zugreifen.
 *
 * Erstellt eine for-Schleife, die alle vorhandenen
 * Gegenstände durchläuft.
 *
 * Fragt bei jedem Gegenstand:
 *
 * Wie hoch ist die Stärke von [Gegenstand]?
 *
 * Speichert die Eingabe am entsprechenden Index
 * im Stärke-Array.
 *
 * Gültige Stärkewerte liegen zwischen 0 und 100.
 *
 * Bei einer ungültigen Eingabe:
 *
 * - Gebt eine Fehlermeldung aus.
 * - Speichert stattdessen den Wert 0.
 *
 * "ERROR: Item stats corrupted."
 *
 * Erstellt zusätzlich eine Variable, in der ihr
 * sämtliche Stärkewerte zusammenrechnet.
 *
 * Berechnet anschließend:
 *
 * Gesamtstärke = Summe aller Stärkewerte
 *
 * Heldenstärke = Gesamtstärke + Lebensherzen * 5
 *
 * BEISPIEL:
 *
 * Master-Schwert RGB Gaming Edition: 80
 * Hylia-Schild:                      50
 * Bogen:                             30
 * Heiltrank:                         20
 * Bombentasche:                      40
 *
 * Gesamtstärke: 220
 * Lebensherzen: 10
 * Heldenstärke: 270
 *
 * Sämtliche Stärkewerte sind frei erfundene
 * Spielregeln für diese Programmierübung.
 *
 * =============================================================
 * AUFGABE 5 - DER DUNGEON VON GANONDORF (5 Minuten)
 * =============================================================
 *
 * Zelda benötigt einen vollständigen Inventarbericht,
 * bevor Link den Dungeon betreten darf.
 *
 * Gebt mithilfe einer for-Schleife alle Gegenstände
 * und ihre jeweiligen Stärkewerte aus.
 *
 * Bestimmt zusätzlich die Seltenheitsklasse
 * jedes Gegenstands.
 *
 * -------------------------------------------------------------
 * Stärke              Seltenheit
 * -------------------------------------------------------------
 * 80 bis 100          Legendär
 * 60 bis 79           Episch
 * 40 bis 59           Selten
 * 20 bis 39           Gewöhnlich
 * 1 bis 19            Praktikanten-Ausrüstung
 * 0                   Dekorationsgegenstand
 * -------------------------------------------------------------
 *
 * Verwendet if, else if und else.
 *
 * Link darf den Dungeon betreten, wenn:
 *
 * - Er mindestens drei Gegenstände besitzt.
 * - Er mindestens fünf Lebensherzen besitzt.
 * - Seine Heldenstärke mindestens 200 beträgt.
 *
 * Verwendet dafür logische Operatoren.
 *
 * Wenn alle Voraussetzungen erfüllt sind:
 *
 * "DUNGEON UNLOCKED!"
 * "Ganondorf wartet bereits auf dich."
 *
 * Andernfalls:
 *
 * "ACCESS DENIED!"
 * "Du solltest noch ein paar Nebenquests erledigen."
 *
 * =============================================================
 * BEISPIEL EINES ABSCHLUSSBERICHTS
 * =============================================================
 *
 * ========================================
 *           HYRULE INVENTORY REPORT
 * ========================================
 *
 * 1. Master-Schwert RGB Gaming Edition
 *    Stärke: 80
 *    Seltenheit: Legendär
 *
 * 2. Hylia-Schild
 *    Stärke: 50
 *    Seltenheit: Selten
 *
 * 3. Bogen
 *    Stärke: 30
 *    Seltenheit: Gewöhnlich
 *
 * 4. Heiltrank
 *    Stärke: 20
 *    Seltenheit: Gewöhnlich
 *
 * 5. Bombentasche
 *    Stärke: 40
 *    Seltenheit: Selten
 *
 * ----------------------------------------
 *
 * Gegenstände:          5
 * Gesamtkapazität:      5
 * Freie Plätze:         0
 *
 * Rubine:             120.0
 * Lebensherzen:        10
 * Gesamtstärke:       220
 * Heldenstärke:       270
 *
 * DUNGEON UNLOCKED!
 *
 * ========================================
 *
 * Zelda: "Endlich funktioniert das Inventar!"
 * Link: "..."
 * Ganondorf: "Wer hat meine Adminrechte entfernt?"
 * Navi: "HEY! LISTEN!"
 *
 * =============================================================
 * BONUS 1 - DER KROG UND DAS VOLLE ARRAY
 * =============================================================
 *
 * Link trifft einen Krog namens Maronus.
 *
 * Maronus bietet Link einen zusätzlichen Inventarplatz
 * an, wenn dieser genügend Rubine besitzt.
 *
 * Die Inventarerweiterung kostet 50 Rubine.
 *
 * Fragt den Benutzer:
 *
 * Möchtest du dein Inventar erweitern? true/false
 *
 * Wenn der Benutzer zustimmt UND genügend
 * Rubine besitzt:
 *
 * - Erstellt ein neues String-Array, das einen
 *   Platz größer ist als das bisherige Array.
 *
 * - Verwendet die bisherige Array-Länge + 1.
 *
 * - Kopiert mithilfe einer for-Schleife alle
 *   bisherigen Gegenstände in das neue Array.
 *
 * - Weist das neue Array der bisherigen
 *   Array-Variable zu.
 *
 * - Vergrößert und kopiert auch das Stärke-Array,
 *   sofern ihr Aufgabe 4 bereits umgesetzt habt.
 *
 * - Zieht 50 Rubine vom Guthaben ab.
 *
 * Als Geschenk erhält Link einen neuen Gegenstand:
 *
 * "Legendärer Krog-Samen"
 *
 * Speichert diesen am nächsten freien Index.
 * Erhöht die Anzahl der Gegenstände.
 *
 * Der Krog-Samen besitzt einen Stärkewert von 10.
 * Falls ihr die Stärkeberechnung umgesetzt habt,
 * aktualisiert auch Gesamtstärke und Heldenstärke.
 *
 * Gebt anschließend das aktualisierte Inventar aus.
 *
 * BEISPIEL BEI EINEM VOLLEN INVENTAR:
 *
 * Alte Kapazität: 5
 * Neue Kapazität: 6
 *
 * 1. Master-Schwert RGB Gaming Edition
 * 2. Hylia-Schild
 * 3. Bogen
 * 4. Heiltrank
 * 5. Bombentasche
 * 6. Legendärer Krog-Samen
 *
 * Verbleibende Rubine: 70.0
 *
 * Maronus:
 *
 * "Jahaha! Du hast dein Array erweitert!"
 *
 * WICHTIG:
 *
 * Das ursprüngliche Array wurde nicht vergrößert.
 *
 * Ihr habt ein neues Array erstellt, die bisherigen
 * Werte kopiert und das alte Array ersetzt.
 *
 * =============================================================
 * BONUS 2 - WO IST DAS MASTER-SCHWERT?
 * =============================================================
 *
 * Link hat vergessen, wo sich ein bestimmter
 * Gegenstand in seinem Inventar befindet.
 *
 * Fragt den Benutzer nach einem Gegenstandsnamen.
 *
 * Durchsucht die belegten Plätze des Arrays
 * mithilfe einer for-Schleife.
 *
 * Verwendet equalsIgnoreCase() für den Vergleich.
 *
 * Erstellt eine boolean-Variable namens gefunden.
 *
 * Wenn der Gegenstand gefunden wurde:
 *
 * - Gebt seinen Namen aus.
 * - Gebt seinen Array-Index aus.
 * - Gebt seine Inventarnummer aus.
 * - Gebt seinen Stärkewert aus, falls vorhanden.
 * - Setzt gefunden auf true.
 * - Beendet die Suche mit break.
 *
 * Wenn der Gegenstand nicht gefunden wurde:
 *
 * "ERROR 404: Item not found."
 * "Hast du schon unter dem nächsten Topf nachgesehen?"
 *
 * =============================================================
 * BONUS 3 - DIE LEGENDÄRSTE WAFFE
 * =============================================================
 *
 * Findet mithilfe einer for-Schleife heraus,
 * welcher Gegenstand den höchsten Stärkewert besitzt.
 *
 * Speichert dazu:
 *
 * - Den bisher höchsten Stärkewert
 * - Den Index des entsprechenden Gegenstands
 *
 * Vergleicht bei jedem Schleifendurchlauf den
 * aktuellen Stärkewert mit dem bisherigen Maximum.
 *
 * Bei einem Gleichstand gewinnt der erste Gegenstand
 * mit dem höchsten Stärkewert.
 *
 * BEISPIEL:
 *
 * ========================================
 *          LEGENDARY ITEM DETECTED
 * ========================================
 *
 * Gegenstand: Master-Schwert RGB Gaming Edition
 * Stärke: 80
 *
 * Ganondorf:
 *
 * "Warum hat dieses Schwert eine Gaming-Beleuchtung?"
 *
 * =============================================================
 * BONUS 4 - LINKS TOPF-ZERSTÖRUNGS-SIMULATOR
 * =============================================================
 *
 * Link entdeckt fünf Töpfe.
 *
 * Erstellt folgendes int-Array:
 *
 * Index 0: 5 Rubine
 * Index 1: 20 Rubine
 * Index 2: 0 Rubine
 * Index 3: 50 Rubine
 * Index 4: 10 Rubine
 *
 * Fragt den Benutzer, welchen Topf er zerstören möchte.
 *
 * Überprüft, ob die eingegebene Topfnummer gültig ist.
 *
 * Bei einer gültigen Auswahl:
 *
 * - Gebt die enthaltenen Rubine aus.
 * - Addiert die Rubine zu Links Guthaben.
 * - Setzt den entsprechenden Array-Wert auf 0.
 *
 * Dadurch können die Rubine nicht mehrfach
 * eingesammelt werden.
 *
 * Wiederholt die Auswahl, bis der Benutzer 0 eingibt.
 *
 * BEISPIEL:
 *
 * Welchen Topf möchtest du zerstören? 4
 *
 * Du hast 50 Rubine gefunden!
 *
 * Welchen Topf möchtest du zerstören? 4
 *
 * Dieser Topf enthält keine Rubine mehr.
 *
 * Dorfbewohner:
 *
 * "Warum zerstört dieser Typ meine Einrichtung?"
 *
 * Link:
 *
 * "..."
 *
 * =============================================================
 * BONUS 5 - DIE DREI TEILE DES TRIFORCE
 * =============================================================
 *
 * Erstellt ein String-Array mit folgenden Werten:
 *
 * "Mut"
 * "Weisheit"
 * "Kraft"
 *
 * Erstellt zusätzlich ein boolean-Array mit drei Plätzen.
 *
 * Dieses Array speichert, welche Triforce-Teile
 * Link bereits gesammelt hat.
 *
 * Zu Beginn besitzt Link keinen der drei Teile.
 *
 * Fragt den Benutzer für jedes Triforce-Teil:
 *
 * Hast du [Name des Triforce-Teils] gefunden?
 * true/false
 *
 * Speichert die Eingabe am entsprechenden Index.
 *
 * Gebt anschließend alle drei Teile und ihren Status aus.
 *
 * BEISPIEL:
 *
 * Mut: Gefunden
 * Weisheit: Gefunden
 * Kraft: Nicht gefunden
 *
 * Wenn alle drei Teile gefunden wurden:
 *
 * "TRIFORCE COMPLETE!"
 * "Die legendäre Macht wurde freigeschaltet."
 *
 * Andernfalls:
 *
 * "MAIN QUEST INCOMPLETE."
 *
 * =============================================================
 * BONUS 6 - DER HEILTRANK
 * =============================================================
 *
 * Link hat im Dungeon Lebensherzen verloren.
 *
 * Setzt seine Lebensherzen auf 3.
 *
 * Durchsucht das Inventar nach einem Gegenstand
 * mit dem Namen "Heiltrank".
 *
 * Wenn ein Heiltrank vorhanden ist:
 *
 * - Fragt den Benutzer, ob er ihn trinken möchte.
 * - Bei Zustimmung erhält Link fünf Lebensherzen.
 * - Link kann maximal zehn Lebensherzen besitzen.
 * - Entfernt den Heiltrank aus dem Inventar.
 *
 * ACHTUNG:
 *
 * Wenn ihr einen Gegenstand aus dem Array entfernt,
 * müssen alle nachfolgenden Gegenstände einen
 * Platz nach vorne verschoben werden.
 *
 * Verschiebt auch die dazugehörigen Stärkewerte,
 * sofern das Stärke-Array bereits existiert.
 *
 * Setzt anschließend den letzten bisher belegten
 * Platz im String-Array auf null.
 *
 * Setzt den entsprechenden Stärkewert auf 0.
 *
 * Verringert die Anzahl der Gegenstände um 1.
 *
 * Aktualisiert anschließend die Gesamtstärke
 * und die Heldenstärke, falls vorhanden.
 *
 * Dadurch entsteht keine Lücke im Inventar.
 *
 * Wenn kein Heiltrank vorhanden ist:
 *
 * "ERROR 404: Potion not found."
 *
 * Navi:
 *
 * "HEY! LISTEN! Du hast nur noch drei Herzen!"
 *
 * Link:
 *
 * "Das weiß ich."
 *
 * Navi:
 *
 * "HEY! LISTEN!"
 *
 * =============================================================
 * BONUS 7 - DAS INTERAKTIVE HYRULE-MENÜ
 * =============================================================
 *
 * Erweitert das Programm um ein Menü.
 *
 * Das Menü soll immer wieder angezeigt werden,
 * bis der Benutzer die Option 0 auswählt.
 *
 * ========================================
 *              HYRULE OS
 * ========================================
 *
 * 1. Inventar anzeigen
 * 2. Gegenstand kaufen
 * 3. Gegenstand umbenennen
 * 4. Gegenstand suchen
 * 5. Inventar erweitern
 * 6. Rubine anzeigen
 * 7. Töpfe zerstören
 * 8. Heiltrank verwenden
 * 9. Dungeon betreten
 * 0. Spiel beenden
 *
 * ========================================
 *
 * Verwendet eine while- oder do-while-Schleife.
 *
 * Achtet darauf, dass gekaufte Gegenstände auch
 * einen Stärkewert erhalten, falls ihr das
 * Stärke-Array verwendet.
 *
 * Berechnet die Heldenstärke nach Änderungen neu.
 *
 * Bereits zerstörte Töpfe dürfen beim erneuten
 * Öffnen des Menüs keine neuen Rubine enthalten.
 *
 * Bei Auswahl 0:
 *
 * "SAVING GAME..."
 * "SAVING INVENTORY..."
 * "DISCONNECTING TRIFORCE..."
 * "TRYING TO DISABLE NAVI..."
 * "ERROR: Navi cannot be terminated."
 *
 * =============================================================
 * BONUS 8 - DAS GEHEIME ENDE
 * =============================================================
 *
 * Ein geheimnisvoller Händler erscheint in Hyrule.
 *
 * Sein Name lautet Günther.
 *
 * Beruf: Dunkler Geschäftsführer
 * Spezialfähigkeit: Weltherrschaft
 * Lieblingsgegenstand: Legendärer Thunfisch
 *
 * Wenn sich ein Gegenstand mit dem Namen
 * "Legendärer Thunfisch" im Inventar befindet
 * UND Link alle drei Triforce-Teile besitzt,
 * erscheint folgende Meldung:
 *
 * "SECRET ENDING UNLOCKED!"
 *
 * Günther hat Hyrule übernommen.
 *
 * Seine erste Amtshandlung:
 *
 * - Ganondorf wird zum Praktikanten degradiert.
 * - Zelda übernimmt die Buchhaltung.
 * - Link wird professioneller Topfzerstörer.
 * - Mousse erhält das legendäre Schuh-Schwert.
 * - Loop verwaltet den Triforce-Server.
 * - Echo übernimmt die Aufgaben von Navi.
 * - Thunfisch wird zur offiziellen Währung.
 *
 * Navi:
 *
 * "HEY! LISTEN!"
 *
 * Echo:
 *
 * "ERROR! ERROR! ERROR!"
 *
 * Günther:
 *
 * "Ich brauche dringend ein neues Management-Team."
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TEST 1 - DER ERFOLGREICHE EINKAUF
 *
 * Startguthaben: 200 Rubine
 *
 * Erster Einkauf: Heiltrank für 30 Rubine
 * Zweiter Einkauf: Bombentasche für 50 Rubine
 *
 * Erwartung:
 *
 * 5 Gegenstände
 * 0 freie Plätze
 * 120 Rubine
 *
 * -------------------------------------------------------------
 *
 * TEST 2 - LINK HAT KEIN GELD
 *
 * Setzt das Startguthaben auf 20 Rubine.
 *
 * Erster Einkauf: Magische Flasche für 80 Rubine
 * Zweiter Einkauf: Krog-Samen für 5 Rubine
 *
 * Erwartung:
 *
 * Magische Flasche wird nicht gekauft.
 * Krog-Samen wird gekauft.
 *
 * 4 Gegenstände
 * 1 freier Platz
 * 15 Rubine
 * Keine Lücke im Array.
 *
 * -------------------------------------------------------------
 *
 * TEST 3 - DER UNGÜLTIGE INVENTARPLATZ
 *
 * Beim Umbenennen wird die Inventarnummer 99 eingegeben.
 *
 * Erwartung:
 *
 * ERROR 404: Legendary item not found.
 *
 * Keine ArrayIndexOutOfBoundsException.
 *
 * -------------------------------------------------------------
 *
 * TEST 4 - DAS ÜBERTRIEBENE MASTER-SCHWERT
 *
 * Für einen Gegenstand wird die Stärke 9999 eingegeben.
 *
 * Erwartung:
 *
 * Fehlermeldung.
 * Im Stärke-Array wird 0 gespeichert.
 *
 * -------------------------------------------------------------
 *
 * TEST 5 - DER LEGENDÄRE HELD
 *
 * Gegenstände: 5
 * Lebensherzen: 10
 *
 * Stärkewerte:
 *
 * Master-Schwert: 80
 * Hylia-Schild:   50
 * Bogen:          30
 * Heiltrank:      20
 * Bombentasche:   40
 *
 * Erwartung:
 *
 * Gesamtstärke: 220
 * Heldenstärke: 270
 *
 * DUNGEON UNLOCKED!
 *
 * -------------------------------------------------------------
 *
 * TEST 6 - LINK IST NOCH NICHT BEREIT
 *
 * Gegenstände: 3
 * Lebensherzen: 10
 *
 * Alle Gegenstände besitzen eine Stärke von 10.
 *
 * Erwartung:
 *
 * Gesamtstärke: 30
 * Heldenstärke: 80
 *
 * ACCESS DENIED!
 *
 * -------------------------------------------------------------
 *
 * TEST 7 - DAS INVENTAR WIRD ERWEITERT
 *
 * Gegenstände: 5
 * Kapazität: 5
 * Rubine: 120
 *
 * Link kauft die Inventarerweiterung.
 *
 * Erwartung:
 *
 * Neue Kapazität: 6
 * Gegenstände: 6
 * Rubine: 70
 *
 * Alle bisherigen Gegenstände bleiben erhalten.
 * Legendärer Krog-Samen wurde hinzugefügt.
 *
 * -------------------------------------------------------------
 *
 * TEST 8 - DER UNENDLICHE RUBIN-GLITCH
 *
 * Link zerstört denselben Topf zweimal.
 *
 * Der Topf enthielt ursprünglich 50 Rubine.
 *
 * Erwartung:
 *
 * Erster Versuch: +50 Rubine
 * Zweiter Versuch: +0 Rubine
 *
 * Kein unendliches Geld durch einen Programmierfehler.
 *
 * =============================================================
 * HINWEISE
 * =============================================================
 *
 * Ihr benötigt ausschließlich bisher behandelte Themen:
 *
 * - Variablen
 * - Datentypen
 * - Operatoren
 * - Bedingungen
 * - Logische Operatoren
 * - Scanner
 * - Arrays
 * - Schleifen
 * - Stringvergleiche
 *
 * Ihr benötigt KEINE ArrayList.
 * Ihr benötigt KEINE selbst geschriebenen Methoden.
 * Ihr benötigt KEINE zusätzlichen Klassen.
 * Ihr benötigt KEINE Exception-Behandlung.
 * Ihr benötigt KEINE Okarina.
 * Ihr benötigt KEINEN Enterhaken.
 * Ihr benötigt KEINE 900 Krog-Samen.
 * Ihr benötigt KEIN Nintendo-Online-Abonnement.
 *
 * Ihr dürft davon ausgehen, dass der Benutzer
 * bei Zahleneingaben tatsächlich Zahlen eingibt.
 *
 * Achtet besonders auf:
 *
 * - Array-Indizes beginnen bei 0.
 * - .length liefert die Kapazität des Arrays.
 * - Nicht jeder Array-Platz muss belegt sein.
 * - Arrays besitzen eine feste Länge.
 * - Zusammengehörige Werte besitzen denselben Index.
 * - Strings werden mit equals() verglichen.
 * - nextLine() nach numerischen Eingaben beachten.
 *
 * Vergesst nicht, den Scanner am Ende zu schließen.
 *
 * Die Bonusaufgaben sind freiwillig.
 * Bonusaufgaben mit Stärkewerten setzen Aufgabe 4 voraus.
 *
 * =============================================================
 * VIEL ERFOLG, HELDEN VON HYRULE!
 * =============================================================
 *
 * Die goldenen Regeln von Hyrule:
 *
 * 1. Niemals Strings mit == vergleichen.
 *
 * 2. Niemals einen ungültigen Array-Index betreten.
 *
 * 3. Niemals Ganondorf Administratorrechte geben.
 *
 * 4. Niemals ohne Backup einen Dungeon betreten.
 *
 * 5. Niemals einen Heiltrank zweimal verwenden.
 *
 * 6. Niemals Navi in einer Endlosschleife starten.
 *
 * 7. Niemals freitags das Triforce deployen.
 *
 * =============================================================
 *
 * Die vollständige Zelda-Java-Spielreihe:
 *
 * The Legend of Zelda: The Variable of Time
 * The Legend of Zelda: Majora's Array
 * The Legend of Zelda: The Wind Compiler
 * The Legend of Zelda: Twilight Pointer
 * The Legend of Zelda: Skyward Scanner
 * The Legend of Zelda: Breath of the While
 * The Legend of Zelda: Tears of the Exception
 * The Legend of Zelda: Echoes of Java
 *
 * =============================================================
 *
 * [OK] Java detected
 * [OK] Scanner initialized
 * [OK] Inventory allocated
 * [OK] Master Sword connected
 * [OK] Triforce loaded
 * [ERROR] GanondorfException
 * [WARNUNG] Navi is still talking...
 *
 * IT'S DANGEROUS TO CODE ALONE.
 * TAKE THIS ARRAY!
 *
 * =============================================================
 */
}
