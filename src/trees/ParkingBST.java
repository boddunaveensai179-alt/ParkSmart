package trees;

public class ParkingBST {

    public SlotNode root;

    // =========================
    // INSERT SLOT
    // =========================

    public SlotNode insert(SlotNode root, int id) {

        if (root == null)
            return new SlotNode(id);

        if (id < root.slotId)
            root.left = insert(root.left, id);

        else if (id > root.slotId)
            root.right = insert(root.right, id);

        return root;
    }

    public void insertSlot(int id) {

        root = insert(root, id);
    }

    // =========================
    // DISPLAY
    // =========================

    public void inorder(SlotNode root) {

        if (root != null) {

            inorder(root.left);

            System.out.println(
                    "Slot: " +
                    root.slotId +
                    " Occupied: " +
                    root.occupied
            );

            inorder(root.right);
        }
    }

    public void displaySlots() {

        inorder(root);
    }

    // =========================
    // SEARCH SLOT
    // =========================

    public SlotNode searchSlot(
            SlotNode root,
            int slotId
    ) {

        if (root == null || root.slotId == slotId)
            return root;

        if (slotId < root.slotId)
            return searchSlot(root.left, slotId);

        return searchSlot(root.right, slotId);
    }

    // =========================
    // MARK SLOT OCCUPIED
    // =========================

    public void occupySlot(int slotId) {

        SlotNode slot =
                searchSlot(root, slotId);

        if (slot != null) {

            slot.occupied = true;
        }
    }

    // =========================
    // FREE SLOT
    // =========================

    public void freeSlot(int slotId) {

        SlotNode slot =
                searchSlot(root, slotId);

        if (slot != null) {

            slot.occupied = false;
        }
    }
}