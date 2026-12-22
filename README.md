# Assignment 2: Playlist

## 1. What the Program Does
This project implements the core logic of a music app in Java using encapsulation and object relationships. It consists of three domain classes: `Artist` stores immutable performer details, `Song` belongs to one artist and tracks plays and likes, and `Playlist` holds songs in an ordered fixed-capacity array. All fields are private, inputs are validated with safe fallback values instead of throwing exceptions, and one `Song` object can be shared across several playlists at the same time. The project also includes a `Main` demonstration program and a `LabTests` suite with 15 passing checks covering normal, boundary, invalid, and defensive-copy cases.

![UML Class Diagram](docs/classes.png)

## 2. How to Compile and Run
Requires Java 17 or newer. Run these commands from the project root:

    javac -d out src/*.java
    java -cp out Main
    java -cp out LabTests

### Main output
![Main output](docs/screenshots/main.png)

### LabTests output
![LabTests output](docs/screenshots/tests.png)

## 3. Design Questions and Bug Fixed
**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**
`Artist` is immutable: all of its fields are `private final`, and it has no setters, so returning a direct reference does not let outside code change the artist's state. Java arrays, on the other hand, are mutable. If `getSongs()` returned the internal `songs` array directly, outside code could overwrite elements (for example, `songs[0] = null`) and break the playlist's order, encapsulation, and `count`. Returning a new array of length `count` prevents callers from modifying the internal array while keeping the same `Song` references.

**Why is the link between `Playlist` and `Song` an aggregation?**
A `Song` exists independently of any `Playlist` and can be placed in multiple playlists at the same time. Removing a song from a playlist or deleting the playlist does not destroy the song object itself.

**One bug I met and how I fixed it:**
When I created the project in IntelliJ IDEA, the generated `.gitignore` file included `out/`, but missed `.idea/`, `*.iml`, and `*.class`, so IDE configuration files would have been exposed to Git tracking. I added those three entries manually to the end of `.gitignore` and saved it before committing.

## 4. AI Use
Used **Gemini** to break down the assignment instructions step by step, draft the code for `Artist.java`, `Song.java`, `Playlist.java`, `Main.java`, and `LabTests.java`, draft this `README.md`, and generate the Mermaid code used to export `docs/classes.png`. AI code completion in IntelliJ IDEA is turned off.
