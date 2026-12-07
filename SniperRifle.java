public class SniperRifle {
    // fields (the rifle's state)
    private String name;
    private int magazineSize;
    private int currentAmmo;
    private int reserveAmmo;
    private int damage;
    private int zoomLevel;

    // constructor
    public SniperRifle(String name, int magazineSize, int reserveAmmo, int damage) {
        this.name = name;
        this.magazineSize = magazineSize;
        this.currentAmmo = magazineSize;
        this.reserveAmmo = reserveAmmo;
        this.damage = damage;
        this.zoomLevel = 1;
    }

    // zoom in the scope (max 8x)
    public void zoomIn() {
        if (zoomLevel < 8) {
            zoomLevel *= 2;
        }
        System.out.println("Zoom: " + zoomLevel + "x");
    }

    // zoom out the scope (min 1x)
    public void zoomOut() {
        if (zoomLevel > 1) {
            zoomLevel /= 2;
        }
        System.out.println("Zoom: " + zoomLevel + "x");
    }

    // shoot at a target at a given distance (in metres)
    public void shoot(int distance) {
        if (currentAmmo == 0) {
            System.out.println("Magazine empty! Reload.");
            return;
        }
        currentAmmo--;

        // damage drops a little with distance, zoom helps accuracy
        int finalDamage = damage - (distance / 50);
        if (zoomLevel >= 4) {
            finalDamage += 10;   // bonus for using the scope
        }
        if (finalDamage < 0) {
            finalDamage = 0;
        }

        System.out.println("BANG! Hit target at " + distance + "m for "
                + finalDamage + " damage. Ammo: " + currentAmmo + "/" + magazineSize);
    }

    // reload from reserve ammo
    public void reload() {
        int needed = magazineSize - currentAmmo;
        if (needed == 0) {
            System.out.println("Magazine already full.");
            return;
        }
        if (reserveAmmo == 0) {
            System.out.println("No reserve ammo!");
            return;
        }
        int toLoad = Math.min(needed, reserveAmmo);
        currentAmmo += toLoad;
        reserveAmmo -= toLoad;
        System.out.println("Reloaded. Ammo: " + currentAmmo + "/" + magazineSize
                + " | Reserve: " + reserveAmmo);
    }

    public static void main(String[] args) {
        SniperRifle rifle = new SniperRifle("Eagle-X", 5, 15, 100);

        rifle.zoomIn();     // 2x
        rifle.zoomIn();     // 4x
        rifle.shoot(200);
        rifle.shoot(350);
        rifle.shoot(500);
        rifle.shoot(100);
        rifle.shoot(150);
        rifle.shoot(50);    // empty
        rifle.reload();
        rifle.shoot(300);
    }
}