class Youtube 
{
    String videotitlenames[] = new String[15];
    int index;

    public boolean addVideoTitle(String title) {
        if (title != null && !title.isEmpty()) {
            if (index < videotitlenames.length) {
                videotitlenames[index++] = title;
                return true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(title + " is invalid");
        }
        return false;
    }

    public void getVideoTitles() {
        System.out.println("Video Titles:");
        for (String v : videotitlenames) {
            if (v != null) {
                System.out.println(v);
            }
        }
    }

    public String getVideoByName(String name) {
        for (String v : videotitlenames) {
            if (v != null && v.equals(name)) {
                return v;
            }
        }
        System.out.println(name + " is not found");
        return null;
    }

    public boolean updateVideo(String oldName, String newName) {
        for (int i = 0; i < videotitlenames.length; i++) {
            if (videotitlenames[i] != null && videotitlenames[i].equals(oldName)) {
                videotitlenames[i] = newName;
                return true;
            }
        }
        System.out.println(oldName + " is not found");
        return false;
    }

    public boolean deleteVideo(String name) {
        for (int i = 0; i < videotitlenames.length; i++) {
            if (videotitlenames[i] != null && videotitlenames[i].equals(name)) {

                for (int j = i; j < videotitlenames.length - 1; j++) {
                    videotitlenames[j] = videotitlenames[j + 1];
                }
                videotitlenames[videotitlenames.length - 1] = null;

                return true;
            }
        }
        System.out.println(name + " is not found");
        return false;
    }
}