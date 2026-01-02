package data;

public enum ColorData {
    RED("красный"),
    BLACK("чёрный");

    private String name;

    ColorData(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
