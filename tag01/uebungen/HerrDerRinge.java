package tag01.uebungen;

public class HerrDerRinge {
    /*
 * ==========================================================
 * HERR DER RINGE (30 Minuten)
 * ==========================================================
 *
 * Willkommen in Mittelerde!
 * Deine Aufgabe ist es, verschiedene Programme für die
 * Bewohner und Gefährten von Mittelerde zu erstellen.
 *
 * LERNZIELE:
 * - Selbstständig Java-Dateien erstellen
 * - System.out.println() anwenden
 * - System.out.print() anwenden
 * - Leerzeilen erzeugen
 * - Texte übersichtlich formatieren
 * - Eigene Rahmen und Menüs gestalten
 *
 * WICHTIG:
 * Verwende noch keine Variablen, Scanner, Schleifen
 * oder Bedingungen. Diese kommen in späteren Kapiteln.
 * Arbeite ausschließlich mit einfachen Textausgaben.
 *
 * ----------------------------------------------------------
 * AUFGABE 1: GefaehrtenAusweis.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Erstelle einen persönlichen Ausweis für einen
 * Gefährten aus Herr der Ringe.
 *
 * Folgende Informationen sollen ausgegeben werden:
 *
 * - Name
 * - Volk
 * - Herkunft
 * - Beruf oder Aufgabe
 * - Ausrüstung
 * - Zugehörigkeit
 * - Besondere Fähigkeit
 * - Aktueller Status
 *
 * Beispielausgabe:
 *
 * ========================================
 *           GEFAEHRTEN-AUSWEIS
 * ========================================
 *
 * Name: Aragorn
 * Volk: Mensch
 * Herkunft: Gondor
 * Aufgabe: Waldläufer
 * Ausrüstung: Schwert
 * Zugehörigkeit: Gemeinschaft des Rings
 * Fähigkeit: Schwertkampf
 * Status: Einsatzbereit
 *
 * ========================================
 *
 * Zusatzaufgabe:
 * Erstelle unterhalb des ersten Ausweises einen
 * zweiten Ausweis für einen anderen Gefährten.
 * Trenne beide Ausweise durch zwei Leerzeilen.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 2: KreaturenAkte.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Die Gelehrten von Mittelerde benötigen ein Programm,
 * um Informationen über verschiedene Kreaturen auszugeben.
 *
 * Erstelle eine Kreaturenakte für eine Kreatur deiner Wahl.
 *
 * Folgende Informationen sollen enthalten sein:
 *
 * - Name
 * - Kreaturenart
 * - Alter
 * - Größe
 * - Gewicht
 * - Lebensraum
 * - Besondere Fähigkeiten
 * - Gefahrenstufe
 * - Status
 *
 * Beispielausgabe (mit frei erfundenen Daten):
 *
 * +--------------------------------------+
 *           KREATUREN-DATENBANK
 * +--------------------------------------+
 *
 * Name: Bergtroll
 * Kreaturenart: Troll
 * Alter: Unbekannt
 * Größe: 4 Meter
 * Gewicht: 850 kg
 * Lebensraum: Nebelgebirge
 * Fähigkeit: Enorme Körperkraft
 * Gefahrenstufe: Hoch
 * Status: Aktiv
 *
 * +--------------------------------------+
 *
 * Zusatzaufgabe:
 * Erstelle eine zweite Kreaturenakte, beispielsweise
 * für einen Ork, einen Ent oder einen Balrog.
 * Gestalte die zweite Akte mit einem anderen Rahmen.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 3: InventarMittelerde.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Frodo bereitet sich auf seine Reise nach Mordor vor.
 * Er benötigt eine übersichtliche Inventarliste.
 *
 * Erstelle ein Programm, das seine Ausrüstung ausgibt.
 *
 * Unterteile die Ausrüstung in folgende Kategorien:
 *
 * - Waffen
 * - Kleidung
 * - Verpflegung
 * - Besondere Gegenstände
 *
 * Jede Kategorie soll mindestens zwei Einträge enthalten.
 * Zwischen den Kategorien soll eine Leerzeile stehen.
 *
 * Beispielausgabe:
 *
 * ========================================
 *            FRODOS INVENTAR
 * ========================================
 *
 * [WAFFEN]
 * - 1x Stich
 * - 1x Dolch
 *
 * [KLEIDUNG]
 * - 1x Elbenumhang
 * - 1x Mithril-Hemd
 *
 * [VERPFLEGUNG]
 * - 5x Lembasbrot
 * - 2x Wasserflasche
 *
 * [BESONDERE GEGENSTAENDE]
 * - 1x Der Eine Ring
 * - 1x Phiole von Galadriel
 *
 * ========================================
 * Inventarstatus: Vollständig
 * ========================================
 *
 * Zusatzaufgabe:
 * Verwende mindestens einmal System.out.print(),
 * um zwei Textausgaben in derselben Zeile darzustellen.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 4: ReiseNachMordor.java (5 Minuten)
 * ----------------------------------------------------------
 *
 * Erstelle einen Reiseplan für die Gemeinschaft des Rings.
 *
 * Das Programm soll mindestens sechs Stationen der
 * Reise übersichtlich und nummeriert ausgeben.
 *
 * Beispielausgabe:
 *
 * ========================================
 *           DIE REISE NACH MORDOR
 * ========================================
 *
 * Startpunkt: Auenland
 * Reiseziel: Schicksalsberg
 *
 * REISESTATIONEN:
 *
 * [01] Auenland
 *        |
 *        v
 * [02] Bree
 *        |
 *        v
 * [03] Bruchtal
 *        |
 *        v
 * [04] Moria
 *        |
 *        v
 * [05] Lothlorien
 *        |
 *        v
 * [06] Mordor
 *
 * ========================================
 * Mission: Den Einen Ring vernichten
 * ========================================
 *
 * Zusatzaufgabe:
 * Ergänze zu jeder Station eine kurze Beschreibung.
 * Erfinde außerdem eine passende Gefahrenstufe
 * für jede Reisestation.
 *
 *
 * ----------------------------------------------------------
 * AUFGABE 5: MittelerdeStartbildschirm.java (7 Minuten)
 * ----------------------------------------------------------
 *
 * Du entwickelst ein eigenes textbasiertes Rollenspiel
 * im Universum von Herr der Ringe.
 *
 * Erstelle dafür einen kreativen Startbildschirm.
 *
 * Dein Startbildschirm muss enthalten:
 *
 * - Einen großen Titel
 * - Einen selbst gestalteten Rahmen
 * - Einen Untertitel
 * - Einen kurzen Begrüßungstext
 * - Mindestens sechs Menüpunkte
 * - Eine Versionsnummer
 * - Einen Entwicklernamen
 * - Mindestens vier Leerzeilen
 *
 * Beispielausgabe:
 *
 * ############################################
 * #                                          #
 * #            DER HERR DER RINGE            #
 * #          Abenteuer in Mittelerde         #
 * #                                          #
 * ############################################
 *
 * Willkommen, Reisender!
 * Das Schicksal Mittelerdes liegt in deinen Händen.
 *
 * --------------- HAUPTMENUE -----------------
 *
 * [1] Neues Abenteuer starten
 * [2] Spielstand laden
 * [3] Charakter erstellen
 * [4] Inventar anzeigen
 * [5] Karte von Mittelerde
 * [6] Einstellungen
 * [0] Spiel verlassen
 *
 * --------------------------------------------
 *
 * Version: 1.0.0
 * Entwickler: Dein Name
 *
 * ############################################
 *
 * WICHTIG:
 * Das Menü muss noch nicht funktionieren.
 * Es geht ausschließlich um die optische Darstellung
 * in der Java-Konsole.
 *
 * Zusatzaufgabe:
 * Erstelle unterhalb des Menüs eine kleine ASCII-Zeichnung,
 * beispielsweise einen Ring, ein Schwert oder einen Berg.
 *
 *
 * ----------------------------------------------------------
 * ABSCHLUSS UND SELBSTKONTROLLE (3 Minuten)
 * ----------------------------------------------------------
 *
 * Überprüfe alle deine Programme:
 *
 * [ ] Stimmen die Dateinamen mit den Klassennamen überein?
 * [ ] Besitzt jede Klasse eine main-Methode?
 * [ ] Sind alle Anführungszeichen geschlossen?
 * [ ] Enden alle Ausgabeanweisungen mit einem Semikolon?
 * [ ] Sind alle geschweiften Klammern geschlossen?
 * [ ] Werden die Leerzeilen korrekt ausgegeben?
 * [ ] Sind die Rahmen ordentlich ausgerichtet?
 * [ ] Lassen sich alle Programme fehlerfrei starten?
 * [ ] Habe ich auf Variablen verzichtet?
 * [ ] Habe ich eigene Ideen eingebaut?
 *
 * ----------------------------------------------------------
 * BONUS FUER SCHNELLE ENTWICKLER (freiwillig)
 * ----------------------------------------------------------
 *
 * Erstelle eine weitere Datei namens CharakterAuswahl.java.
 *
 * Gestalte eine Charakterauswahl mit mindestens vier
 * spielbaren Charakteren aus Mittelerde.
 *
 * Jeder Charakter soll folgende Eigenschaften besitzen:
 *
 * - Name
 * - Volk
 * - Charakterklasse
 * - Lebenspunkte
 * - Angriffspunkte
 * - Verteidigungspunkte
 * - Spezialfähigkeit
 *
 * Die Werte darfst du selbst erfinden.
 * Stelle jeden Charakter in einem eigenen Rahmen dar.
 *
 * Auch hier werden sämtliche Werte ausschließlich
 * als Text ausgegeben und noch nicht in Variablen gespeichert.
 *
 * ==========================================================
 *                  ENDE DER UEBUNGEN
 * ==========================================================
 */
}
