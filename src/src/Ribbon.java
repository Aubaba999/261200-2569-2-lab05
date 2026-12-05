public class Ribbon extends BaseAccessory implements StatusGuard {
    public Ribbon() {
        super("Ribbon");
    }

    public boolean blocks(String status) {
        return true;
    }
}