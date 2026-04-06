class Military 
{
    String weaponNames[] = new String[21];
    int index;
	
    public boolean addWeapon(String weapon) {
        boolean isAdded = false;
        if (weapon != null && !weapon.isEmpty()) {
            if (index < weaponNames.length) {
                weaponNames[index++] = weapon;
                isAdded = true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(weapon + " is invalid");
        }
        return isAdded;
    }

    public void getWeapons() {
        System.out.println("Military Weapons are:");
        for (String w : weaponNames) {
            if (w != null)
                System.out.println(w);
        }
    }

    public String getWeaponByName(String weaponName) {
        String name = null;
        for (String w : weaponNames) {
            if (w != null && w.equals(weaponName)) {
                name = w;
                break;
            }
        }
        if (name == null) {
            System.out.println(weaponName + " is not found");
        }
        return name;
    }

    public boolean updateWeapon(String existingWeapon, String updatedWeapon) {
        boolean isUpdated = false;
        for (int i = 0; i < weaponNames.length; i++) {
            if (weaponNames[i] != null && weaponNames[i].equals(existingWeapon)) {
                weaponNames[i] = updatedWeapon;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingWeapon + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteWeapon(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < weaponNames.length; i++) {
            if (weaponNames[i] != null && weaponNames[i].equals(value)) {
                for (int j = i; j < weaponNames.length - 1; j++) {
                    weaponNames[j] = weaponNames[j + 1];
                }
                weaponNames[weaponNames.length - 1] = null;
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