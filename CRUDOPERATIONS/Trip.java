class Trip 
{
    String places[] = new String[13];
    int index;

    public boolean addPlace(String place) {
        boolean isAdded = false;
        if (place != null && !place.isEmpty()) {
            places[index++] = place;
            isAdded = true;
        } else {
            System.out.println(place + " is invalid");
        }
        return isAdded;
    }

    public void getPlaces() {
        System.out.println("Available Places are:");
        for (String p : places) {
            if (p != null)
                System.out.println(p);
        }
    }

    public String getPlaceByName(String placeName) {
        String name = null;
        for (String p : places) {
            if (p != null && p.equals(placeName)) {
                name = p;
                break;
            }
        }
        if (name == null) {
            System.out.println(placeName + " is not found");
        }
        return name;
    }

    public boolean updatePlace(String existingPlace, String updatedPlace) {
        boolean isUpdated = false;
        for (int i = 0; i < places.length; i++) {
            if (places[i] != null && places[i].equals(existingPlace)) {
                places[i] = updatedPlace;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingPlace + " is not found");
        }
        return isUpdated;
    }

    public boolean deletePlace(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < places.length; i++) {
            if (places[i] != null && places[i].equals(value)) {
                for (int j = i; j < places.length - 1; j++) {
                    places[j] = places[j + 1];
                }
                places[places.length - 1] = null;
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