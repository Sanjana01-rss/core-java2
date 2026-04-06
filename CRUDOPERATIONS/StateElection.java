class StateElection 
{
    String partyNames[] = new String[7];
    int index;

    public boolean addParty(String party) {
        boolean isAdded = false;
        if (party != null && !party.isEmpty()) {
            partyNames[index++] = party;
            isAdded = true;
        } else {
            System.out.println(party + " is invalid");
        }
        return isAdded;
    }

    public void getParties() {
        System.out.println("Available Political Parties are:");
        for (String p : partyNames) {
            if (p != null)
                System.out.println(p);
        }
    }

    public String getPartyByName(String partyName) {
        String name = null;
        for (String p : partyNames) {
            if (p != null && p.equals(partyName)) {
                name = p;
                break;
            }
        }
        if (name == null) {
            System.out.println(partyName + " is not found");
        }
        return name;
    }

    public boolean updateParty(String existingParty, String updatedParty) {
        boolean isUpdated = false;
        for (int i = 0; i < partyNames.length; i++) {
            if (partyNames[i] != null && partyNames[i].equals(existingParty)) {
                partyNames[i] = updatedParty;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingParty + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteParty(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < partyNames.length; i++) {
            if (partyNames[i] != null && partyNames[i].equals(value)) {
                for (int j = i; j < partyNames.length - 1; j++) {
                    partyNames[j] = partyNames[j + 1];
                }
                partyNames[partyNames.length - 1] = null;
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