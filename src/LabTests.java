public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        // --- Normal cases ---
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        check("Normal 1: Artist fields, isActiveIn, toString",
                a1.getName().equals("Aru Nova")
                        && a1.getGenre().equals("pop")
                        && a1.getDebutYear() == 2018
                        && a1.isActiveIn(2020)
                        && a1.toString().equals("Aru Nova (pop, since 2018)"));

        Song s1 = new Song("Track 1", a1, 185);
        s1.play();
        s1.play();
        boolean liked = s1.like();
        check("Normal 2: Song play, like, likeRate, duration",
                liked
                        && s1.getPlays() == 2
                        && s1.getLikes() == 1
                        && Math.abs(s1.likeRate() - 0.5) < 1e-9
                        && s1.duration().equals("3:05"));

        Song s2 = new Song("Track 2", a1, 200);
        Playlist p = new Playlist("Mix", 5);
        p.add(s1);
        p.add(s2);
        boolean moved = p.moveUp(1);
        check("Normal 3: Playlist add, totalSeconds, moveUp",
                moved
                        && p.getCount() == 2
                        && p.totalSeconds() == 385
                        && p.get(0) == s2
                        && p.get(1) == s1);

        Song removed = p.remove(0);
        check("Normal 4: Playlist remove shifts left without gaps",
                removed == s2
                        && p.getCount() == 1
                        && p.get(0) == s1
                        && p.get(1) == null);

        Song t1 = new Song("First", a1, 100);
        Song t2 = new Song("Second", a1, 100);
        t1.play();
        t2.play();
        Playlist tieP = new Playlist("Tie", 3);
        tieP.add(t1);
        tieP.add(t2);
        check("Normal 5: Playlist mostPlayed returns first on tie",
                tieP.mostPlayed() == t1);

        // --- Boundary cases ---
        Artist oldA = new Artist("Old", "jazz", 1900);
        Artist newA = new Artist("New", "pop", 2026);
        check("Boundary 1: Artist debutYear 1900 and 2026",
                oldA.getDebutYear() == 1900
                        && oldA.isActiveIn(1900)
                        && !oldA.isActiveIn(1899)
                        && newA.getDebutYear() == 2026
                        && newA.isActiveIn(2026));

        Song minS = new Song("Min", a1, 1);
        Song maxS = new Song("Max", a1, 3600);
        check("Boundary 2: Song seconds 1 and 3600",
                minS.getSeconds() == 1
                        && minS.duration().equals("0:01")
                        && maxS.getSeconds() == 3600
                        && maxS.duration().equals("60:00"));

        Playlist tiny = new Playlist("Tiny", 0);
        Playlist huge = new Playlist("Huge", 500);
        boolean firstAdded = tiny.add(minS);
        boolean secondAdded = tiny.add(maxS);
        check("Boundary 3: Playlist capacity clamped (1..100) and full",
                tiny.getCapacity() == 1
                        && huge.getCapacity() == 100
                        && firstAdded
                        && !secondAdded);

        Song zeroPlays = new Song("Zero", a1, 120);
        check("Boundary 4: moveUp(0) and like() with 0 plays",
                !tiny.moveUp(0)
                        && !zeroPlays.like()
                        && zeroPlays.likeRate() == 0.0);

        // --- Invalid cases ---
        Artist badA = new Artist("   ", null, 1899);
        Artist futureA = new Artist(null, "  ", 2027);
        check("Invalid 1: Artist null/blank text and bad years",
                badA.getName().equals("Unknown artist")
                        && badA.getGenre().equals("other")
                        && badA.getDebutYear() == 0
                        && !badA.isActiveIn(2025)
                        && badA.toString().equals("Unknown artist (other)")
                        && futureA.getDebutYear() == 0);

        Song badS = new Song("", null, -10);
        Song tooLong = new Song("Long", a1, 3601);
        check("Invalid 2: Song blank title, null artist, bad seconds",
                badS.getTitle().equals("Untitled")
                        && badS.getArtist().getName().equals("Unknown artist")
                        && badS.getSeconds() == 0
                        && badS.duration().equals("-:--")
                        && tooLong.getSeconds() == 0);

        Playlist badP = new Playlist("  ", 5);
        boolean addNull = badP.add(null);
        boolean addFirst = badP.add(badS);
        boolean addDup = badP.add(badS);
        check("Invalid 3: Playlist blank name, add null, duplicate",
                badP.getName().equals("New playlist")
                        && !addNull
                        && addFirst
                        && !addDup
                        && badP.getCount() == 1);

        check("Invalid 4: Playlist bad indices for get/remove/moveUp",
                badP.get(-1) == null
                        && badP.get(1) == null
                        && badP.remove(-1) == null
                        && badP.remove(1) == null
                        && !badP.moveUp(1));

        Playlist emptyP = new Playlist("Empty", 3);
        check("Invalid 5: Empty playlist mostPlayed/get/totalSeconds",
                emptyP.mostPlayed() == null
                        && emptyP.get(0) == null
                        && emptyP.totalSeconds() == 0);

        // --- Defensive copy check ---
        Song[] copy = badP.getSongs();
        int lenBefore = copy.length;
        copy[0] = null;
        check("Copy check: modifying getSongs() does not change playlist",
                lenBefore == 1
                        && copy != badP.getSongs()
                        && badP.get(0) == badS
                        && badP.getCount() == 1);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}