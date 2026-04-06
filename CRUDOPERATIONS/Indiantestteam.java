class Indiantestteam 
{
    String playerNames[] = new String[11];
    int index;

    public boolean addPlayer(String player) {
        boolean isAdded = false;
        if (player != null && !player.isEmpty()) {
            if (index < playerNames.length) {
                playerNames[index++] = player;
                isAdded = true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(player + " is invalid");
        }
        return isAdded;
    }

    public void getPlayers() {
        System.out.println("Indian Test Team Players are:");
        for (String p : playerNames) {
            if (p != null)
                System.out.println(p);
        }
    }

    public String getPlayerByName(String playerName) {
        String name = null;
        for (String p : playerNames) {
            if (p != null && p.equals(playerName)) {
                name = p;
                break;
            }
        }
        if (name == null) {
            System.out.println(playerName + " is not found");
        }
        return name;
    }

    public boolean updatePlayer(String existingPlayer, String updatedPlayer) {
        boolean isUpdated = false;
        for (int i = 0; i < playerNames.length; i++) {
            if (playerNames[i] != null && playerNames[i].equals(existingPlayer)) {
                playerNames[i] = updatedPlayer;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingPlayer + " is not found");
        }
        return isUpdated;
    }

    public boolean deletePlayer(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < playerNames.length; i++) {
            if (playerNames[i] != null && playerNames[i].equals(value)) {
                for (int j = i; j < playerNames.length - 1; j++) {
                    playerNames[j] = playerNames[j + 1];
                }
                playerNames[playerNames.length - 1] = null;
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