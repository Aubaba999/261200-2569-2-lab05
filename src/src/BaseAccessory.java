// Code shared by every accessory, written once.
public abstract class BaseAccessory implements Accessory {
    private final String name;

    public BaseAccessory(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean canBeEquippedBy(Character c) {
        return true;
    }

    @Override
    public String toString() {
        return name;
    }
}