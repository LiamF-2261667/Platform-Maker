package com.tijl.platformmaker.scenes.shared.material.behaviour;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.reflect.ClassReflection;
import com.tijl.platformmaker.scenes.shared.level.LevelData;
import com.tijl.platformmaker.scenes.shared.material.behaviour.behaviours.BackgroundBehaviour;
import com.tijl.platformmaker.scenes.shared.material.behaviour.behaviours.DeadlyBehaviour;
import com.tijl.platformmaker.scenes.shared.material.behaviour.behaviours.GoalBehaviour;
import com.tijl.platformmaker.scenes.shared.material.behaviour.behaviours.NeutralBehaviour;
import com.tijl.platformmaker.scenes.shared.material.Material;
import com.tijl.platformmaker.scenes.shared.material.Materials;
import com.tijl.platformmaker.scenes.shared.tile.Tile;
import com.tijl.platformmaker.scenes.shared.tile.TileGroupManager;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * A singleton database that keeps track of the behaviour of materials
 */
public class BehaviourDatabase {

    // Attributes
    private static final HashMap<Material, Behaviour> defaultBehaviours = new HashMap<Material, Behaviour>() {{
        put(new Material(Materials.SPAWN), new BackgroundBehaviour());
        put(new Material(Materials.GRASS), new NeutralBehaviour());
        put(new Material(Materials.SPIKE), new DeadlyBehaviour());
        put(new Material(Materials.FLAG), new GoalBehaviour());
        put(new Material(Materials.GROUND), new NeutralBehaviour());
        put(new Material(Materials.SPIKE2), new DeadlyBehaviour());
        put(new Material(Materials.METAL), new NeutralBehaviour());
        put(new Material(Materials.BRICK), new NeutralBehaviour());
    }};

    private static HashMap<Material, Behaviour> behaviours = defaultBehaviours;
    private HashMap<Material, Behaviour> behavioursToLoad = defaultBehaviours;

    // Constructors
    public BehaviourDatabase() { }
    public BehaviourDatabase(HashMap<Material, Behaviour> behaviours) {
        behavioursToLoad = behaviours;
    }

    // Methods
    public void load() {
        BehaviourDatabase.behaviours = behavioursToLoad;
    }

    public static Behaviour getBehaviour(Material material) {
        Behaviour behaviour = behaviours.get(material);
        if (behaviour == null) {
            for (Material key : behaviours.keySet()) {
                if (key.equals(material)) {
                    behaviour = behaviours.get(key);
                    break;
                }
            }
        }

        return behaviour;
    }

    public static void setBehaviour(Material material, Behaviour behaviour) {
        behaviours.put(material, behaviour);

        for (Material key : behaviours.keySet()) {
            if (key.equals(material)) {
                behaviours.put(key, behaviour);
                break;
            }
        }
    }

    public static void removeBehaviour(Material material) {
        behaviours.remove(material);

        for (Material key : behaviours.keySet()) {
            if (key.equals(material)) {
                behaviours.remove(key);
                break;
            }
        }
    }

    public static class BehaviourDatabaseSerializer implements Json.Serializer<BehaviourDatabase> {
        @Override
        public void write(Json json, BehaviourDatabase object, Class knownType) {
            json.writeObjectStart();

            json.writeObjectStart("behaviours");
            for (Material key : behaviours.keySet()) {
                json.writeObjectStart(String.valueOf(key.getId()));
                json.writeValue("class", behaviours.get(key).getClass().getName());
                json.writeObjectEnd();
            }

            json.writeObjectEnd();
        }

        @Override
        public BehaviourDatabase read(Json json, JsonValue jsonData, Class type) {
            JsonValue behavioursJson = jsonData.get("behaviours");
            HashMap<Material, Behaviour> behavioursToLoad = new HashMap<>();
            for (JsonValue behaviourJson = behavioursJson.child(); behaviourJson != null; behaviourJson = behaviourJson.next()) {
                try {
                    behavioursToLoad.put(
                        new Material(Integer.parseInt(behaviourJson.name)),
                        (Behaviour) ClassReflection.newInstance(ClassReflection.forName(behaviourJson.getString("class")))
                    );
                } catch (Exception e) {
                    Gdx.app.error("BehaviourDatabase", "Error reading behaviour from json: " + e.getMessage());
                }
            }
            return new BehaviourDatabase(behavioursToLoad);
        }
    }
}
