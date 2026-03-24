# GUI-Library Dokumentation

Eine einfache Java GUI-Bibliothek basierend auf dem MVC-Pattern (Model-View-Controller) mit Swing.

## Inhaltsverzeichnis

1. [Einführung](#einführung)
2. [Architektur](#architektur)
3. [Klassenübersicht](#klassenübersicht)
4. [Schnellstart](#schnellstart)
5. [API-Referenz](#api-referenz)
6. [Animationen](#animationen)
7. [Vollständiges Beispiel](#vollständiges-beispiel)

---

## Einführung

Die GUI-Library ist eine leichtgewichtige Java-Bibliothek zum Erstellen von grafischen Benutzeroberflächen. Sie verwendet das bewährte MVC-Architekturmuster und bietet:

- **Einfache Struktur**: Klare Trennung von Daten (Model), Darstellung (View) und Logik (Controller)
- **Animationsunterstützung**: Elemente können mit sanften Bewegungen animiert werden
- **Event-Handling**: Einfache Behandlung von Mausklicks auf UI-Elemente
- **Double Buffering**: Flüssige Darstellung ohne Flackern

---

## Architektur

Die Bibliothek basiert auf dem **Model-View-Controller (MVC)** Muster:

```mermaid
flowchart LR
    GUI[GUI]
    
    subgraph mvc [MVC-Komponenten]
        direction TB
        Model[Model]
        View[View]
        Controller[Controller]
    end
    
    Element[Element]
    
    GUI --> mvc
    Controller --> Model
    Controller --> View
    View --> Element
```

### Komponenten

- **GUI**: Hauptklasse, erstellt das Fenster und koordiniert alle MVC-Komponenten
- **Model**: Abstrakte Klasse für Anwendungsdaten und -logik
- **View**: Definiert Fenstereigenschaften und enthält UI-Elemente
- **Controller**: Abstrakte Klasse für die Verarbeitung von Benutzerinteraktionen
- **Element**: Repräsentiert ein einzelnes UI-Element mit Bild und Animation

---

## Klassenübersicht

### GUI

Die zentrale Klasse, die das Fenster erstellt und den Render-Loop verwaltet.

```java
// Konstruktor
GUI(Model model, Controller controller, View view)

// Methoden
void quit()  // Schließt das Fenster
```

**Eigenschaften:**
- Erstellt ein rahmenloses (undecorated) Fenster
- Verwendet Double Buffering für flüssige Darstellung
- Render-Loop mit ~60 FPS (~16ms pro Frame)
- Automatische Mausklick-Erkennung auf Elementen

---

### Model

Abstrakte Basisklasse für das Datenmodell.

```java
// Konstruktor
protected Model(View view)

// Abstrakte Methode (muss implementiert werden)
abstract void nextFrame()

// Feld
public final View view
```

**Verwendung:**
Die `nextFrame()`-Methode wird bei jedem Frame aufgerufen (~60x pro Sekunde). Hier können Daten aktualisiert werden.

---

### View

Definiert die Fenstergrößen und verwaltet UI-Elemente.

```java
// Konstruktor
View(int width, int height, String title)

// Methoden
void addElement(Element element)

// Felder (package-private)
int width, height
String title
List<Element> elements
```

---

### Controller

Abstrakte Basisklasse für die Event-Behandlung.

```java
// Konstruktor
protected Controller(View view, Model model)

// Abstrakte Methode (muss implementiert werden)
abstract void clicked(Element clicked)

// Felder
final View view
final Model model
```

**Verwendung:**
Die `clicked()`-Methode wird aufgerufen, wenn der Benutzer auf ein Element klickt.

---

### Element

Repräsentiert ein visuelles UI-Element.

```java
// Konstruktor
Element(int startX, int startY, int width, int height, Image image, String name)

// Getter
int getX(), getY()
int getWidth(), getHeight()
String getName()
Image getImage()
boolean isEnabled()
int getZIndex()

// Setter
void setWidth(int width)
void setHeight(int height)
void setActive(boolean active)
void setPosition(int x, int y) 

// Animation
void move(int x, int y, float speed)
```

---

## Schnellstart

### 1. Model erstellen

```java
public class MeinModel extends Model {
    public MeinModel(View view) {
        super(view);
    }

    @Override
    public void nextFrame() {
        // Daten pro Frame aktualisieren
    }
}
```

### 2. Controller erstellen

```java
public class MeinController extends Controller {
    public MeinController(View view, Model model) {
        super(view, model);
    }

    @Override
    public void clicked(Element clicked) {
        // Klick-Events behandeln
        if (clicked.getName() != null && clicked.getName().equals("startButton")) {
            System.out.println("Start geklickt!");
        }
    }
}
```

### 3. Anwendung starten

```java
public class MeineApp {
    public static void main(String[] args) throws IOException {
        // View erstellen
        View view = new View(800, 600, "Meine Anwendung");
        
        // Model und Controller erstellen
        Model model = new MeinModel(view);
        Controller controller = new MeinController(view, model);
        
        // Bild laden
        Image bild = ImageIO.read(new File("button.png"));
        
        // Element erstellen und hinzufügen
        Element button = new Element(100, 100, 200, 50, bild, "startButton");
        view.addElement(button);
        
        // GUI starten
        GUI gui = new GUI(model, controller, view);
    }
}
```

---

## API-Referenz

### GUI

Die Hauptklasse, die alle MVC-Komponenten verbindet.

#### Konstruktor

```java
GUI(Model model, Controller controller, View view)
```

Erstellt eine neue GUI-Instanz und zeigt das Fenster an.

- `model` - Das Model mit den Anwendungsdaten
- `controller` - Der Controller für Event-Handling
- `view` - Die View mit Fenstereigenschaften und Elementen

#### Methoden

- **`void quit()`** - Schließt das Fenster und blendet es aus. Beendet nicht die Anwendung.

---

### Model

Abstrakte Basisklasse für das Datenmodell.

#### Konstruktor

```java
protected Model(View view)
```

Erstellt ein neues Model mit der zugehörigen View.

- `view` - Die View, die mit diesem Model verknüpft wird

#### Felder

- **`public final View view`** - Die zugehörige View (nur lesen)

#### Abstrakte Methoden

- **`abstract void nextFrame()`** - Wird bei jedem Frame aufgerufen (~60x pro Sekunde). Hier wird die Anwendungslogik aktualisiert.

---

### View

Definiert die Fenstereigenschaften und verwaltet UI-Elemente.

#### Konstruktor

```java
View(int width, int height, String title)
```

Erstellt eine neue View mit den angegebenen Fenstereigenschaften.

- `width` - Fensterbreite in Pixel
- `height` - Fensterhöhe in Pixel
- `title` - Fenstertitel

#### Methoden

- **`void addElement(Element element)`** - Fügt ein Element zur View hinzu. Das Element wird gerendert und kann Klick-Events empfangen.

---

### Controller

Abstrakte Basisklasse für die Event-Behandlung.

#### Konstruktor

```java
protected Controller(View view, Model model)
```

Erstellt einen neuen Controller mit View und Model.

- `view` - Die zugehörige View
- `model` - Das zugehörige Model

#### Felder

- **`final View view`** - Die zugehörige View
- **`final Model model`** - Das zugehörige Model

#### Abstrakte Methoden

- **`abstract void clicked(Element clicked)`** - Wird aufgerufen, wenn ein Element angeklickt wird. Der Parameter enthält das angeklickte Element.

---

### Element

Repräsentiert ein visuelles UI-Element mit Animationsunterstützung.

#### Konstruktor

```java
Element(int startX, int startY, int width, int height, Image image, String name)
```

Erstellt ein neues Element.

- `startX` - Anfangs-X-Position in Pixel
- `startY` - Anfangs-Y-Position in Pixel
- `width` - Breite in Pixel
- `height` - Höhe in Pixel
- `image` - Das anzuzeigende Bild
- `name` - Eindeutiger Name zur Identifikation

#### Getter-Methoden

- **`int getX()`** - Gibt die aktuelle X-Position zurück
- **`int getY()`** - Gibt die aktuelle Y-Position zurück
- **`int getWidth()`** - Gibt die Breite zurück
- **`int getHeight()`** - Gibt die Höhe zurück
- **`String getName()`** - Gibt den Namen des Elements zurück
- **`Image getImage()`** - Gibt das Bild des Elements zurück
- **`boolean isEnabled()`** - Gibt zurück, ob das Element aktiviert ist

#### Setter-Methoden

- **`void setWidth(int width)`** - Setzt die Breite des Elements
- **`void setHeight(int height)`** - Setzt die Höhe des Elements
- **`void setActive(boolean active)`** - Aktiviert oder deaktiviert das Element. Deaktivierte Elemente werden nicht gerendert und reagieren nicht auf Klicks.

#### Animations-Methoden

- **`void move(int x, int y, float speed)`** - Startet eine sanfte Bewegungsanimation zum Zielpunkt.
    - `x` - Ziel-X-Koordinate in Pixel
    - `y` - Ziel-Y-Koordinate in Pixel
    - `speed` - Geschwindigkeit in Pixel pro Frame

- **`void nextFrame()`** - Aktualisiert die Position des Elements für den aktuellen Frame. Wird automatisch von der GUI aufgerufen.

**Beispiele:**

```java
// Element erstellen
Element button = new Element(100, 50, 200, 100, image, "myButton");

// Animation starten
button.move(300, 200, 5.0f);

// Element ausblenden
button.setActive(false);

// Größe ändern
button.setWidth(250);
button.setHeight(120);
```

---

## Animationen

Die Bibliothek unterstützt lineare Bewegungsanimationen für Elemente.

### Funktionsweise

1. Mit `move(x, y, speed)` wird ein Zielpunkt und eine Geschwindigkeit festgelegt
2. Bei jedem Frame bewegt sich das Element um `speed` Pixel Richtung Ziel
3. Die Bewegung stoppt automatisch, wenn das Ziel erreicht ist

### Beispiel: Animierte Bewegung

```java
Element box = new Element(0, 0, 100, 100, image, "box");
view.addElement(box);

// Startet Animation: Box bewegt sich diagonal nach (400, 300)
box.move(400, 300, 3.0f);
```

### Frame-System

- Die GUI läuft mit einer Zielframerate von **60 FPS** (~16ms pro Frame)
- Pro Frame werden aufgerufen:
    1. `Model.nextFrame()` - Datenlogik aktualisieren
    2. `Element.nextFrame()` - Animationen fortsetzen
    3. Alle Elemente werden neu gezeichnet

---

## Vollständiges Beispiel

Dieses Beispiel zeigt eine einfache Anwendung mit einem animierten Bild, das bei Klick verschwindet.

### Test.java
```java
package test;

import cc.retzlaff.timon.gui.*;
import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Test {
    public static void main(String[] args) throws IOException, InterruptedException {
        // View mit Fenstergröße 800x800 erstellen
        View view = new View(800, 800, "Test");
        
        // Model und Controller erstellen
        Model model = new MyModel(view);
        Controller controller = new MyController(view, model);

        // Bild laden
        Image tux = ImageIO.read(new File("data/Tux.png"));

        // Element erstellen (400x400 Pixel, Name "Tux")
        Element test = new Element(0, 0, 400, 400, tux, "Tux");
        view.addElement(test);

        // Animation starten: bewegt sich zu (200, 100)
        test.move(200, 100, 4);

        // GUI starten
        GUI gui = new GUI(model, controller, view);

        // Nach 3 Sekunden beenden
        Thread.sleep(3000);
        gui.quit();
    }
}
```

### MyModel.java
```java
package test;

import cc.retzlaff.timon.gui.Model;
import cc.retzlaff.timon.gui.View;

public class MyModel extends Model {
    public MyModel(View view) {
        super(view);
    }

    @Override
    public void nextFrame() {
        // Hier könnte Spiellogik stehen
    }
}
```

### MyController.java
```java
package test;

import cc.retzlaff.timon.gui.*;

public class MyController extends Controller {
    public MyController(View view, Model model) {
        super(view, model);
    }

    @Override
    public void clicked(Element clicked) {
        // Wenn "Tux" geklickt wird, Element ausblenden
        if (clicked.getName().equals("Tux")) {
            clicked.setActive(false);
        }
    }
}
```

---

## Projektstruktur

```
GUI-Library/
├── src/
│   ├── cc/retzlaff/timon/gui/
│   │   ├── GUI.java        # Hauptklasse
│   │   ├── Model.java      # Abstrakte Model-Klasse
│   │   ├── View.java       # View-Klasse
│   │   ├── Controller.java # Abstrakte Controller-Klasse
│   │   └── Element.java    # UI-Element-Klasse
│   └── test/
│       ├── Test.java       # Beispielanwendung
│       ├── MyModel.java    # Beispiel-Model
│       └── MyController.java # Beispiel-Controller
└── data/
    └── Tux.png             # Beispielbild
```

---

## Hinweise

- Das Fenster ist **rahmenlos** (undecorated) - es gibt keine Titelleiste
- Zum Schließen muss `gui.quit()` aufgerufen oder das Programm beendet werden
- Bilder sollten im passenden Format vorliegen (PNG, JPG, GIF)
- Die Klick-Erkennung basiert auf der Bounding Box des Elements
