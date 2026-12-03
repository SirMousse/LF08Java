package tag04.uebungen.benutzereingaben;

public class HarryPotter {
    /*
 * =============================================================
 * ÜBUNG: HARRY POTTER UND DER SCANNER DES SCHRECKENS
 * Hogwarts School of Witchcraft and Software Engineering
 * =============================================================
 *
 * BEARBEITUNGSZEIT: 30 Minuten
 *
 * LERNZIELE:
 *
 * - Benutzereingaben mit Scanner
 * - Variablen und Datentypen
 * - Rechenoperatoren
 * - Vergleichsoperatoren
 * - if, else if und else
 * - Logische Operatoren (&&, ||, !)
 * - Stringvergleiche
 *
 * =============================================================
 * DIE GESCHICHTE
 * =============================================================
 *
 * In Hogwarts herrscht Ausnahmezustand.
 *
 * Dumbledore hat sein Windows-Passwort vergessen.
 * Hermine hat bereits die gesamte Java-Dokumentation gelesen.
 * Ron versucht, seinen Computer mit einem Zauberstab
 * einzuschalten.
 *
 * Snape hat Gryffindor 50 Punkte abgezogen, weil Harry
 * eine Variable falsch benannt hat.
 *
 * Voldemort hat versucht, seine Seele in sieben
 * verschiedenen Git-Repositories zu speichern.
 *
 * Und der Sprechende Hut hat eine NullPointerException.
 *
 * Hogwarts benötigt dringend ein neues digitales System,
 * das Zauberschüler registriert, ihnen ein Haus zuweist
 * und sie auf ihre erste magische Prüfung vorbereitet.
 *
 * Professor Dumbledore hat euch dafür 30 Minuten gegeben.
 *
 * Wer die Aufgabe nicht schafft, muss bei Snape nachsitzen
 * und Java-Code ohne Autovervollständigung schreiben.
 *
 * =============================================================
 * AUFGABE 1 - WILLKOMMEN IN HOGWARTS (5 Minuten)
 * =============================================================
 *
 * Erstellt eine Java-Klasse namens Hogwarts.
 *
 * Erstellt einen Scanner und fragt den Zauberschüler
 * nach folgenden Informationen:
 *
 * - Vollständiger Name          (String)
 * - Alter                       (int)
 * - Verfügbare Galleonen        (double)
 * - Besitzt einen Zauberstab?   (boolean)
 * - Lieblingszauberspruch       (String)
 *
 * Bei der Frage nach dem Zauberstab soll der Benutzer
 * true oder false eingeben.
 *
 * Der Lieblingszauberspruch darf aus mehreren Wörtern
 * bestehen.
 *
 * ACHTUNG:
 *
 * Denkt an die nextLine()-Falle nach nextBoolean().
 *
 * Jeder Schüler beginnt zusätzlich mit:
 *
 * - 100 Magiepunkten            (int)
 * - 0 Hauspunkten               (int)
 * - Keinem Zaubertrank          (boolean)
 *
 * Gebt anschließend eine persönliche Begrüßung aus.
 *
 * BEISPIEL:
 *
 * Willkommen in Hogwarts!
 *
 * Wie lautet dein Name? Harry James Potter
 * Wie alt bist du? 11
 * Wie viele Galleonen besitzt du? 100
 * Besitzt du einen Zauberstab? true
 * Was ist dein Lieblingszauberspruch? Expecto Patronum
 *
 * Willkommen, Harry James Potter!
 *
 * Dein Lieblingszauberspruch: Expecto Patronum
 *
 * Dumbledore: "Hoffentlich kannst du auch Java."
 *
 * =============================================================
 * AUFGABE 2 - DIE AUFNAHMEPRÜFUNG (5 Minuten)
 * =============================================================
 *
 * Nicht jeder darf Hogwarts besuchen.
 *
 * Ein Schüler darf aufgenommen werden, wenn:
 *
 * - Er mindestens 11 Jahre alt ist.
 * - Er einen Zauberstab besitzt.
 * - Seine Galleonen nicht negativ sind.
 *
 * Verwendet Bedingungen und logische Operatoren.
 *
 * Speichert in einer boolean-Variable, ob die Aufnahme
 * erfolgreich war.
 *
 * Bei erfolgreicher Aufnahme erscheint:
 *
 * "ACCESS GRANTED: Willkommen in Hogwarts!"
 *
 * Wenn der Schüler zu jung ist:
 *
 * "Du bist noch zu jung für Hogwarts."
 * "Bitte installiere zuerst das Alters-Update."
 *
 * Wenn der Schüler keinen Zauberstab besitzt:
 *
 * "ERROR 404: Zauberstab nicht gefunden!"
 * "Bitte besuche Ollivander."
 *
 * Bei negativem Guthaben:
 *
 * "ERROR 400: Gringotts hat deine Eingabe abgelehnt."
 *
 * Nur bei erfolgreicher Aufnahme darf das weitere
 * Abenteuer ausgeführt werden.
 *
 * =============================================================
 * AUFGABE 3 - DER SPRECHENDE HUT (5 Minuten)
 * =============================================================
 *
 * Der Sprechende Hut wurde neu gestartet.
 *
 * Er benötigt jetzt eine Benutzereingabe, um den Schüler
 * einem der vier Häuser zuzuweisen.
 *
 * Fragt den Schüler:
 *
 * Welche Eigenschaft beschreibt dich am besten?
 *
 * 1. Mut
 * 2. Intelligenz
 * 3. Loyalität
 * 4. Ehrgeiz
 *
 * Speichert die Auswahl als int.
 *
 * Verwendet if, else if und else, um das Haus und
 * die Start-Hauspunkte festzulegen.
 *
 * -------------------------------------------------------------
 * Auswahl    Haus                 Start-Hauspunkte
 * -------------------------------------------------------------
 * 1          Gryffindor            20
 * 2          Ravenclaw             30
 * 3          Hufflepuff            25
 * 4          Slytherin             15
 * -------------------------------------------------------------
 *
 * Speichert den Hausnamen in einer String-Variable.
 *
 * Bei einer ungültigen Auswahl wird der Schüler
 * automatisch Hufflepuff zugeteilt und erhält 25 Punkte.
 *
 * Ausgabe bei ungültiger Auswahl:
 *
 * "Der Sprechende Hut hat einen Fehler festgestellt."
 * "Fallback-System aktiviert: Hufflepuff."
 *
 * Gebt anschließend das zugewiesene Haus aus.
 *
 * BEISPIEL:
 *
 * Deine Auswahl: 1
 *
 * Der Sprechende Hut denkt nach ...
 *
 * GRYFFINDOR!
 *
 * Du erhältst 20 Hauspunkte.
 *
 * Snape: "Das werden wir noch ändern."
 *
 * =============================================================
 * AUFGABE 4 - EINKAUF IN DER WINKELGASSE (5 Minuten)
 * =============================================================
 *
 * Bevor die erste magische Prüfung beginnt, darf der
 * Schüler einen Gegenstand kaufen.
 *
 * Gebt folgendes Sortiment auf der Konsole aus:
 *
 * -------------------------------------------------------------
 * Nr.  Gegenstand                         Preis
 * -------------------------------------------------------------
 * 1    Magischer Zaubertrank              20 Galleonen
 * 2    Buch der dunklen Künste            35 Galleonen
 * 3    Schokofrosch                        5 Galleonen
 * 4    Nimbus 2000                        80 Galleonen
 * 5    Nichts kaufen                       0 Galleonen
 * -------------------------------------------------------------
 *
 * Fragt den Schüler, welchen Gegenstand er kaufen möchte.
 *
 * Speichert die Auswahl als int.
 *
 * Überprüft, ob der Schüler genügend Galleonen besitzt.
 *
 * Bei einem erfolgreichen Kauf wird der Preis vom
 * verfügbaren Guthaben abgezogen.
 *
 * Jeder Gegenstand hat eine besondere Auswirkung:
 *
 * MAGISCHER ZAUBERTRANK:
 *
 * - Der Schüler besitzt jetzt einen Zaubertrank.
 *
 * BUCH DER DUNKLEN KÜNSTE:
 *
 * - Der Schüler erhält 40 zusätzliche Magiepunkte.
 *
 * SCHOKOFROSCH:
 *
 * - Der Schüler erhält 10 zusätzliche Magiepunkte.
 * - Ron möchte plötzlich dein bester Freund sein.
 *
 * NIMBUS 2000:
 *
 * - Der Schüler erhält 30 zusätzliche Hauspunkte.
 * - Draco Malfoy ist neidisch.
 *
 * NICHTS KAUFEN:
 *
 * - Keine Veränderung.
 *
 * Bei zu wenig Galleonen erscheint:
 *
 * "ERROR 402: Dein Verlies bei Gringotts ist leer!"
 *
 * Bei einer ungültigen Auswahl erscheint:
 *
 * "ERROR 404: Magischer Gegenstand nicht gefunden!"
 *
 * Bei einem fehlgeschlagenen Einkauf dürfen weder
 * Galleonen abgezogen noch Boni vergeben werden.
 *
 * =============================================================
 * AUFGABE 5 - VERTEIDIGUNG GEGEN DIE DUNKLEN KÜNSTE
 * =============================================================
 *
 * BEARBEITUNGSZEIT: 5 Minuten
 *
 * Deine erste magische Prüfung beginnt.
 *
 * Professor Lupin hat einen Dementor für die
 * Unterrichtsstunde organisiert.
 *
 * Leider hat niemand daran gedacht, den Dementor
 * vorher über die Datenschutzrichtlinien zu informieren.
 *
 * Der Schüler hat drei Möglichkeiten:
 *
 * 1. Einen Patronus beschwören
 * 2. Einen Zaubertrank trinken
 * 3. Weglaufen
 *
 * Fragt den Schüler nach seiner Entscheidung.
 *
 * Erstellt eine boolean-Variable namens pruefungBestanden.
 *
 * -------------------------------------------------------------
 * OPTION 1 - PATRONUS BESCHWÖREN
 * -------------------------------------------------------------
 *
 * Fragt den Schüler nach dem richtigen Zauberspruch.
 *
 * Der korrekte Zauberspruch lautet:
 *
 * Expecto Patronum
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * Der Schüler besteht die Prüfung, wenn:
 *
 * - Der Zauberspruch korrekt ist.
 * - Er mindestens 100 Magiepunkte besitzt.
 *
 * Bei Erfolg:
 *
 * - 30 Magiepunkte abziehen.
 * - 50 Hauspunkte hinzufügen.
 * - Prüfung bestanden.
 *
 * Ausgabe:
 *
 * "Ein leuchtender Patronus erscheint!"
 * "Dementor.exe wurde erfolgreich beendet."
 *
 * Bei einem falschen Zauberspruch oder zu wenig Magie:
 *
 * - 20 Magiepunkte abziehen.
 * - Prüfung nicht bestanden.
 *
 * Ausgabe:
 *
 * "SPELL FAILED!"
 * "Bitte überprüfe die Syntax deines Zauberspruchs."
 *
 * ACHTUNG:
 *
 * Verwendet nextLine(), damit der vollständige
 * Zauberspruch eingelesen wird.
 *
 * Denkt an den Zeilenrest nach nextInt().
 *
 * -------------------------------------------------------------
 * OPTION 2 - ZAUBERTRANK TRINKEN
 * -------------------------------------------------------------
 *
 * Wenn der Schüler einen Zaubertrank besitzt:
 *
 * - 50 Magiepunkte hinzufügen.
 * - Zaubertrank auf false setzen.
 * - 20 Hauspunkte hinzufügen.
 * - Prüfung bestanden.
 *
 * Ausgabe:
 *
 * "Zaubertrank erfolgreich konsumiert!"
 * "Magisches Overclocking aktiviert."
 *
 * Wenn kein Zaubertrank vorhanden ist:
 *
 * "ERROR 404: Zaubertrank not found."
 *
 * Die Prüfung gilt dann als nicht bestanden.
 *
 * -------------------------------------------------------------
 * OPTION 3 - WEGLAUFEN
 * -------------------------------------------------------------
 *
 * Der Schüler rennt aus dem Klassenzimmer.
 *
 * - 10 Hauspunkte abziehen.
 * - Prüfung nicht bestanden.
 *
 * Ausgabe:
 *
 * "Flucht erfolgreich!"
 * "Akademische Karriere weniger erfolgreich."
 *
 * Snape: "10 Punkte Abzug!"
 *
 * -------------------------------------------------------------
 * UNGÜLTIGE AUSWAHL
 * -------------------------------------------------------------
 *
 * Ausgabe:
 *
 * "Du stehst verwirrt im Klassenzimmer."
 * "Der Dementor hat mehr Ahnung von Java als du."
 *
 * Die Prüfung gilt als nicht bestanden.
 *
 * =============================================================
 * AUFGABE 6 - DAS MAGISCHE ZEUGNIS (5 Minuten)
 * =============================================================
 *
 * Bestimmt abhängig von den gesammelten Hauspunkten
 * die Bewertung des Schülers.
 *
 * -------------------------------------------------------------
 * Hauspunkte       Bewertung
 * -------------------------------------------------------------
 * Ab 100           Legendärer Zauberer
 * Ab  70           Ausgezeichnet
 * Ab  40           Erwartungen übertroffen
 * Ab  20           Annehmbar
 * Unter 20         Troll
 * -------------------------------------------------------------
 *
 * Achtet auf die richtige Reihenfolge der Bedingungen.
 *
 * Gebt anschließend ein übersichtliches Zeugnis aus.
 *
 * =============================================================
 * BEISPIEL EINES VOLLSTÄNDIGEN PROGRAMMABLAUFS
 * =============================================================
 *
 *              HOGWARTS OPERATING SYSTEM
 *                     VERSION 9.75
 *
 * [OK] Magische Bibliotheken geladen
 * [OK] Sprechender Hut verbunden
 * [OK] Eulen-Mailserver gestartet
 * [WARNUNG] Snape.exe läuft im Hintergrund
 *
 * Wie lautet dein Name? Harry James Potter
 * Wie alt bist du? 11
 * Wie viele Galleonen besitzt du? 100
 * Besitzt du einen Zauberstab? true
 * Lieblingszauberspruch: Expelliarmus
 *
 * ACCESS GRANTED!
 *
 * Welche Eigenschaft beschreibt dich am besten?
 *
 * 1. Mut
 * 2. Intelligenz
 * 3. Loyalität
 * 4. Ehrgeiz
 *
 * Deine Auswahl: 1
 *
 * GRYFFINDOR!
 * +20 Hauspunkte
 *
 * ------------------- WINKELGASSE -----------------------------
 *
 * 1. Magischer Zaubertrank       20 Galleonen
 * 2. Buch der dunklen Künste     35 Galleonen
 * 3. Schokofrosch                 5 Galleonen
 * 4. Nimbus 2000                 80 Galleonen
 * 5. Nichts kaufen
 *
 * Deine Auswahl: 2
 *
 * Buch der dunklen Künste gekauft!
 * +40 Magiepunkte
 *
 * ------------------- MAGISCHE PRÜFUNG ------------------------
 *
 * Ein Dementor erscheint!
 *
 * 1. Patronus beschwören
 * 2. Zaubertrank trinken
 * 3. Weglaufen
 *
 * Deine Auswahl: 1
 *
 * Gib deinen Zauberspruch ein: Expecto Patronum
 *
 * SPELL SUCCESSFUL!
 *
 * -30 Magiepunkte
 * +50 Hauspunkte
 *
 * =============================================================
 *                      HOGWARTS-ZEUGNIS
 * =============================================================
 *
 * Name:               Harry James Potter
 * Alter:              11
 * Haus:               Gryffindor
 * Zauberstab:         true
 * Lieblingszauber:    Expelliarmus
 * Magiepunkte:        110
 * Galleonen:          65.0
 * Hauspunkte:         70
 * Zaubertrank:        false
 * Prüfung bestanden:  true
 * Bewertung:          Ausgezeichnet
 *
 * =============================================================
 *
 * Dumbledore: "Hervorragende Arbeit!"
 * Hermine: "Ich war schon vor 20 Minuten fertig."
 * Ron: "Gibt es jetzt etwas zu essen?"
 * Snape: "Ich bin enttäuscht, dass dein Code funktioniert."
 *
 * =============================================================
 * TESTFÄLLE
 * =============================================================
 *
 * TESTFALL 1 - HARRY POTTER
 *
 * Alter: 11
 * Galleonen: 100
 * Zauberstab: true
 * Hausauswahl: 1
 * Einkauf: 2
 * Prüfung: 1
 * Zauberspruch: Expecto Patronum
 *
 * Erwartung:
 *
 * Haus: Gryffindor
 * Magiepunkte: 110
 * Galleonen: 65
 * Hauspunkte: 70
 * Prüfung bestanden: true
 *
 * -------------------------------------------------------------
 *
 * TESTFALL 2 - HERMINE GRANGER
 *
 * Alter: 12
 * Galleonen: 100
 * Zauberstab: true
 * Hausauswahl: 2
 * Einkauf: 4
 * Prüfung: 1
 * Zauberspruch: Expecto Patronum
 *
 * Erwartung:
 *
 * Haus: Ravenclaw
 * Magiepunkte: 70
 * Galleonen: 20
 * Hauspunkte: 110
 * Bewertung: Legendärer Zauberer
 * Prüfung bestanden: true
 *
 * -------------------------------------------------------------
 *
 * TESTFALL 3 - RON WEASLEY
 *
 * Alter: 11
 * Galleonen: 25
 * Zauberstab: true
 * Hausauswahl: 1
 * Einkauf: 1
 * Prüfung: 2
 *
 * Erwartung:
 *
 * Magiepunkte: 150
 * Galleonen: 5
 * Hauspunkte: 40
 * Zaubertrank: false
 * Prüfung bestanden: true
 *
 * -------------------------------------------------------------
 *
 * TESTFALL 4 - DER MUGGEL
 *
 * Alter: 25
 * Galleonen: 100
 * Zauberstab: false
 *
 * Erwartung:
 *
 * Aufnahme verweigert.
 * Kein Einkauf und keine Prüfung.
 *
 * -------------------------------------------------------------
 *
 * TESTFALL 5 - FALSCHER ZAUBERSPRUCH
 *
 * Alter: 11
 * Galleonen: 50
 * Zauberstab: true
 * Hausauswahl: 1
 * Einkauf: 5
 * Prüfung: 1
 * Zauberspruch: Abrakadabra
 *
 * Erwartung:
 *
 * Magiepunkte: 80
 * Hauspunkte: 20
 * Prüfung bestanden: false
 *
 * =============================================================
 * BONUS 1 - DER, DESSEN NAME NICHT GENANNT WERDEN DARF
 * =============================================================
 *
 * Wenn der Schüler Voldemort oder Tom Riddle heißt,
 * erscheint eine zusätzliche Warnung.
 *
 * "CRITICAL ERROR: Dunkler Lord erkannt!"
 * "Alle Horkruxe werden in den Papierkorb verschoben."
 *
 * Verweigert diesem Schüler die Aufnahme.
 *
 * Groß- und Kleinschreibung sollen keine Rolle spielen.
 *
 * =============================================================
 * BONUS 2 - SNAPES LIEBLINGSSCHÜLER
 * =============================================================
 *
 * Wenn der Schüler Harry Potter heißt UND dem Haus
 * Gryffindor angehört, zieht Snape ihm 10 Hauspunkte ab.
 *
 * Ausgabe:
 *
 * "10 Punkte Abzug für Gryffindor!"
 *
 * Begründung:
 *
 * "Deine bloße Anwesenheit verursacht Compilerfehler."
 *
 * =============================================================
 * BONUS 3 - DIE KAMMER DES SCHRECKENS
 * =============================================================
 *
 * Nach bestandener Prüfung entdeckt der Schüler
 * eine geheime Tür.
 *
 * Fragt nach einem Passwort.
 *
 * Das korrekte Passwort lautet:
 *
 * Parsel
 *
 * Bei korrektem Passwort:
 *
 * - 50 zusätzliche Galleonen
 * - 25 zusätzliche Hauspunkte
 *
 * Ausgabe:
 *
 * "SECRET AREA UNLOCKED!"
 *
 * Bei falschem Passwort:
 *
 * "ACCESS DENIED!"
 * "Die Tür unterstützt leider kein Java."
 *
 * =============================================================
 * BONUS 4 - DOBBY IST FREI
 * =============================================================
 *
 * Fragt den Schüler:
 *
 * Möchtest du Dobby eine Socke schenken? true/false
 *
 * Wenn der Schüler true eingibt:
 *
 * - 15 zusätzliche Hauspunkte
 *
 * Ausgabe:
 *
 * "Dobby ist ein freier Elf!"
 * "Dobby benötigt keine Administratorrechte mehr!"
 *
 * Andernfalls:
 *
 * "Dobby wird weiterhin unbezahlte Praktika absolvieren."
 *
 * =============================================================
 * BONUS 5 - DER HOGWARTS-EXPRESS
 * =============================================================
 *
 * Fragt den Schüler nach der Nummer des Bahnsteigs.
 *
 * Verwendet den Datentyp double.
 *
 * Der richtige Bahnsteig ist 9.75.
 *
 * Bei korrekter Eingabe:
 *
 * "Willkommen am Gleis 9 3/4!"
 *
 * Bei falscher Eingabe:
 *
 * "Du bist gegen eine Backsteinwand gelaufen."
 * "ERROR: Collision detected."
 *
 * =============================================================
 * BONUS 6 - DER UNVERZEIHLICHE ZAUBERSPRUCH
 * =============================================================
 *
 * Wenn der Lieblingszauberspruch des Schülers
 * "Avada Kedavra" lautet, erscheint:
 *
 * "WARNUNG: Verbotener Zauberspruch erkannt!"
 * "Das Zaubereiministerium überprüft deinen Git-Verlauf."
 *
 * Wenn der Lieblingszauberspruch "Lumos" lautet:
 *
 * "Dark Mode wurde erfolgreich deaktiviert."
 *
 * Wenn der Lieblingszauberspruch "Accio" lautet:
 *
 * "StackOverflow wurde erfolgreich herbeigerufen."
 *
 * =============================================================
 * HINWEISE
 * =============================================================
 *
 * Ihr benötigt ausschließlich bisher behandelte Themen:
 *
 * - Scanner
 * - Variablen
 * - Datentypen
 * - Operatoren
 * - Bedingungen
 * - Stringvergleiche
 *
 * Ihr benötigt KEINE Arrays.
 * Ihr benötigt KEINE Schleifen.
 * Ihr benötigt KEINE selbst geschriebenen Methoden.
 * Ihr benötigt KEINE Zufallszahlen.
 * Ihr benötigt KEINE echten magischen Fähigkeiten.
 *
 * Ihr dürft davon ausgehen, dass der Benutzer bei
 * Zahleneingaben tatsächlich Zahlen eingibt.
 *
 * Eine Exception-Behandlung ist noch nicht erforderlich.
 *
 * Achtet darauf, dass Änderungen an Magiepunkten,
 * Galleonen und Hauspunkten dauerhaft in den
 * entsprechenden Variablen gespeichert werden.
 *
 * Vergesst nicht, den Scanner am Ende zu schließen.
 *
 * Die Bonusaufgaben sind freiwillig.
 * Alle Preise und Punkte sind erfundene Spielregeln.
 *
 * =============================================================
 * VIEL ERFOLG, JUNGE ZAUBERER!
 * =============================================================
 *
 * Die sieben unverzeihlichen Fehler eines Java-Entwicklers:
 *
 * 1. Ein fehlendes Semikolon
 * 2. Strings mit == vergleichen
 * 3. Eine Variable nicht initialisieren
 * 4. = und == verwechseln
 * 5. Die falsche Reihenfolge bei else if
 * 6. Den Scanner nicht schließen
 * 7. nextLine() nach nextInt() vergessen
 *
 * Mit freundlichen Grüßen
 *
 * Albus Dumbledore
 * Head of Magical Software Engineering
 *
 * Severus Snape
 * Professor für dunkle Programmierkünste
 * Senior Code Reviewer
 *
 * Hermine Granger
 * StackOverflow Top Contributor
 *
 * Ron Weasley
 * Junior Developer
 * Verantwortlich für die Kantine
 *
 * Lord Voldemort
 * Ehemaliger Entwickler
 * Account dauerhaft gesperrt
 *
 * =============================================================
 *
 * Wingardium Compiliosa!
 *
 * =============================================================
 */
}
