package api.hitachi.drone.constant;

public enum ModelConstant {
    LIGHTWEIGHT(250.0f), MIDDLEWEIGHT(500.0f), CRUISERWEIGHT(750.0f),HEAVYWEIGHT(1000.0f);
    private final Float capacity;
    ModelConstant( Float capacity) {
        this.capacity = capacity;
    }
    public Float getCapacity() {
        return capacity;
    }
}
