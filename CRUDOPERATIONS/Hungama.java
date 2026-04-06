class Hungama
{
    String showNames[] = new String[14];
    int index;

    public boolean addShow(String show) {
        boolean isAdded = false;
        if (show != null && !show.isEmpty()) {
            if (index < showNames.length) {
                showNames[index++] = show;
                isAdded = true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(show + " is invalid");
        }
        return isAdded;
    }

    public void getShows() {
        System.out.println("Hungama Shows are:");
        for (String s : showNames) {
            if (s != null)
                System.out.println(s);
        }
    }

    public String getShowByName(String showName) {
        String name = null;
        for (String s : showNames) {
            if (s != null && s.equals(showName)) {
                name = s;
                break;
            }
        }
        if (name == null) {
            System.out.println(showName + " is not found");
        }
        return name;
    }

    public boolean updateShow(String existingShow, String updatedShow) {
        boolean isUpdated = false;
        for (int i = 0; i < showNames.length; i++) {
            if (showNames[i] != null && showNames[i].equals(existingShow)) {
                showNames[i] = updatedShow;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingShow + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteShow(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < showNames.length; i++) {
            if (showNames[i] != null && showNames[i].equals(value)) {
                for (int j = i; j < showNames.length - 1; j++) {
                    showNames[j] = showNames[j + 1];
                }
                showNames[showNames.length - 1] = null;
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