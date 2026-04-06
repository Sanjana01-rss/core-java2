class PoliceStation 
{
    String caseNames[] = new String[16];
    int index;

    public boolean addCase(String caseName) {
        boolean isAdded = false;
        if (caseName != null && !caseName.isEmpty()) {
            caseNames[index++] = caseName;
            isAdded = true;
        } else {
            System.out.println(caseName + " is invalid");
        }
        return isAdded;
    }

    public void getCases() {
        System.out.println("Available Cases are:");
        for (String c : caseNames) {
            if (c != null)
                System.out.println(c);
        }
    }

    public String getCaseByName(String caseName) {
        String name = null;
        for (String c : caseNames) {
            if (c != null && c.equals(caseName)) {
                name = c;
                break;
            }
        }
        if (name == null) {
            System.out.println(caseName + " is not found");
        }
        return name;
    }

    public boolean updateCase(String existingCase, String updatedCase) {
        boolean isUpdated = false;
        for (int i = 0; i < caseNames.length; i++) {
            if (caseNames[i] != null && caseNames[i].equals(existingCase)) {
                caseNames[i] = updatedCase;
                isUpdated = true;
                break;
            }
        }
        if (!isUpdated) {
            System.out.println(existingCase + " is not found");
        }
        return isUpdated;
    }

    public boolean deleteCase(String value) {
        boolean isDeleted = false;
        for (int i = 0; i < caseNames.length; i++) {
            if (caseNames[i] != null && caseNames[i].equals(value)) {
                for (int j = i; j < caseNames.length - 1; j++) {
                    caseNames[j] = caseNames[j + 1];
                }
                caseNames[caseNames.length - 1] = null;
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