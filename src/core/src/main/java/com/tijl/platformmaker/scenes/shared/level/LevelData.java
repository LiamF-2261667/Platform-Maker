package com.tijl.platformmaker.scenes.shared.level;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.tijl.platformmaker.eventsystem.EventHandler;
import com.tijl.platformmaker.eventsystem.EventManager;
import com.tijl.platformmaker.scenes.shared.material.Material;
import com.tijl.platformmaker.scenes.shared.material.Materials;
import com.tijl.platformmaker.scenes.shared.material.MaterialsEditType;
import com.tijl.platformmaker.scenes.shared.material.behaviour.BehaviourDatabase;
import com.tijl.platformmaker.scenes.shared.material.events.MaterialCreated;
import com.tijl.platformmaker.scenes.shared.material.TextureDatabase;
import com.tijl.platformmaker.scenes.shared.material.events.MaterialDeleted;
import com.tijl.platformmaker.scenes.shared.material.events.MaterialsEdited;
import com.tijl.platformmaker.scenes.shared.tile.Tile;
import com.tijl.platformmaker.scenes.shared.tile.TileGroup;
import com.tijl.platformmaker.scenes.shared.tile.TileGroupEditedEvent;
import com.tijl.platformmaker.scenes.shared.tile.TileGroupManager;
import com.tijl.platformmaker.dataobjects.Position;
import com.tijl.platformmaker.scenes.shared.tile.TilesEditType;
import com.tijl.platformmaker.scenes.shared.tile.TilesEditedEvent;

import java.util.ArrayList;
import java.util.List;

/**
* The data of a level.
*/
public class LevelData implements EventHandler {
    // Attributes
    private String _name;
    private Texture _thumbnail;
    private Texture _backgroundImage = new Texture("defaultBackground.png");
    private Tile _spawnTile;
    private Music _backgroundMusic;
    private TileGroupManager _tileGroupManager;
    private ArrayList<Material> _materials = new ArrayList<>();
    private BehaviourDatabase _bdb = new BehaviourDatabase();

    // Constructors
    /**
     * The constructor for LevelData
     * @param name the name of the level
     * @param tileGroupManager the tile group manager of the level
     */
    private LevelData(String name, TileGroupManager tileGroupManager) {
        _name = name;

        _materials.add(new Material(Materials.GRASS));
        _materials.add(new Material(Materials.SPIKE));
        _materials.add(new Material(Materials.FLAG));
        _materials.add(new Material(Materials.GROUND));
        _materials.add(new Material(Materials.SPIKE2));
        _materials.add(new Material(Materials.METAL));
        _materials.add(new Material(Materials.BRICK));

        _tileGroupManager = tileGroupManager;

        EventManager.getInstance().registerEvent(this, MaterialCreated.class);
        EventManager.getInstance().registerEvent(this, MaterialDeleted.class);
    }
    /**
     * The constructor for LevelData
     * @param name the name of the level
     */
    public LevelData(String name) {
        this(name, new TileGroupManager());
    }

    public void loadDefaultLevelData() {
        Material spawnMaterial = new Material(Materials.SPAWN);
        _spawnTile = new Tile(new Position(6, 2), spawnMaterial);
        _tileGroupManager.updateAdd(_spawnTile);

        _tileGroupManager.loadDefaultLevelData();
    }

    // Methods
    public String getName() { return _name; }
    public void setName(String name){ _name = name; }
    public Texture getThumbnail() { return _thumbnail; }
    public void setThumbnail(Texture thumbnail) { _thumbnail = thumbnail; }
    public Position getSpawnPosition() { return _spawnTile.getPosition(); }
    public void setSpawnPosition(Position spawnPosition) { _spawnTile.setPosition(spawnPosition); }
    public Texture getBackgroundImage() { return _backgroundImage; }
    public void setBackgroundImage(Texture backgroundImage) { _backgroundImage = backgroundImage; }
    public Music getBackgroundMusic() { return _backgroundMusic; }
    public void setBackgroundMusic(Music backgroundMusic) { _backgroundMusic = backgroundMusic; }
    public TileGroupManager getTileGroupManager() { return _tileGroupManager; }
    public void setTileGroupManager(TileGroupManager tileGroupManager) { _tileGroupManager = tileGroupManager; }
    public ArrayList<Material> getMaterials() { return _materials; }
    public BehaviourDatabase getBehaviourDatabase() { return _bdb; }

    public void dispose() {
        EventManager.getInstance().unregisterAll(this);

        if (_tileGroupManager != null) {
            _tileGroupManager.dispose();
        }
    }

    /**
     * Check if the level has a goal
     * @return true if the level has a goal, false if not
     */
    public boolean hasGoal() {
        // go over every tilegroup
        for (TileGroup tileGroup : _tileGroupManager.getTileGroups()) {
            if (tileGroup.getMaterial().equals(Materials.FLAG)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void handle(Object event) {
        if (event instanceof MaterialCreated) {
            MaterialCreated newMaterialCreated = (MaterialCreated) event;
            Material newMaterial = newMaterialCreated.getMaterial();
            _materials.add(0, newMaterial);

            MaterialsEdited materialsEdited = new MaterialsEdited(newMaterial, MaterialsEditType.CREATED);
            materialsEdited.fire();
        }
        else if (event instanceof MaterialDeleted) {
            MaterialDeleted materialDeleted = (MaterialDeleted) event;
            Material material = materialDeleted.getMaterial();

            List<Tile> tiles = _tileGroupManager.getTilesOfMaterial(material);
            TilesEditedEvent tilesEditedEvent = new TilesEditedEvent(tiles, TilesEditType.REMOVED);
            tilesEditedEvent.fire();

            _materials.remove(material);

            MaterialsEdited materialsEdited = new MaterialsEdited(material, MaterialsEditType.CREATED);
            materialsEdited.fire();
        }
    }

    public static class LevelDataSerializer implements Json.Serializer<LevelData>{
        @Override
        public void write(Json json, LevelData object, Class knownType){
            json.writeObjectStart();

            json.writeValue("_name", object._name);                          // string

            json.setSerializer(TileGroupManager.class, new TileGroupManager.TileGroupManagerSerializer());
            json.writeValue("_tileGroupManager", object._tileGroupManager, TileGroupManager.class);

            if(object._thumbnail != null) {
                json.writeValue("_thumbnail", object._thumbnail.toString());          // filename
            }
            json.writeValue("_spawnTile", object._spawnTile);                 // has default constructor
            if(object._backgroundImage != null) {
                json.writeValue("_backgroundImage", object._backgroundImage.toString());    // filename
            }
            if(object._backgroundMusic != null) {
                json.writeValue("_backgroundMusic", object._backgroundMusic.toString());    // filename
            }

            json.setSerializer(Material.class, new Material.MaterialSerializer());
            json.writeValue("_materials", object._materials, ArrayList.class);

            json.setSerializer(BehaviourDatabase.class, new BehaviourDatabase.BehaviourDatabaseSerializer());
            json.writeValue("_behaviourDatabase", object._bdb, BehaviourDatabase.class);

            json.writeObjectEnd();
        }

        @Override
        public LevelData read(Json json, JsonValue jsonData, Class type){
            // _name
            String levelName = jsonData.get("_name").asString();

            // _tileGroupManager
            json.setSerializer(TileGroupManager.class, new TileGroupManager.TileGroupManagerSerializer());
            TileGroupManager tgm = json.readValue(TileGroupManager.class, jsonData.get("_tileGroupManager"));

            // LevelData
            LevelData levelData = new LevelData(levelName, tgm);

            // _thumbnail
            JsonValue thumbnailName = jsonData.get("_thumbnail");
            if(thumbnailName != null){
                levelData._thumbnail = new Texture(Gdx.files.local(thumbnailName.asString()));
            }

            // _backgroundImage
            JsonValue backgroundImageName = jsonData.get("_backgroundImage");
            if(backgroundImageName != null){
                levelData._backgroundImage = new Texture(backgroundImageName.asString());
            }

            // _backgroundMusic
            JsonValue backgroundMusicName = jsonData.get("_backgroundMusic");
            if(backgroundMusicName != null){
                levelData._backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal(backgroundMusicName.asString()));
            }

            // _materials
            json.setSerializer(Material.class, new Material.MaterialSerializer());
            levelData._materials = json.readValue(ArrayList.class, Material.class, jsonData.get("_materials"));

            // _behaviourDatabase
            json.setSerializer(BehaviourDatabase.class, new BehaviourDatabase.BehaviourDatabaseSerializer());
            levelData._bdb = json.readValue(BehaviourDatabase.class, jsonData.get("_behaviourDatabase"));

            // _spawnPosition
            json.setSerializer(Tile.class, new Tile.TileSerializer());
            levelData._spawnTile = json.readValue(Tile.class, jsonData.get("_spawnTile"));
            levelData._tileGroupManager.forceAdd(levelData._spawnTile);

            return levelData;
        }

    }
}
