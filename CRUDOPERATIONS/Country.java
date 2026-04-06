class Country 
{
    String states[] = new String[26];
    int index;

    public boolean addState(String state) {
        boolean isStateAdded = false;
        if (state != null && !state.isEmpty()) {
            states[index++] = state;
            isStateAdded = true;
        } else {
            System.out.println(state + " is invalid");
        }
        return isStateAdded;
    }

    public void getStates() {
        System.out.println("Available States are:");
        for (String s : states) {
            if (s != null)
                System.out.println(s);
        }
    }

    public String getStateByName(String stateName) {
        String name = null;
        for (String s : states) {
            if (s != null && s.equals(stateName)) {
                name = s;
                break;
            }
        }
        if (name == null) {
            System.out.println(stateName + " is not found");
        }
        return name;
    }

    public boolean updateState(String existingState, String updatedState) {
        boolean isUpdated = false;
        for (int i = 0; i < states.length; i++) {
            if (states[i] != null && states[i].equals(existingState)) {
                states[i] = updatedState;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingState + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteState(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < states.length; i++) {
            if (states[i] != null && states[i].equals(value)) {
                for (int j = i; j < states.length - 1; j++) {
                    states[j] = states[j + 1];
                }
                states[states.length - 1] = null;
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