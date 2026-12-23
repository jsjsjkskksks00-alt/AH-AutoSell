AH AutoSell – Minecraft 26.2 / Fabric
======================================

WAS DIE MOD MACHT
- Mausrad drücken (mittlere Maustaste): sendet /ah sell <Preis>.
- F6: öffnet das Einstellungsmenü.
- Im Menü Preis ändern und AutoSell aktivieren/deaktivieren.
- Einstellungen werden in config/ahautosell.properties gespeichert.
- Standardpreis: 5000. Standardstatus: deaktiviert.

WICHTIG
Diese Mod sendet den Befehl direkt an den Server. Sie kann nur funktionieren,
wenn dein Server den Befehl /ah sell <Preis> unterstützt. Manche Server verbieten
automatisierte Verkäufe oder Hotkey-Makros. Bitte prüfe die Serverregeln.
Die Mod verkauft das aktuell gehaltene Item nur dann, wenn der Serverbefehl
das selbst so interpretiert; die Mod prüft keine Inventar- oder Auktionsregeln.

VORAUSSETZUNGEN ZUM BAUEN
- Minecraft 26.2
- Fabric Loader 0.19.x
- Fabric API 0.161.2+26.2
- Java JDK 25
- Gradle 9.5.1

BAUEN
1. Installiere JDK 25 (z. B. Eclipse Temurin).
2. Öffne diesen Ordner als Gradle-Projekt in IntelliJ IDEA.
3. Warte, bis Gradle die Abhängigkeiten heruntergeladen hat.
4. Alternativ doppelklicke auf BUILD.bat (lädt Gradle 9.5.1 automatisch herunter).
5. Die fertige JAR liegt danach in build/libs/ah-autosell-1.0.0.jar.
6. Kopiere diese JAR in den Minecraft-Ordner .minecraft/mods.
7. Starte Minecraft 26.2 mit Fabric.

TASTEN
Die Tasten kannst du später unter Optionen > Steuerung > Tastenbelegung ändern.
Standard: Mausrad = verkaufen, F6 = Menü.

HINWEIS ZUM STATUS
Dies ist das vollständige Projekt mit Quellcode und Build-Konfiguration.
Eine fertige, kompilierte Minecraft-JAR kann in dieser Umgebung nicht verlässlich
gebaut werden, weil dafür die Minecraft-/Fabric-Abhängigkeiten über Gradle
heruntergeladen und mit JDK 25 kompiliert werden müssen. Die JAR entsteht bei dir
mit dem oben beschriebenen Build-Schritt.
