package fr.obscurfight.client.resources;

public enum ResourceType {

    GUI("textures/obscurfight/guis/");

    private final String path;
    private final String fileExtension;

    ResourceType(String path) {
        this(path, ".png");
    }

    ResourceType(String path, String fileExtension) {
        this.path = path;
        this.fileExtension = fileExtension;
    }

    public String getPath() {
        return path;
    }

    public String getFileExtension() {
        return fileExtension;
    }
}
