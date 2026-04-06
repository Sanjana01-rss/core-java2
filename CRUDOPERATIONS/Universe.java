class Universe 
{
    String galaxies[] = new String[11];
    int index;

    public boolean addGalaxy(String galaxy) {
        boolean isAdded = false;
        if (galaxy != null && !galaxy.isEmpty()) {
            if (index < galaxies.length) {
                galaxies[index++] = galaxy;
                isAdded = true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(galaxy + " is invalid");
        }
        return isAdded;
    }

    public void getGalaxies() {
        System.out.println("Galaxies in Universe are:");
        for (String g : galaxies) {
            if (g != null)
                System.out.println(g);
        }
    }

    public String getGalaxyByName(String galaxyName) {
        String name = null;
        for (String g : galaxies) {
            if (g != null && g.equals(galaxyName)) {
                name = g;
                break;
            }
        }
        if (name == null) {
            System.out.println(galaxyName + " is not found");
        }
        return name;
    }

    public boolean updateGalaxy(String existingGalaxy, String updatedGalaxy) {
        boolean isUpdated = false;
        for (int i = 0; i < galaxies.length; i++) {
            if (galaxies[i] != null && galaxies[i].equals(existingGalaxy)) {
                galaxies[i] = updatedGalaxy;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingGalaxy + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteGalaxy(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < galaxies.length; i++) {
            if (galaxies[i] != null && galaxies[i].equals(value)) {
                for (int j = i; j < galaxies.length - 1; j++) {
                    galaxies[j] = galaxies[j + 1];
                }
                galaxies[galaxies.length - 1] = null;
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