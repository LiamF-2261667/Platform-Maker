package com.tijl.platformmaker.scenes.shared.level;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.reflect.ClassReflection;
import com.tijl.platformmaker.dataobjects.FloatPosition;
import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.eventsystem.EventHandler;
import com.tijl.platformmaker.eventsystem.EventManager;
import com.tijl.platformmaker.scenes.gamescene.player.PlayerDeathEvent;
import com.tijl.platformmaker.scenes.gamescene.player.PlayerWinEvent;
import com.tijl.platformmaker.scenes.gamescene.winScreen.WinPopup;
import com.tijl.platformmaker.scenes.shared.material.Material;
import com.tijl.platformmaker.scenes.shared.material.Materials;
import com.tijl.platformmaker.scenes.shared.material.TextureDatabase;
import com.tijl.platformmaker.scenesystem.SceneNavigator;
import com.tijl.platformmaker.scenesystem.Scenes;
import com.tijl.platformmaker.scenes.shared.tile.TileGroupEditedEvent;
import com.tijl.platformmaker.scenes.gamescene.player.CollisionDetector;
import com.tijl.platformmaker.scenes.gamescene.player.Player;

/**
* A level that can be edited and played.
*/
public class Level extends Model implements EventHandler {

    // Attributes
    private final LevelData _levelData;
    private final String _folderName;
    private CollisionDetector _collisionDetector;
    private Player _player;
    private boolean _isPlaying = false;
    private float _timePlaying = 0;
    private boolean _playerLost = false;
    private boolean _playerWon = false;
    private boolean _shouldRestart = false;
    private boolean _shouldQuit = false;
    private final Sound DEATHSOUND_FX = Gdx.audio.newSound(Gdx.files.internal("deathSound.mp3"));
    private final Sound WINSOUND_FX = Gdx.audio.newSound(Gdx.files.internal("victorySound.mp3"));
    private boolean _shouldOpenPopup = false;
    private boolean _isOpenPopup = false;

    // Constructors

    /**
     * Constructor for Level
     * @param levelData the data a level contains.
     * @param folderName the name of the folder the level is stored in.
     */
    public Level(LevelData levelData, String folderName) {
        _folderName = folderName;
        _levelData = levelData;

        // Register events
        EventManager.getInstance().registerEvent(this, TileGroupEditedEvent.class);
        EventManager.getInstance().registerEvent(this, PlayerDeathEvent.class);
        EventManager.getInstance().registerEvent(this, PlayerWinEvent.class);
    }

    // Methods
    public LevelData getLevelData() { return _levelData; }
    public Player getPlayer() { return _player; }
    public String getFolderName() { return _folderName; }

    /**
     * Loads the level into the game
     */
    public void load() {
        TextureDatabase.reset();
        TextureDatabase.loadTexture(new Material(Materials.SPAWN));
        for (Material mat : _levelData.getMaterials())
            TextureDatabase.loadTexture(mat);

        _levelData.getBehaviourDatabase().load();
        _levelData.getTileGroupManager().initialise();
    }

    /**
     * Starts the export process for this level
     */
    public void export() {
        try {
            LevelExporter exporter = (LevelExporter) ClassReflection.newInstance(ClassReflection.forName("com.tijl.platformmaker.lwjgl3.LevelExporterImplementation"));
            exporter.export(this);
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Starts the sharing process for this level
     */
    public void share() {
        try {
            LevelExporter exporter = (LevelExporter) ClassReflection.newInstance(ClassReflection.forName("com.tijl.platformmaker.android.MobileLevelSharer"));
            exporter.export(this);
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Updates the level and its components.
     */
    public void update() {
        if(_shouldRestart){
            restart();
            return;
        }
        if (_shouldQuit){
            quit();
            return;
        }
        if (_shouldOpenPopup && !_isOpenPopup){
            new WinPopup(this).open();
            _shouldOpenPopup = false;
            _isOpenPopup = true;
        }

        if (!_isPlaying || _playerWon || _playerLost || _isOpenPopup) return;

        _timePlaying += Gdx.graphics.getDeltaTime();

        // only start reacting once a split second has passed
        if (_timePlaying < 0.1) return;

        _player.update();
    }

    public void dispose() {
        EventManager.getInstance().unregisterAll(this);
        _levelData.dispose();

        DEATHSOUND_FX.dispose();
        WINSOUND_FX.dispose();
    }

    /**
     * Start playing the level.
     * @param shouldNavigate whether the scene should navigate to the game scene, true if it should, false if not.
     */
    public void play(boolean shouldNavigate) {
        _isPlaying = true;
        _levelData.getTileGroupManager().deselect();
        _timePlaying = 0;

        _collisionDetector = new CollisionDetector(_levelData);
        _player = new Player(_collisionDetector);
        _player.setPosition(new FloatPosition(_levelData.getSpawnPosition()));

        if (shouldNavigate) SceneNavigator.loadScene(Scenes.GAME);
    }

    /**
     * Restarts the level.
     * @pre the level is playable
     * @post the level will be restarted from the beginning.
     */
    public void restart() {
        if (!_isPlaying) return;
        _timePlaying = 0;

        _player.setPosition(new FloatPosition(_levelData.getSpawnPosition()));
        _player.setSpeed(new Vector2(0, 0));

        _playerLost = false;
        _playerWon = false;
        _shouldRestart = false;
        _shouldOpenPopup = false;
        _isOpenPopup = false;
    }

    /**
     * Stop playing a level.
     * @pre The level is currently being played
     * @post The level player will be closed
     */
    public void quit() {
        quit(true);
    }
    /**
     * Stop playing a level.
     * @pre The level is currently being played
     * @post The level player will be closed
     * @param shouldNavigate whether the scene should navigate to the previous scene, true if it should, false if not.
     */
    public void quit(boolean shouldNavigate) {
        _isPlaying = false;
        _timePlaying = 0;

        _player = null;
        _collisionDetector = null;

        _playerLost = false;
        _playerWon = false;
        _shouldRestart = false;
        _shouldQuit = false;
        _shouldOpenPopup = false;
        _isOpenPopup = false;

        if (shouldNavigate) SceneNavigator.returnToPreviousScene();
    }

    /**
     * Handles events that are thrown in the application.
     * @param event the event that is thrown
     */
    @Override
    public void handle(Object event) {
        if (event instanceof TileGroupEditedEvent) {
            changed(event);
            return;
        }

        if (!_isPlaying)
            return;

        if (event instanceof PlayerDeathEvent) {
            if(!_playerLost){
                DEATHSOUND_FX.play(1.0f);
                if (SceneNavigator.getPreviousScene() == Scenes.EDITOR) {
                    restart();
                    return;
                }
                _playerLost = true;
            }
            return;
        }

        if (event instanceof PlayerWinEvent) {
            if(!_playerWon){
                WINSOUND_FX.play(0.25f);
                if (SceneNavigator.getPreviousScene() == Scenes.EDITOR) {
                    quit(true);
                    return;
                }
                _playerWon = true;
                return;
            }
        }
    }
    public boolean playerLost(){ return _playerLost; }
    public boolean playerWon(){ return _playerWon; }
    public boolean isOpenPopup(){ return _isOpenPopup; }
    public void shouldRestart(){ _shouldRestart = true; }
    public void shouldQuit(){ _shouldQuit = true; }
    public void shouldOpenPopup(){ _shouldOpenPopup = true;}
}
