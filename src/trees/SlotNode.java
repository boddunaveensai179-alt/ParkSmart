// ==========================
// FILE: src/trees/SlotNode.java
// ==========================

package trees;

public class SlotNode {

    public int slotId;
    public boolean occupied;

    public SlotNode left;
    public SlotNode right;

    public SlotNode(int slotId) {

        this.slotId = slotId;
        occupied = false;
    }
}