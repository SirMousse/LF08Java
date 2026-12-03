package tag04.uebungen.schleifen;

public class Zelda {
    /*
 * =============================================================
 * THE LEGEND OF ZELDA - THE INFINITE LOOP OF TIME
 * =============================================================
 *
 * Ganondorf hat Hyrule erneut ins Chaos gestürzt.
 *
 * Dieses Mal allerdings nicht mit dunkler Magie,
 * sondern mit schlecht programmiertem Java-Code.
 *
 * - Das Inventarsystem funktioniert nicht mehr.
 * - Händler befinden sich in Endlosschleifen.
 * - Gegner werden nicht korrekt gezählt.
 * - Navi gibt ununterbrochen Fehlermeldungen aus.
 * - Link zerstört Töpfe, um die IT-Abteilung zu finanzieren.
 *
 * Zelda hat euch damit beauftragt, HyruleOS zu entwickeln.
 *
 * Bewaffnet mit Java, einem Scanner und eurem bisherigen
 * Wissen macht ihr euch auf den Weg.
 *
 * =============================================================
 * BEVOR IHR ANFANGT
 * =============================================================
 *
 * Versucht zunächst, die Aufgabe ohne Java-Code zu lösen.
 *
 * Überlegt euch:
 *
 * - Was soll mein Programm machen?
 * - Welche Informationen benötige ich?
 * - Welche Variablen und Datentypen benötige ich?
 * - Welche Entscheidungen muss mein Programm treffen?
 * - Was muss wiederholt werden?
 * - Wann soll die Wiederholung beendet werden?
 *
 * Schreibt euren Lösungsweg zunächst als Kommentare.
 * Versucht anschließend, diese in Java-Code zu übersetzen.
 *
 * Ihr müsst nicht direkt die gesamte Lösung kennen.
 *
 * =============================================================
 * LEVEL 1 - LINK VS. TÖPFE
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: For-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Link betritt ein Haus mit zehn Töpfen.
 *
 * Da Link offenbar keine gesellschaftlichen Regeln kennt,
 * zerstört er sämtliche Töpfe.
 *
 * Gebt mithilfe einer for-Schleife folgende Meldungen aus:
 *
 * Link zerstört Topf 1
 * Link zerstört Topf 2
 * Link zerstört Topf 3
 * ...
 * Link zerstört Topf 10
 *
 * Nach der Schleife:
 *
 * "Alle Töpfe wurden zerstört."
 * "Der Hausbesitzer ruft die königliche Wache."
 *
 * BONUS:
 *
 * Jeder Topf enthält fünf Rubine.
 *
 * Berechnet mithilfe der Schleife, wie viele Rubine
 * Link insgesamt gesammelt hat.
 *
 * =============================================================
 * LEVEL 2 - DAS MASTER-SCHWERT
 * =============================================================
 *
 * Schwierigkeit: Sehr leicht
 * Thema: While-Schleife
 * Zeit: ca. 3 Minuten
 *
 * Link trainiert mit seinem Master-Schwert.
 *
 * Das Schwert besitzt zu Beginn 100 Energiepunkte.
 *
 * Jeder Trainingsschlag verbraucht zehn Energiepunkte.
 *
 * Solange noch Energie vorhanden ist, soll Link
 * weitere Trainingsschläge ausführen.
 *
 * Gebt nach jedem Schlag die verbleibende Energie aus.
 *
 * Beispiel:
 *
 * Link führt einen Schwerthieb aus!
 * Verbleibende Energie: 90
 *
 * Link führt einen Schwerthieb aus!
 * Verbleibende Energie: 80
 *
 * ...
 *
 * Verbleibende Energie: 0
 *
 * "ERROR: MasterSwordBatteryEmptyException"
 * "Bitte schließen Sie das Schwert an USB-C an."
 *
 * BONUS:
 *
 * Zählt, wie viele Schwerthiebe Link ausgeführt hat.
 *
 * =============================================================
 * LEVEL 3 - NAVI.EXE
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Scanner und Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Navi hat ein Softwareupdate erhalten.
 *
 * Leider wurde die Funktion zum Stummschalten vergessen.
 *
 * Fragt den Benutzer:
 *
 * - Was soll Navi sagen?
 * - Wie oft soll Navi es wiederholen?
 *
 * Beispiel:
 *
 * Nachricht: HEY! LISTEN!
 * Wiederholungen: 4
 *
 * Navi 1: HEY! LISTEN!
 * Navi 2: HEY! LISTEN!
 * Navi 3: HEY! LISTEN!
 * Navi 4: HEY! LISTEN!
 *
 * Bei mehr als zehn Wiederholungen:
 *
 * "WARNUNG: Link deaktiviert langsam seine Geduld."
 *
 * Bei einer Anzahl kleiner oder gleich 0:
 *
 * "Navi wurde erfolgreich stummgeschaltet."
 * "ACHIEVEMENT UNLOCKED: PEACE AND QUIET!"
 *
 * =============================================================
 * LEVEL 4 - FLUCHT AUS GANONDORFS SCHLOSS
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: While-Schleife und Scanner
 * Zeit: ca. 5 Minuten
 *
 * Ganondorfs Schloss beginnt einzustürzen.
 *
 * Fragt den Benutzer, wie viele Sekunden Link
 * noch zur Flucht bleiben.
 *
 * Zählt anschließend bis 1 herunter.
 *
 * Beispiel:
 *
 * Verbleibende Zeit: 5 Sekunden
 * Verbleibende Zeit: 4 Sekunden
 * Verbleibende Zeit: 3 Sekunden
 * Verbleibende Zeit: 2 Sekunden
 * Verbleibende Zeit: 1 Sekunde
 *
 * BOOOOOOM!
 *
 * "Link ist erfolgreich entkommen."
 * "Ganondorf lädt einen älteren Spielstand."
 *
 * Negative Zahlen und 0 sind nicht erlaubt.
 *
 * BONUS:
 *
 * Baut mithilfe von Thread.sleep(1000) und try-catch
 * eine Verzögerung von ungefähr einer Sekunde ein.
 *
 * Wird die Wartezeit unterbrochen, soll der Countdown
 * abgebrochen und keine erfolgreiche Flucht ausgegeben
 * werden.
 *
 * =============================================================
 * LEVEL 5 - DER HERZCONTAINER
 * =============================================================
 *
 * Schwierigkeit: Leicht
 * Thema: Do-While-Schleife und Bedingungen
 * Zeit: ca. 5 Minuten
 *
 * Link möchte seine Lebensenergie einstellen.
 *
 * In unserem Spiel darf Link zwischen einem
 * und maximal 20 Herzen besitzen.
 *
 * Fragt den Benutzer nach der Anzahl der Herzen.
 *
 * Solange die Eingabe ungültig ist, muss erneut
 * nach der Anzahl gefragt werden.
 *
 * Beispiel:
 *
 * Anzahl der Herzen: -5
 *
 * ERROR: Negative Lebensenergie existiert nicht.
 *
 * Anzahl der Herzen: 9999
 *
 * ERROR: Link hat offenbar Cheat Engine installiert.
 *
 * Anzahl der Herzen: 10
 *
 * Lebensenergie erfolgreich eingestellt.
 *
 * BONUS:
 *
 * Gebt abhängig von der Anzahl folgende Meldungen aus:
 *
 * 1 - 4 Herzen:
 * "Link sollte dringend einen Heiltrank suchen."
 *
 * 5 - 9 Herzen:
 * "Bereit für kleinere Abenteuer."
 *
 * 10 - 19 Herzen:
 * "Bereit für den nächsten Dungeon."
 *
 * 20 Herzen:
 * "ACHIEVEMENT: ABSOLUTE UNIT!"
 *
 * =============================================================
 * LEVEL 6 - DAS GEHEIME TOR DER ZEIT
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Strings, Scanner und Schleifen
 * Zeit: ca. 7 Minuten
 *
 * Link steht vor einem verschlossenen Tempel.
 *
 * Um den Tempel zu öffnen, benötigt er ein Passwort.
 *
 * Das korrekte Trainingspasswort lautet:
 *
 * Triforce1337
 *
 * Fragt den Benutzer so lange nach dem Passwort,
 * bis es korrekt eingegeben wurde.
 *
 * Groß- und Kleinschreibung müssen berücksichtigt werden.
 *
 * Bei falschem Passwort:
 *
 * "ACCESS DENIED!"
 * "Navi: Vielleicht solltest du besser zuhören!"
 *
 * Bei korrektem Passwort:
 *
 * "ACCESS GRANTED!"
 * "Der Tempel der Zeit wurde geöffnet."
 *
 * BONUS:
 *
 * Link besitzt maximal drei Versuche.
 *
 * Gebt nach jedem falschen Versuch aus, wie viele
 * Versuche noch vorhanden sind.
 *
 * Wenn alle Versuche verbraucht wurden:
 *
 * "TEMPLE LOCKED!"
 * "Link versucht jetzt, die Tür mit Bomben zu öffnen."
 *
 * =============================================================
 * LEVEL 7 - LINK BRAUCHT EINEN NEUEN SCHILD
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: While-Schleife und Berechnungen
 * Zeit: ca. 7 Minuten
 *
 * Link möchte einen neuen Hylia-Schild kaufen.
 *
 * Preis: 500 Rubine
 * Startguthaben: 0 Rubine
 *
 * Fragt den Benutzer wiederholt, wie viele Rubine
 * Link durch das Zerstören von Töpfen gesammelt hat.
 *
 * Addiert jede gültige Menge zum Guthaben.
 *
 * Die eingegebene Menge muss größer als 0 sein.
 *
 * Gebt nach jeder gültigen Eingabe aus:
 *
 * - Aktuelles Guthaben
 * - Noch benötigte Rubine (mindestens 0)
 *
 * Sobald mindestens 500 Rubine vorhanden sind,
 * wird der Schild automatisch gekauft.
 *
 * Zieht den Kaufpreis vom Guthaben ab.
 *
 * Beispiel:
 *
 * Gesammelte Rubine: 200
 * Guthaben: 200
 * Fehlende Rubine: 300
 *
 * Gesammelte Rubine: 350
 *
 * ACHIEVEMENT UNLOCKED: HYLIAN SHIELD!
 * Verbleibende Rubine: 50
 *
 * "Die Topfindustrie meldet Rekordumsätze."
 *
 * =============================================================
 * LEVEL 8 - LINKS INVENTAR
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays und For-Schleifen
 * Zeit: ca. 5 Minuten
 *
 * Erstellt ein String-Array mit folgenden Gegenständen:
 *
 * Master-Schwert
 * Hylia-Schild
 * Bogen
 * Bombentasche
 * Heiltrank
 *
 * Gebt sämtliche Gegenstände mithilfe einer for-Schleife
 * aus.
 *
 * Beispiel:
 *
 * Inventarplatz 1: Master-Schwert
 * Inventarplatz 2: Hylia-Schild
 * Inventarplatz 3: Bogen
 * Inventarplatz 4: Bombentasche
 * Inventarplatz 5: Heiltrank
 *
 * Verwendet die Länge des Arrays als Schleifenbedingung.
 *
 * BONUS:
 *
 * Gebt für jeden Gegenstand eine individuelle
 * Beschreibung aus.
 *
 * Master-Schwert:
 * "Legendäre Waffe. Benötigt gelegentlich ein Update."
 *
 * Hylia-Schild:
 * "Schützt vor Gegnern, nicht vor schlechten Entscheidungen."
 *
 * Bogen:
 * "Für Probleme, die weiter entfernt sind."
 *
 * Bombentasche:
 * "Für Probleme, die nicht mehr existieren sollen."
 *
 * Heiltrank:
 * "Flüssiges Undo für Lebensenergie."
 *
 * =============================================================
 * LEVEL 9 - MARONUS UND DAS NEUE INVENTAR
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Scanner, Arrays und Schleifen
 * Zeit: ca. 10 Minuten
 *
 * Maronus bietet Link ein neues Inventar an.
 *
 * Fragt den Benutzer, wie viele Inventarplätze
 * das neue Inventar besitzen soll.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Ungültige Eingaben müssen wiederholt werden.
 *
 * Erstellt anhand dieser Anzahl ein String-Array.
 *
 * Fragt anschließend für jeden Inventarplatz
 * nach einem Gegenstand.
 *
 * Speichert die Gegenstände im Array.
 *
 * Gebt am Ende das vollständige Inventar aus.
 *
 * Beispiel:
 *
 * Anzahl der Inventarplätze: 3
 *
 * Gegenstand 1: Feuerpfeile
 * Gegenstand 2: Magische Flasche
 * Gegenstand 3: Legendärer Holzlöffel
 *
 * ========================================
 *              LINK'S INVENTORY
 * ========================================
 *
 * Platz 1: Feuerpfeile
 * Platz 2: Magische Flasche
 * Platz 3: Legendärer Holzlöffel
 *
 * [OK] Inventar erfolgreich erstellt.
 *
 * Maronus: "SHAKALA!"
 *
 * BONUS:
 *
 * Leere Gegenstandsnamen sind nicht erlaubt.
 *
 * Fragt so lange erneut nach dem Namen,
 * bis eine gültige Eingabe erfolgt.
 *
 * =============================================================
 * LEVEL 10 - ERROR 404: MASTER-SCHWERT NOT FOUND
 * =============================================================
 *
 * Schwierigkeit: Mittel
 * Thema: Arrays, Scanner, Bedingungen und boolean
 * Zeit: ca. 7 Minuten
 *
 * Link hat sein Master-Schwert verlegt.
 *
 * Vermutlich liegt es zwischen 700 Krog-Samen.
 *
 * Erstellt folgendes Array:
 *
 * Heiltrank
 * Bogen
 * Krog-Samen
 * Master-Schwert
 * Hylia-Schild
 *
 * Fragt den Benutzer, welcher Gegenstand gesucht
 * werden soll.
 *
 * Durchsucht das Inventar mithilfe einer Schleife.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Beispiel:
 *
 * Gesuchter Gegenstand: master-schwert
 *
 * Gegenstand gefunden!
 * Name: Master-Schwert
 * Array-Index: 3
 * Inventarplatz: 4
 *
 * Wenn der Gegenstand nicht gefunden wurde:
 *
 * "ERROR 404: Item not found."
 *
 * Überlegt euch, wie ihr nach der Schleife feststellen
 * könnt, ob ein Gegenstand gefunden wurde.
 *
 * BONUS:
 *
 * Gebt aus, wie viele Inventarplätze bei der Suche
 * überprüft wurden.
 *
 * =============================================================
 * LEVEL 11 - GANONDORFS GEGNERSTATISTIK
 * =============================================================
 *
 * Schwierigkeit: Mittel bis schwer
 * Thema: Parallele Arrays, Schleifen und Berechnungen
 * Zeit: ca. 10 Minuten
 *
 * Zelda möchte wissen, wie gefährlich die Gegner
 * in Hyrule geworden sind.
 *
 * Erstellt zwei Arrays.
 *
 * Gegnernamen:
 *
 * Bokblin
 * Moblin
 * Leune
 * Schleim
 * Ganondorf
 *
 * Angriffsstärke:
 *
 * 20, 45, 80, 5, 100
 *
 * Beide Arrays gehören zusammen.
 *
 * Der Gegner an Index 0 besitzt die Angriffsstärke
 * aus Index 0 des anderen Arrays.
 *
 * Gebt zunächst alle Gegner mit ihrer Angriffsstärke aus.
 *
 * Berechnet anschließend:
 *
 * - Gesamte Angriffsstärke
 * - Durchschnittliche Angriffsstärke
 * - Höchste Angriffsstärke
 * - Niedrigste Angriffsstärke
 * - Name des stärksten Gegners
 * - Name des schwächsten Gegners
 *
 * Bei einem Gleichstand genügt jeweils der erste Gegner.
 *
 * Erwartetes Ergebnis:
 *
 * ========================================
 *          HYRULE THREAT ANALYSIS
 * ========================================
 *
 * Anzahl der Gegner: 5
 * Gesamte Angriffsstärke: 250
 * Durchschnitt: 50.0
 *
 * Stärkster Gegner: Ganondorf
 * Angriffsstärke: 100
 *
 * Schwächster Gegner: Schleim
 * Angriffsstärke: 5
 *
 * ========================================
 *
 * Ganondorf:
 * "Endlich eine Statistik, die meine Arbeit würdigt."
 *
 * BONUS:
 *
 * Lasst den Benutzer die Angriffsstärken selbst eingeben.
 *
 * Gültige Werte liegen zwischen 0 und 100.
 *
 * Ungültige Werte müssen erneut abgefragt werden.
 *
 * =============================================================
 * LEVEL 12 - DAS INVENTAR IST VOLL
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Arrays vergrößern und kopieren
 * Zeit: ca. 10 Minuten
 *
 * Link besitzt folgendes Inventar:
 *
 * Master-Schwert
 * Hylia-Schild
 * Bogen
 * Heiltrank
 * Krog-Samen
 *
 * Alle fünf Inventarplätze sind belegt.
 *
 * Link findet einen neuen Gegenstand:
 *
 * "Legendärer RGB-Gaming-Bumerang"
 *
 * Da Arrays eine feste Größe besitzen, kann der
 * Gegenstand nicht einfach angehängt werden.
 *
 * Eure Aufgabe:
 *
 * Erstellt ein neues Array, das einen Platz größer ist.
 *
 * Kopiert sämtliche bisherigen Gegenstände mithilfe
 * einer for-Schleife in das neue Array.
 *
 * Fügt anschließend den neuen Gegenstand hinzu.
 *
 * Ersetzt das bisherige Array durch das neue Array.
 *
 * Gebt das vollständige Inventar aus.
 *
 * Erwartete Ausgabe:
 *
 * Alte Kapazität: 5
 * Neue Kapazität: 6
 *
 * Platz 1: Master-Schwert
 * Platz 2: Hylia-Schild
 * Platz 3: Bogen
 * Platz 4: Heiltrank
 * Platz 5: Krog-Samen
 * Platz 6: Legendärer RGB-Gaming-Bumerang
 *
 * [OK] Inventory successfully upgraded.
 *
 * BONUS:
 *
 * Fragt den Benutzer, wie viele zusätzliche
 * Inventarplätze gekauft werden sollen.
 *
 * Ein zusätzlicher Platz kostet 50 Rubine.
 * Link besitzt 200 Rubine.
 *
 * Eine Erweiterung ist nur bei ausreichendem Guthaben
 * und einer Anzahl größer als 0 möglich.
 *
 * =============================================================
 * LEVEL 13 - DER KAMPF GEGEN GANONDORF
 * =============================================================
 *
 * Schwierigkeit: Schwer
 * Thema: Schleifen, Scanner, Bedingungen und Operatoren
 * Zeit: ca. 15 Minuten
 *
 * Link hat Ganondorf endlich gefunden.
 *
 * Entwickelt ein rundenbasiertes Kampfsystem.
 *
 * STARTWERTE:
 *
 * Link:
 *
 * Lebenspunkte: 100
 * Angriffsstärke: 25
 * Heiltränke: 3
 *
 * Ganondorf:
 *
 * Lebenspunkte: 150
 * Angriffsstärke: 20
 *
 * Solange beide Charaktere noch Lebenspunkte besitzen,
 * soll folgendes Kampfmenü angezeigt werden:
 *
 * ========================================
 *              BOSS FIGHT
 * ========================================
 *
 * 1. Mit dem Master-Schwert angreifen
 * 2. Mit dem Schild verteidigen
 * 3. Heiltrank verwenden
 * 4. Navi auf Ganondorf loslassen
 * 0. Fliehen
 *
 * ========================================
 *
 * OPTION 1 - ANGREIFEN:
 *
 * Ganondorf verliert 25 Lebenspunkte.
 *
 * Wenn Ganondorf noch lebt, greift er Link an.
 *
 * Link verliert dadurch 20 Lebenspunkte.
 *
 * OPTION 2 - VERTEIDIGEN:
 *
 * Link blockiert Ganondorfs Angriff teilweise.
 *
 * Link verliert nur fünf Lebenspunkte.
 *
 * OPTION 3 - HEILTRANK:
 *
 * Wenn Link noch einen Heiltrank besitzt,
 * erhält er 30 Lebenspunkte zurück.
 *
 * Die Lebenspunkte dürfen maximal 100 betragen.
 *
 * Reduziert die Anzahl der Heiltränke um eins.
 *
 * Ganondorf greift anschließend an.
 *
 * Wenn kein Heiltrank vorhanden ist:
 *
 * "ERROR: PotionNotFoundException"
 *
 * In diesem Fall erfolgt kein gegnerischer Angriff.
 *
 * OPTION 4 - NAVI:
 *
 * Navi ruft:
 *
 * "HEY! LISTEN! HEY! LISTEN! HEY! LISTEN!"
 *
 * Ganondorf verliert zehn Lebenspunkte.
 *
 * Link verliert fünf Lebenspunkte.
 *
 * Beide sind gleichermaßen genervt.
 *
 * OPTION 0 - FLIEHEN:
 *
 * Beendet den Kampf.
 *
 * "Link hat sich für strategisches Weglaufen entschieden."
 *
 * UNGÜLTIGE EINGABE:
 *
 * Gebt eine Fehlermeldung aus.
 * Es erfolgt kein Angriff.
 *
 * Nach jeder Aktion sollen die aktuellen Lebenspunkte
 * und die verbleibenden Heiltränke ausgegeben werden.
 *
 * Lebenspunkte dürfen nicht unter 0 fallen.
 *
 * Wenn Link keine Lebenspunkte mehr besitzt:
 *
 * "GAME OVER!"
 *
 * Wenn Ganondorf keine Lebenspunkte mehr besitzt
 * und Link noch lebt:
 *
 * "VICTORY!"
 * "ACHIEVEMENT UNLOCKED: HERO OF HYRULE!"
 *
 * Wenn beide gleichzeitig keine Lebenspunkte mehr besitzen:
 *
 * "DRAW! Navi hat beide erfolgreich besiegt."
 *
 * BONUS:
 *
 * Zählt die Anzahl der gültigen Kampfrunden.
 *
 * Gebt am Ende eine Kampfstatistik aus.
 *
 * =============================================================
 * LEVEL 14 - FINAL BOSS
 * THE LEGEND OF ZELDA: HYRULE OS
 * =============================================================
 *
 * Schwierigkeit: Endgegner
 * Thema: Alle bisherigen Themen
 * Zeit: ca. 30-45 Minuten
 *
 * Zelda hat festgestellt, dass Link zwar hervorragend
 * Monster bekämpfen kann, aber keinerlei Ahnung von
 * Inventarverwaltung und Buchhaltung besitzt.
 *
 * Entwickelt ein vollständiges Verwaltungssystem
 * für Links Abenteuer.
 *
 * STARTBEDINGUNGEN:
 *
 * Rubine: 250
 * Herzen: 5
 * Maximale Herzen: 10
 * Inventarkapazität: 5
 * Belegte Inventarplätze: 3
 * Gesammelte Krog-Samen: 0
 *
 * Vorhandene Gegenstände:
 *
 * Index 0: Master-Schwert
 * Index 1: Hylia-Schild
 * Index 2: Bogen
 * Index 3: null
 * Index 4: null
 *
 * ========================================
 *                HYRULE OS
 * ========================================
 *
 * 1. Inventar anzeigen
 * 2. Gegenstand kaufen
 * 3. Gegenstand umbenennen
 * 4. Gegenstand suchen
 * 5. Töpfe zerstören
 * 6. Heiltrank verwenden
 * 7. Inventar erweitern
 * 8. Krog-Samen sammeln
 * 9. Heldenstatus anzeigen
 * 0. Abenteuer beenden
 *
 * ========================================
 *
 * Das Menü soll so lange wiederholt werden,
 * bis der Benutzer die 0 eingibt.
 *
 * -------------------------------------------------------------
 * OPTION 1 - INVENTAR ANZEIGEN
 * -------------------------------------------------------------
 *
 * Gebt alle vorhandenen Gegenstände mit ihrer
 * Inventarplatznummer aus.
 *
 * Freie Plätze sollen nicht als null ausgegeben werden.
 *
 * -------------------------------------------------------------
 * OPTION 2 - GEGENSTAND KAUFEN
 * -------------------------------------------------------------
 *
 * Zeigt folgendes Händler-Menü an:
 *
 * ========================================
 *              BEEDLE'S SHOP
 * ========================================
 *
 * 1. Heiltrank       - 30 Rubine
 * 2. Bombentasche    - 50 Rubine
 * 3. Feuerpfeile     - 40 Rubine
 * 4. Magische Flasche - 80 Rubine
 * 5. Holzlöffel      -  5 Rubine
 * 0. Nichts kaufen
 *
 * ========================================
 *
 * Der Benutzer darf einen Gegenstand auswählen.
 *
 * Ein Kauf ist nur erfolgreich, wenn:
 *
 * - Der ausgewählte Gegenstand existiert.
 * - Genügend Rubine vorhanden sind.
 * - Ein freier Inventarplatz vorhanden ist.
 *
 * Bei einem erfolgreichen Kauf:
 *
 * - Gegenstand im Array speichern
 * - Anzahl der Gegenstände erhöhen
 * - Kaufpreis vom Guthaben abziehen
 *
 * Doppelte Gegenstände sind erlaubt.
 *
 * Bei einem fehlgeschlagenen Kauf dürfen sich
 * Guthaben und Inventar nicht verändern.
 *
 * -------------------------------------------------------------
 * OPTION 3 - GEGENSTAND UMBENENNEN
 * -------------------------------------------------------------
 *
 * Zeigt alle vorhandenen Gegenstände an.
 *
 * Fragt nach der Inventarplatznummer und dem neuen Namen.
 *
 * Überprüft, ob der ausgewählte Platz belegt ist
 * und der neue Name nicht leer ist.
 *
 * Überschreibt anschließend den bisherigen Namen.
 *
 * Heiltränke dürfen nicht umbenannt werden.
 * Der Name "Heiltrank" darf auch nicht für andere
 * Gegenstände verwendet werden.
 *
 * Dadurch bleibt die Heiltrankfunktion eindeutig.
 *
 * Beispiel:
 *
 * Master-Schwert
 *
 * wird zu:
 *
 * Master-Schwert RTX 5090 RGB Edition
 *
 * -------------------------------------------------------------
 * OPTION 4 - GEGENSTAND SUCHEN
 * -------------------------------------------------------------
 *
 * Fragt nach dem Namen eines Gegenstandes.
 *
 * Durchsucht das Inventar mithilfe einer Schleife.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Gebt aus, ob und auf welchen Inventarplätzen
 * der Gegenstand gefunden wurde.
 *
 * -------------------------------------------------------------
 * OPTION 5 - TÖPFE ZERSTÖREN
 * -------------------------------------------------------------
 *
 * Link entdeckt fünf Töpfe.
 *
 * Erstellt ein int-Array mit folgendem Inhalt:
 *
 * 5, 20, 0, 50, 10
 *
 * Jeder Wert entspricht der Anzahl der Rubine,
 * die sich im jeweiligen Topf befinden.
 *
 * Fragt den Benutzer, welchen Topf er zerstören möchte.
 *
 * Die Auswahl muss zwischen 1 und 5 liegen.
 *
 * Addiert die enthaltenen Rubine zu Links Guthaben.
 *
 * Setzt den Wert des zerstörten Topfes anschließend
 * auf 0.
 *
 * Verwendet zusätzlich ein boolean-Array, um zu speichern,
 * welche Töpfe bereits zerstört wurden.
 *
 * Bereits zerstörte Töpfe dürfen nicht erneut
 * zerstört werden.
 *
 * Der Topf mit 0 Rubinen ist zu Beginn noch intakt.
 *
 * Das Topf-Array und das boolean-Array müssen zwischen
 * den Menüdurchläufen erhalten bleiben.
 *
 * -------------------------------------------------------------
 * OPTION 6 - HEILTRANK VERWENDEN
 * -------------------------------------------------------------
 *
 * Durchsucht das Inventar nach einem Heiltrank.
 *
 * Wenn ein Heiltrank vorhanden ist und Link weniger
 * als zehn Herzen besitzt:
 *
 * - Erhöht Links Herzen um fünf.
 * - Begrenzt die Herzen auf maximal zehn.
 * - Entfernt den verwendeten Heiltrank aus dem Inventar.
 *
 * Verschiebt dazu alle nachfolgenden Gegenstände
 * um einen Array-Platz nach links.
 *
 * Setzt den letzten zuvor belegten Platz auf null.
 *
 * Reduziert die Anzahl der vorhandenen Gegenstände.
 *
 * Wenn Link bereits volle Lebensenergie besitzt,
 * wird kein Heiltrank verbraucht.
 *
 * Wenn kein Heiltrank vorhanden ist:
 *
 * "ERROR: Flüssiges Undo nicht gefunden."
 *
 * -------------------------------------------------------------
 * OPTION 7 - INVENTAR ERWEITERN
 * -------------------------------------------------------------
 *
 * Maronus verkauft zusätzliche Inventarplätze.
 *
 * Ein zusätzlicher Platz kostet 50 Rubine.
 *
 * Fragt nach der Anzahl der gewünschten Plätze.
 *
 * Die Anzahl muss größer als 0 sein.
 *
 * Berechnet die Gesamtkosten.
 *
 * Wenn genügend Rubine vorhanden sind:
 *
 * - Erstellt ein entsprechend größeres Array.
 * - Kopiert alle bisherigen Gegenstände.
 * - Ersetzt das bisherige Array.
 * - Zieht die Kosten vom Guthaben ab.
 *
 * Die Anzahl der vorhandenen Gegenstände
 * verändert sich dadurch nicht.
 *
 * Maronus:
 *
 * "SHAKALA! Memory successfully allocated!"
 *
 * -------------------------------------------------------------
 * OPTION 8 - KROG-SAMEN SAMMELN
 * -------------------------------------------------------------
 *
 * Link findet eine Gruppe von Krogs.
 *
 * Fragt den Benutzer, wie viele Krog-Samen
 * eingesammelt werden sollen.
 *
 * Pro Sammelaktion sind zwischen 1 und 10 Samen erlaubt.
 *
 * Ungültige Eingaben dürfen den Bestand nicht verändern.
 *
 * Addiert die gültige Anzahl zum bisherigen Bestand.
 *
 * Gebt für jeden gesammelten Samen mithilfe
 * einer Schleife folgende Meldung aus:
 *
 * "YAHAHA! YOU FOUND ME!"
 *
 * Bei mindestens 100 Krog-Samen:
 *
 * "WARNUNG: Link hat offenbar keine anderen Hobbys."
 *
 * -------------------------------------------------------------
 * OPTION 9 - HELDENSTATUS
 * -------------------------------------------------------------
 *
 * Gebt alle aktuellen Informationen aus.
 *
 * Beispiel mit den Startwerten:
 *
 * ========================================
 *              HERO REPORT
 * ========================================
 *
 * Name: Link
 * Herzen: 5 / 10
 * Rubine: 250
 * Gegenstände: 3
 * Inventarkapazität: 5
 * Freie Inventarplätze: 2
 * Krog-Samen: 0
 *
 * ========================================
 *
 * Wenn Link weniger als 30 Rubine besitzt:
 *
 * "WARNUNG: Mehr Töpfe erforderlich."
 *
 * Wenn das Inventar vollständig belegt ist:
 *
 * "ERROR: InventoryFullException"
 *
 * Wenn Link weniger als fünf Herzen besitzt:
 *
 * "WARNUNG: Hero.exe läuft im Energiesparmodus."
 *
 * -------------------------------------------------------------
 * OPTION 0 - ABENTEUER BEENDEN
 * -------------------------------------------------------------
 *
 * Beendet das Verwaltungssystem.
 *
 * SAVING HYRULE...
 * SAVING INVENTORY...
 * SAVING KROG DATA...
 *
 * ERROR: Navi konnte nicht beendet werden.
 *
 * HEY! LISTEN!
 *
 * =============================================================
 * BONUS - ACHIEVEMENT SYSTEM
 * =============================================================
 *
 * Ergänzt folgende Erfolge beim Anzeigen des Heldenstatus:
 *
 * Mindestens 1000 Rubine:
 *
 * "ACHIEVEMENT: Capitalist of Hyrule"
 *
 * Mindestens 20 Gegenstände:
 *
 * "ACHIEVEMENT: Professional Loot Goblin"
 *
 * Mindestens 100 Krog-Samen:
 *
 * "ACHIEVEMENT: Touch Grass"
 *
 * Alle fünf Töpfe zerstört:
 *
 * "ACHIEVEMENT: Enemy of the Ceramic Industry"
 *
 * Volle Lebensenergie:
 *
 * "ACHIEVEMENT: Hero at Full Capacity"
 *
 * =============================================================
 * BONUS - DAS TRIFORCE
 * =============================================================
 *
 * Erstellt ein String-Array mit drei Fragmenten:
 *
 * Mut
 * Weisheit
 * Kraft
 *
 * Erstellt zusätzlich ein boolean-Array mit drei Plätzen.
 *
 * Darin soll gespeichert werden, welche Fragmente
 * Link bereits gefunden hat.
 *
 * Ergänzt einen neuen Menüpunkt zur Suche nach Fragmenten.
 *
 * Der Benutzer darf auswählen, welches Fragment
 * Link einsammeln möchte.
 *
 * Bereits eingesammelte Fragmente dürfen nicht erneut
 * eingesammelt werden.
 *
 * Überprüft mithilfe einer Schleife, ob alle drei
 * Fragmente vorhanden sind.
 *
 * Wenn alle Fragmente gesammelt wurden:
 *
 * "ACHIEVEMENT UNLOCKED: THE COMPLETE TRIFORCE!"
 *
 * =============================================================
 * BONUS - SECRET ENDING
 * =============================================================
 *
 * Wenn Link folgende Bedingungen gleichzeitig erfüllt:
 *
 * - Mindestens 1000 Rubine
 * - Mindestens 100 Krog-Samen
 * - Zehn Herzen
 * - Alle drei Triforce-Fragmente
 *
 * Erscheint folgende Nachricht:
 *
 * "SECRET ENDING UNLOCKED!"
 *
 * Ganondorf hat aufgegeben.
 * Zelda wurde gerettet.
 * Hyrule befindet sich in Frieden.
 *
 * Link zerstört trotzdem weiterhin Töpfe.
 *
 * =============================================================
 * ALLGEMEINE REGELN
 * =============================================================
 *
 * Verwendet ausschließlich bisher behandelte Themen:
 *
 * - Variablen
 * - Datentypen
 * - Operatoren
 * - Bedingungen
 * - Logische Operatoren
 * - Scanner
 * - Arrays
 * - While-Schleifen
 * - Do-While-Schleifen
 * - For-Schleifen
 *
 * Ihr benötigt keine:
 *
 * - ArrayList
 * - Eigenen Methoden
 * - Zusätzlichen Klassen
 * - Objektorientierte Programmierung
 * - Datenbanken
 * - Unreal Engine 5
 * - Nintendo Switch
 * - Legendären Programmierfähigkeiten
 *
 * Ihr dürft davon ausgehen, dass der Benutzer
 * die erwarteten Datentypen eingibt.
 *
 * Achtet auf die nextLine()-Falle.
 *
 * Schließt euren Scanner am Ende des Programms.
 *
 * Sämtliche Preise, Kampfwerte und Spielregeln
 * wurden für diese Programmierübung vereinfacht.
 *
 * =============================================================
 * WICHTIG
 * =============================================================
 *
 * Versucht nicht, das gesamte Programm auf einmal
 * zu entwickeln.
 *
 * Erstellt zunächst das Menü.
 * Testet das Menü.
 *
 * Implementiert anschließend einen Menüpunkt.
 * Testet diesen Menüpunkt.
 *
 * Ergänzt danach den nächsten Menüpunkt.
 *
 * Ein Dungeon wird schließlich auch nicht gelöst,
 * indem man gleichzeitig sämtliche Rätsel löst.
 *
 * =============================================================
 *
 * Navi:
 *
 * while (true) {
 *     System.out.println("HEY! LISTEN!");
 * }
 *
 * Link:
 *
 * "Wer zur Hölle hat diese Schleife programmiert?"
 *
 * =============================================================
 */
}
