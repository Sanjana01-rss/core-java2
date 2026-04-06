class Olympic 
{
    String sportNames[] = new String[11];
    int index;

    public boolean addSport(String sport) {
        boolean isAdded = false;
        if (sport != null && !sport.isEmpty()) {
            sportNames[index++] = sport;
            isAdded = true;
        } else {
            System.out.println(sport + " is invalid");
        }
        return isAdded;
    }

    public void getSports() {
        System.out.println("Available Sports are:");
        for (String s : sportNames) {
            if (s != null)
                System.out.println(s);
        }
    }

    public String getSportByName(String sportName) {
        String name = null;
        for (String s : sportNames) {
            if (s != null && s.equals(sportName)) {
                name = s;
                break;
            }
        }
        if (name == null) {
            System.out.println(sportName + " is not found");
        }
        return name;
    }

    public boolean updateSport(String existingSport, String updatedSport) {
        boolean isUpdated = false;
        for (int i = 0; i < sportNames.length; i++) {
            if (sportNames[i] != null && sportNames[i].equals(existingSport)) {
                sportNames[i] = updatedSport;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingSport + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteSport(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < sportNames.length; i++) {
            if (sportNames[i] != null && sportNames[i].equals(value)) {
                for (int j = i; j < sportNames.length - 1; j++) {
                    sportNames[j] = sportNames[j + 1];
                }
                sportNames[sportNames.length - 1] = null;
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