# **Building a Playlist with Inner Classes**

## **1. Objective**

Modify the existing `Album` class from the **Playlist Coding Exercise** to use a nested class called `SongList` to manage its songs.

Instead of storing songs directly in an `ArrayList` inside `Album`, the `Album` class will use a `SongList` object, which internally manages an `ArrayList<Song>`.

## **2. Song Class**

Reuse your existing `Song` class from the previous exercise.

### **Fields**

| Field      | Type     | Access    |
| ---------- | -------- | --------- |
| `title`    | `String` | `private` |
| `duration` | `double` | `private` |

### **Constructor**

```
public Song(String title, double duration)
```

Initialize both fields using the provided parameters.

### **Methods**

```
public String getTitle()
```

Return the title of the song.

## **3. SongList Class**

Create a nested class inside the `Album` class.

### **Class Declaration**

```
public static class SongList
```

### **Fields**

| Field   | Type              | Access    |
| ------- | ----------------- | --------- |
| `songs` | `ArrayList<Song>` | `private` |

### **Constructor**

```
private SongList()
```

Initialize `songs` as an empty `ArrayList`.

### **Methods**

#### **3.1. Add a Song**

```
private boolean add(Song song)
```

**Requirements:**

- Check whether a song with the same title already exists.
- If it exists, return `false` without adding it.
- Otherwise, add the song to `songs` and return `true`.

#### **3.2. Find a Song by Title**

```
private Song findSong(String title)
```

**Requirements:**

- Search the `songs` list for a song with the specified title.
- If found, return the corresponding `Song` object.
- Otherwise, return `null`.

#### **3.3. Find a Song by Track Number**

```
private Song findSong(int trackNumber)
```

**Requirements:**

- Accept a track number starting from `1`.
- Check whether the track number is valid.
- If valid, return the corresponding `Song` object.
- Otherwise, return `null`.

**Example:**

| Track Number | ArrayList Index |
| ------------ | --------------- |
| 1            | 0               |
| 2            | 1               |
| 3            | 2               |
| 4            | 3               |

If the album contains five songs, any track number outside the range of 1–5 is invalid.

## **4. Album Class**

### **Fields**

| Field    | Type       | Access    |
| -------- | ---------- | --------- |
| `name`   | `String`   | `private` |
| `artist` | `String`   | `private` |
| `songs`  | `SongList` | `private` |

### **Constructor**

```
public Album(String name, String artist)
```

**Requirements:**

- Initialize the album's name.
- Initialize the album's artist.
- Initialize the `SongList` object.

### **Methods**

#### **4.1. Add a Song to the Album**

```
public boolean addSong(String title, double duration)
```

**Requirements:**

- Create a `Song` object using the provided title and duration.
- Use the `SongList` object to add the song.
- Return `true` if the song was successfully added.
- Return `false` if the song already exists.

#### **4.2. Add a Song to the Playlist by Track Number**

```
public boolean addToPlayList(int trackNumber, LinkedList<Song> playList)
```

**Requirements:**

- Use `SongList` to find the song by its track number.
- If the song exists:
  - Add it to the provided `playList`.
  - Return `true`.
- If the song does not exist:
  - Print the following message with the corresponding track number.
  - Return `false`.

```
This album does not have a track 24
```

#### **4.3. Add a Song to the Playlist by Title**

```
public boolean addToPlayList(String title, LinkedList<Song> playList)
```

**Requirements:**

- Use `SongList` to find the song by its title.
- If the song exists:
  - Add it to the provided `playList`.
  - Return `true`.
- If the song does not exist:
  - Print the following message with the corresponding title.
  - Return `false`.

```
The song Speed king is not in this album
```

## **5. Class Structure**

```
Song
├── title: String
├── duration: double
├── Song(String title, double duration)
└── getTitle(): String

Album
├── name: String
├── artist: String
├── songs: SongList
├── Album(String name, String artist)
├── addSong(String title, double duration): boolean
├── addToPlayList(int, LinkedList<Song>): boolean
├── addToPlayList(String, LinkedList<Song>): boolean
│
└── SongList (public static)
    ├── songs: ArrayList<Song>
    ├── SongList()
    ├── add(Song song): boolean
    ├── findSong(String title): Song
    └── findSong(int trackNumber): Song
```

## **6. Important Requirements**

- `SongList` must be declared `public static`.
- `SongList` must be declared inside `Album`.
- `SongList` must contain an `ArrayList<Song>`.
- `Album` must use `SongList` instead of `ArrayList<Song>`.
- Both `addToPlayList()` methods must accept `LinkedList<Song>`.
- Duplicate songs must not be added to the album.
- Invalid song titles must be handled.
- Invalid track numbers must be handled.
- Track numbering starts from `1`.
- Both `findSong()` methods must return `null` when the requested song is not found.

## **7. Example Input**

```
ArrayList<Album> albums = new ArrayList<>();

Album album = new Album("Stormbringer", "Deep Purple");

album.addSong("Stormbringer", 4.6);
album.addSong("Love don't mean a thing", 4.22);
album.addSong("Holy man", 4.3);
album.addSong("Hold on", 5.6);
album.addSong("Lady double dealer", 3.21);
album.addSong("You can't do it right", 6.23);
album.addSong("High ball shooter", 4.27);
album.addSong("The gypsy", 4.2);
album.addSong("Soldier of fortune", 3.13);

albums.add(album);

album = new Album("For those about to rock", "AC/DC");

album.addSong("For those about to rock", 5.44);
album.addSong("I put the finger on you", 3.25);
album.addSong("Lets go", 3.45);
album.addSong("Inject the venom", 3.33);
album.addSong("Snowballed", 4.51);
album.addSong("Evil walks", 3.45);
album.addSong("C.O.D.", 5.25);
album.addSong("Breaking the rules", 5.32);
album.addSong("Night of the long knives", 5.12);

albums.add(album);

LinkedList<Song> playList = new LinkedList<>();

albums.get(0).addToPlayList("You can't do it right", playList);
albums.get(0).addToPlayList("Holy man", playList);
albums.get(0).addToPlayList("Speed king", playList); // Does not exist

albums.get(0).addToPlayList(9, playList);
albums.get(1).addToPlayList(8, playList);
albums.get(1).addToPlayList(3, playList);
albums.get(1).addToPlayList(2, playList);
albums.get(1).addToPlayList(24, playList); // Invalid track number
```

## **8. Expected Output**

```
The song Speed king is not in this album
This album does not have a track 24
```

## **9. Expected Playlist Contents**

| Position | Song                    | Duration |
| -------- | ----------------------- | -------- |
| 1        | You can't do it right   | 6.23     |
| 2        | Holy man                | 4.3      |
| 3        | Soldier of fortune      | 3.13     |
| 4        | Breaking the rules      | 5.32     |
| 5        | Lets go                 | 3.45     |
| 6        | I put the finger on you | 3.25     |

## **10. Concepts Covered**

- Static nested classes
- Composition
- Encapsulation
- Access modifiers
- Constructors
- Method overloading
- `ArrayList`
- `LinkedList`
- Object searching
- Duplicate prevention
- Index validation

**Note:** Preserve any additional methods from your original `Song` class. The original task does not specify whether song title comparisons should be case-sensitive or case-insensitive.