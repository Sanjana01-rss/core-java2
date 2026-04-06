class House 
{
    String indoorgames[] = new String[6];
    int index;

    public boolean addIndoorGame(String game) {
        if (game != null && !game.isEmpty()) {
            if (index < indoorgames.length) {
                indoorgames[index++] = game;
                return true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(game + " is invalid");
        }
        return false;
    }

    public void getIndoorGames() {
        System.out.println("Indoor Games:");
        for (String g : indoorgames) {
            if (g != null) {
                System.out.println(g);
            }
        }
    }

    public String getGameByName(String name) {
        for (String g : indoorgames) {
            if (g != null && g.equals(name)) {
                return g;
            }
        }
        System.out.println(name + " is not found");
        return null;
    }

    public boolean updateGame(String oldName, String newName) {
        for (int i = 0; i < indoorgames.length; i++) {
            if (indoorgames[i] != null && indoorgames[i].equals(oldName)) {
                indoorgames[i] = newName;
                return true;
            }
        }
        System.out.println(oldName + " is not found");
        return false;
    }

    public boolean deleteGame(String name) {
        for (int i = 0; i < indoorgames.length; i++) {
            if (indoorgames[i] != null && indoorgames[i].equals(name)) {

                for (int j = i; j < indoorgames.length - 1; j++) {
                    indoorgames[j] = indoorgames[j + 1];
                }
                indoorgames[indoorgames.length - 1] = null;

                return true;
            }
        }
        System.out.println(name + " is not found");
        return false;
    }
}