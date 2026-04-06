class Movie 
{
    String castNames[] = new String[9];
    int index;

    public boolean addCast(String cast) {
        boolean isAdded = false;
        if (cast != null && !cast.isEmpty()) {
            castNames[index++] = cast;
            isAdded = true;
        } else {
            System.out.println(cast + " is invalid");
        }
        return isAdded;
    }

    public void getCast() {
        System.out.println("Movie Cast Members are:");
        for (String c : castNames) {
            if (c != null)
                System.out.println(c);
        }
    }

    public String getCastByName(String castName) {
        String name = null;
        for (String c : castNames) {
            if (c != null && c.equals(castName)) {
                name = c;
                break;
            }
        }
        if (name == null) {
            System.out.println(castName + " is not found");
        }
        return name;
    }

    public boolean updateCast(String existingCast, String updatedCast) {
        boolean isUpdated = false;
        for (int i = 0; i < castNames.length; i++) {
            if (castNames[i] != null && castNames[i].equals(existingCast)) {
                castNames[i] = updatedCast;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingCast + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteCast(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < castNames.length; i++) {
            if (castNames[i] != null && castNames[i].equals(value)) {
                for (int j = i; j < castNames.length - 1; j++) {
                    castNames[j] = castNames[j + 1];
                }
                castNames[castNames.length - 1] = null;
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