package com.tijl.platformmaker.scenes.shared.material;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * Singleton that generates unique IDs for materials
 */
public class MaterialIDGenerator {
    // Attributes
    private static int id = Materials.values().length;
    private final static Stack<Integer> availableIDs = new Stack<>();

    // Methods
    /**
     * Generates a new ID for a material
     * Does not work if you can delete materials
     * @return the new ID
     */
    public static int generateID() {
        if (!availableIDs.isEmpty())
            return availableIDs.pop();
        return id++;
    }

    /**
     * Frees an ID so it can be used again
     * @param id the material ID to free
     */
    public static void freeID(int id) { availableIDs.add(id); }

    /**
     * Resets the ID generator
     * @param materials the materials that are currently in use
     */
    public static void reset(List<Material> materials) {
        id = Materials.values().length + 1;
        availableIDs.clear();
        fillAvailableIDs(materials);
    }

    /**
     * Fills the available IDs stack with IDs that are not in use
     * @param materials the materials that are currently in use
     */
    private static void fillAvailableIDs(List<Material> materials) {
        List<Integer> usedIDs = new ArrayList<>();
        int maxID = 0;

        for (Material material : materials) {
            if (material.getId() > maxID)
                maxID = material.getId();
            usedIDs.add(material.getId());
        }
        id = maxID + 1;

        for (int i = Materials.values().length - 1; i < maxID; i++) {
            if (!usedIDs.contains(i))
                availableIDs.add(i);
        }
    }
}
