class Spotify 
{
    String songNames[] = new String[10];
    int index;

    public boolean addSong(String song) {
        boolean isAdded = false;
        if (song != null && !song.isEmpty()) {
            songNames[index++] = song;
            isAdded = true;
        } else {
            System.out.println(song + " is invalid");
        }
        return isAdded;
    }

    public void getSongs() {
        System.out.println("Available Songs are:");
        for (String s : songNames) {
            if (s != null)
                System.out.println(s);
        }
    }

    public String getSongByName(String songName) {
        String name = null;
        for (String s : songNames) {
            if (s != null && s.equals(songName)) {
                name = s;
                break;
            }
        }
        if (name == null) {
            System.out.println(songName + " is not found");
        }
        return name;
    }

    public boolean updateSong(String existingSong, String updatedSong) {
        boolean isUpdated = false;
        for (int i = 0; i < songNames.length; i++) {
            if (songNames[i] != null && songNames[i].equals(existingSong)) {
                songNames[i] = updatedSong;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingSong + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteSong(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < songNames.length; i++) {
            if (songNames[i] != null && songNames[i].equals(value)) {
                for (int j = i; j < songNames.length - 1; j++) {
                    songNames[j] = songNames[j + 1];
                }
                songNames[songNames.length - 1] = null;
                isDeleted = true;
                break;
            }
        }
        if (!isDeleted) {
            System.out.println(value + " is not found");
        }
        return isDeleted;
    }
}