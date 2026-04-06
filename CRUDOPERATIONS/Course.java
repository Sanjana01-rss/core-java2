class Course 
{
    String technologyNames[] = new String[15];
    int index;

    public boolean addTechnology(String tech) {
        boolean isAdded = false;
        if (tech != null && !tech.isEmpty()) {
            if (index < technologyNames.length) {
                technologyNames[index++] = tech;
                isAdded = true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(tech + " is invalid");
        }
        return isAdded;
    }

    public void getTechnologies() {
        System.out.println("Course Technologies are:");
        for (String t : technologyNames) {
            if (t != null)
                System.out.println(t);
        }
    }

    public String getTechnologyByName(String techName) {
        String name = null;
        for (String t : technologyNames) {
            if (t != null && t.equals(techName)) {
                name = t;
                break;
            }
        }
        if (name == null) {
            System.out.println(techName + " is not found");
        }
        return name;
    }

    public boolean updateTechnology(String existingTech, String updatedTech) {
        boolean isUpdated = false;
        for (int i = 0; i < technologyNames.length; i++) {
            if (technologyNames[i] != null && technologyNames[i].equals(existingTech)) {
                technologyNames[i] = updatedTech;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingTech + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteTechnology(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < technologyNames.length; i++) {
            if (technologyNames[i] != null && technologyNames[i].equals(value)) {
                for (int j = i; j < technologyNames.length - 1; j++) {
                    technologyNames[j] = technologyNames[j + 1];
                }
                technologyNames[technologyNames.length - 1] = null;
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