public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Artists and Songs ===");
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        Artist a2 = new Artist("Viktor Tsoi", "rock", 1981);

        Song s1 = new Song("Midnight Step", a1, 185);
        Song s2 = new Song("Yerdos", a1, 210);
        Song s3 = new Song("Rain in Astana", a2, 245);
        Song s4 = new Song("Echoes", a2, 162);

        System.out.println(a1 + " | active in 2020: " + a1.isActiveIn(2020));
        System.out.println(a2 + " | active in 1979: " + a2.isActiveIn(1979));
        System.out.println("Same artist object for s1 and s2: " + (s1.getArtist() == s2.getArtist()));
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);

        System.out.println("\n=== 2. Invalid Artist and Invalid Song ===");
        Artist invalidArtist = new Artist("   ", null, 1850);
        Song invalidSong = new Song("", null, 5000);
        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song:   " + invalidSong);

        System.out.println("\n=== 3. Two Playlists Sharing One Song ===");
        Playlist p1 = new Playlist("Gym Mix", 5);
        Playlist p2 = new Playlist("Night Drive", 5);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        p2.add(s2);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p1.playAll();
        p2.playAll();

        System.out.println("Like s1: " + s1.like());
        System.out.println("Like s2 (1st): " + s2.like());
        System.out.println("Like s2 (2nd): " + s2.like());
        System.out.println("Like s4 (1st): " + s4.like());
        System.out.println("Like s4 (2nd, should be false): " + s4.like());
        System.out.println("s2 likeRate: " + s2.likeRate());

        System.out.println();
        p1.printReport();
        System.out.println();
        p2.printReport();

        System.out.println("\n=== 4. Proof Shared Song Has Same Plays ===");
        Song inP1 = p1.get(1);
        Song inP2 = p2.get(0);
        System.out.println("Same object (==): " + (inP1 == inP2));
        System.out.println("Plays via p1: " + inP1.getPlays());
        System.out.println("Plays via p2: " + inP2.getPlays());

        System.out.println("\n=== 5. mostPlayed(), moveUp(), remove() ===");
        System.out.println("Most played in p1: " + p1.mostPlayed());

        System.out.println("moveUp(2) result: " + p1.moveUp(2));
        p1.printReport();

        Song removed = p1.remove(0);
        System.out.println("Removed index 0: " + removed);
        p1.printReport();

        System.out.println("\n=== 6. Proof getSongs() Returns a Copy ===");
        Song[] copy = p1.getSongs();
        System.out.println("Before change -> copy[0]: " + copy[0].getTitle()
                + " | p1.get(0): " + p1.get(0).getTitle());
        copy[0] = null;
        System.out.println("After copy[0] = null -> copy[0]: " + copy[0]
                + " | p1.get(0): " + p1.get(0).getTitle());
    }
}