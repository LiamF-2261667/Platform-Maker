package com.tijl.platformmaker.scenes.shared.tile;

import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.tijl.platformmaker.dataobjects.Position;
import com.tijl.platformmaker.eventsystem.EventHandler;
import com.tijl.platformmaker.eventsystem.EventManager;
import com.tijl.platformmaker.scenes.shared.material.Material;
import com.tijl.platformmaker.scenes.shared.material.Materials;
import com.tijl.platformmaker.scenes.shared.material.behaviour.Behaviour;
import com.tijl.platformmaker.scenes.shared.material.behaviour.BehaviourDatabase;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
* Manage TileGroups
*/
public class TileGroupManager implements EventHandler {
    // Attributes
    private List<TileGroup> _tileGroups = new ArrayList<TileGroup>();
    private TileGroup _selectedTileGroup = null;
    private Tile _selectedTile = null;

    // Constructors

    /**
     * The constructor for TileGroupManager
     */
    public TileGroupManager() {
        EventManager.getInstance().registerEvent(this, TilesEditedEvent.class);
    }

    // Methods
    public void loadDefaultLevelData() {
        ArrayList<Tile> tiles0 = new ArrayList<Tile>();
        for (int i = 0; i < 10; i++) {
            tiles0.add(new Tile(new Position(i + 3, 0), new Material(Materials.GRASS)));
            tiles0.add(new Tile(new Position(i + 3, 1), new Material(Materials.GRASS)));
        }
        _tileGroups.add(new TileGroup(tiles0, tiles0.get(0).getMaterial()));

        ArrayList<Tile> tiles1 = new ArrayList<Tile>();
        tiles1.add(new Tile(new Position(10, 2), new Material(Materials.FLAG)));
        _tileGroups.add(new TileGroup(tiles1, tiles1.get(0).getMaterial()));

        initialise();
    }

    public void initialise() {
        updateAllTileGroupConnections();
    }

    public void dispose() {
        EventManager.getInstance().unregisterAll(this);
    }

    public List<TileGroup> getTileGroups(){ return _tileGroups; }

    /**
     * Searches which TileGroups are next to a tile.
     * @param tile the tile we are searching tilegroups for.
     * @return a list of tileGroups that our tile will become part of.
     */
    private List<TileGroup> findAdjacentGroups(Tile tile) {
        List<TileGroup> partOfList = new ArrayList<>();
        for (TileGroup tilegroup: _tileGroups) { //Go through every TileGroup
            //check if the tilegroup is the same material.
            if (tilegroup.getMaterial().getId() == tile.getMaterial().getId()) {
                //see if there's a neighboring tile.
                for (Tile tile1 : tilegroup.getTiles()) {
                    if (tile1.isNextTo(tile.getPosition())) {
                        partOfList.add(tilegroup);
                        break;
                    }
                }
            }
        }
        return partOfList;
    }

    /**
     * Handles the merging and creating of tilegroups for a changed tile.
     * @param tile the tile that has been changed
     */
    private void handleUpdateAdditions(Tile tile) {
        List<TileGroup> partOfList = findAdjacentGroups(tile); //Find all lists that the tile will become a part of
        if (partOfList.isEmpty()) { //If there aren't any groups, make a new one.
            TileGroup group = new TileGroup(tile, tile.getMaterial());
            _tileGroups.add(group);
            new TileGroupEditedEvent(group, TilesEditType.PLACED).fire();
            return;
        }
        partOfList.get(0).addTile(tile);
        for (int i = partOfList.size() - 1; i > 0; i--) { //
            mergeTileGroups(partOfList.get(0), partOfList.get(i));
        }
    }

    /**
     * Finds the tile group that contains a specific tile.
     * @param tile The tile of which we need to find the tile group
     * @return The tile group that belongs to the tile. In case there is no group a tile belongs to null will be returned
     */
    private TileGroup findTileGroup(Tile tile) {
        TileGroup groupoftile = null;
        for (TileGroup tilegroup: _tileGroups) { //Find the TileGroup where Tile is a part of.
            if (tilegroup.hasTile(tile)) {
                groupoftile = tilegroup;
                break;
            }
        }
        return groupoftile;
    }

    /**
     * Splits a TileGroup into different tile groups.
     * @param groupoftile the group that tile is currently a part of
     * @pre a tile with more than two neighbors in the tilegroup is being deleted
     */
    private void splitTileGroups(TileGroup groupoftile) {
        List<Tile> breaker = new ArrayList<>();
        List<Tile> foundTiles = new ArrayList<Tile>();
        while (foundTiles.size() != groupoftile.getTiles().size()) { //While not all neighbors have been found.
            for (Tile neighbor: groupoftile.getTiles()) { //Go through all neighbors
                if (!foundTiles.contains(neighbor)) { //Check if the neighbor has already been found in another TileGroup.
                    breaker = new ArrayList<Tile>();
                    breaker = groupoftile.findPath(neighbor, breaker);
                    TileGroup newGroup = new TileGroup(breaker, groupoftile.getMaterial());
                    _tileGroups.add(newGroup);

                    new TileGroupEditedEvent(newGroup, TilesEditType.PLACED).fire();
                    break;
                }
            }
            for (Tile neighbor: groupoftile.getTiles()) { //Go through all neighbors.
                if (breaker.contains(neighbor)) { //Check if the new TileGroup has found a neighbor of the tile.
                    foundTiles.add(neighbor); //List of found neighbors, stop once all neighbors are found.
                }
            }
        }
    }

    /**
     * Handles the breakup and deletion of tilegroups for a changed tile.
     * @param tile The tile that has been changed
     */
    private void handleUpdateDeletions(Tile tile) {
        TileGroup groupoftile = findTileGroup(tile);
        List<Tile> neighbors = new ArrayList<>();
        if (groupoftile == null) {return;} //Tile didn't exist before.
        for (Tile neighborTile : groupoftile.getTiles()) {
            if (neighborTile.isNextTo(tile.getPosition())) {
                neighbors.add(neighborTile);
            }
        }

        if (neighbors.isEmpty()) { //no neighbours, tile nolonger belongs to it's group
            groupoftile.removeTile(tile);
            if (groupoftile.getTiles().isEmpty()) { // Tile was the only tile in the group left
                _tileGroups.remove(groupoftile);
                new TileGroupEditedEvent(groupoftile, TilesEditType.REMOVED).fire();
            }
            else {
                splitTileGroups(groupoftile);
                _tileGroups.remove(groupoftile);
                new TileGroupEditedEvent(groupoftile, TilesEditType.REMOVED).fire();
            }
        }
        else {
            groupoftile.removeTile(tile);
            splitTileGroups(groupoftile);
            _tileGroups.remove(groupoftile);
            new TileGroupEditedEvent(groupoftile, TilesEditType.REMOVED).fire();
        }
    }

    /**
     * Simply adds a tile to the tilegroupmanager without any checking for groups, etc.
     * @param tile the tile to add
     */
    public void forceAdd(Tile tile) {
        _tileGroups.add(new TileGroup(tile, tile.getMaterial()));
    }

    /**
     * Updates a new tile in every TileGroup in which the tile appears,
     * this includes removing and adding tiles from/to appropriate TileGroups or creating a new TileGroup altogether.
     * When a move happens, Deletion and Addition both happen together.
     * @param tile The tile that has been changed
     * @pre Tile must exist
     * @post TileGroups have been updated accordingly
     */
    public void updateAdd(Tile tile){
        handleUpdateAdditions(tile);
        handleAdditionConnections(tile);

        TileGroup tileGroup = getTileGroupForTile(tile);
        tileGroup.update();
    }

    /**
     * Updates a removed tile in every TileGroup in which the tile appears,
     * this includes removing and adding tiles from/to appropriate TileGroups or creating a new TileGroup altogether.
     * When a move happens, Deletion and Addition both happen together.
     * @param tile The tile that has been changed
     * @pre Tile must exist
     * @post TileGroups have been updated accordingly
     */
    public void updateRemove(Tile tile){
        TileGroup tileGroup = getTileGroupForTile(tile);
        handleRemovalConnections(tile);
        handleUpdateDeletions(tile);

        if (tileGroup != null)
            tileGroup.update();
    }

    /**
     * Updates a moved tile in every TileGroup in which the tile appears,
     * this includes removing and adding tiles from/to appropriate TileGroups or creating a new TileGroup altogether.
     * When a move happens, Deletion and Addition both happen together.
     * @param tile The tile that has been changed
     * @pre Tile must exist
     * @post TileGroups have been updated accordingly
     */
    public void updateMove(Tile tile){
        handleUpdateDeletions(tile);
        handleUpdateAdditions(tile);
    }

    /**
     * Merge 2 tilegroups
     * @param group1 A tilegroup
     * @param group2 A tilegroup
     * @pre group1
     * @post group1 contains the result of the merge of group1 and group2
     */
    private void mergeTileGroups(TileGroup group1, TileGroup group2){
        if (group1 != group2) {
            for (Tile tile: group2.getTiles()) {
                group1.addTile(tile); //add all tiles from group1 into group2
            }
            _tileGroups.remove(group2); //delete group2

            new TileGroupEditedEvent(group2, TilesEditType.REMOVED).fire();
            new TileGroupEditedEvent(group1, TilesEditType.CHANGED).fire();
        }
    }

    /**
     * Handle an event
     * @param event the event to handle
     */
    @Override
    public void handle(Object event) {
        if (event instanceof TilesEditedEvent){
            TilesEditedEvent tilesEditedEvent = (TilesEditedEvent) event;

            for (Tile tile : tilesEditedEvent.getTiles()){
                if (tilesEditedEvent.getEditType() == TilesEditType.PLACED){
                    updateAdd(tile);
                }
                else if (tilesEditedEvent.getEditType() == TilesEditType.REMOVED){
                    updateRemove(tile);
                }
                else if (tilesEditedEvent.getEditType() == TilesEditType.MOVED){
                    updateMove(tile);
                }
            }

            if (tilesEditedEvent.getEditType() == TilesEditType.MOVED)
                updateAllTileGroupConnections();
        }
    }

    /**
     * Get the tile at position
     * @param position A position
     * @return The tile on position or null if there is no tile on position
     */
    public Tile getTileAtPosition(Position position){
        for(TileGroup tileGroup: _tileGroups){
            for(Tile tile : tileGroup.getTiles()){
                if(position.equals(tile.getPosition())){
                    return(tile);
                }
            }
        }
        return null;
    }

    /**
     * Get the tile group at position
     * @param position A position
     * @return The tile group on position or null if there is no tile group on position
     */
    public TileGroup getTileGroupAtPosition(Position position){
        for(TileGroup tileGroup: _tileGroups){
            for(Tile tile : tileGroup.getTiles()){
                if(position.equals(tile.getPosition())){
                    return(tileGroup);
                }
            }
        }
        return null;
    }

    /**
     * Get the tile group for a tile
     * @param tile A tile
     * @return The tile group that contains the tile
     *  | null if there is no tile group that contains the tile
     */
    public TileGroup getTileGroupForTile(Tile tile){
        for(TileGroup tileGroup: _tileGroups){
            if(tileGroup.hasTile(tile)){
                return tileGroup;
            }
        }
        return null;
    }

    public TileGroup getSelectedTileGroup(){ return _selectedTileGroup; }
    public Tile getSelectedTile(){ return _selectedTile; }

    /**
     * Select a tile group
     * @param tileGroup A tile group
     * @post the tile group is selected
     */
    private void selectTileGroup(TileGroup tileGroup){
        tileGroup.select();
        _selectedTileGroup = tileGroup;
    }

    /**
     * Select a tile in a tile group
     * @param tileGroup A tile group
     * @param tile A tile
     * @pre tile is a part of tileGroup
     * @post The tile is selected
     */
    private void selectTile(TileGroup tileGroup, Tile tile){
        tileGroup.select(tile);
        _selectedTile = tile;
    }

    /**
     * Select a tile
     * @param tile A tile
     * @post The tile is selected
     */
    private void selectTile(Tile tile){
        selectTile(findTileGroup(tile), tile);
    }

    /**
     * Deselect a tile group
     * @param tileGroup A tile group
     * @post the tile group is deselected
     */
    private void deselectTileGroup(TileGroup tileGroup){
        tileGroup.deselect();
        _selectedTileGroup = null;
    }

    /**
     * Deselect a tile
     * @param tileGroup A tile group
     * @param tile A tile
     * @post The tile is deselected
     */
    private void deselectTile(TileGroup tileGroup, Tile tile){
        if (tileGroup != null){
            tileGroup.deselect(tile);
            _selectedTile = null;
        }
    }

    /**
     * Deselect a tile
     * @param tile A tile
     * @post The tile is deselected
     */
    private void deselectTile(Tile tile){
        deselectTile(findTileGroup(tile), tile);
    }

    /**
     * Toggle select when there is already a tile group selected
     * @param tileAtPos A tile
     * @param groupAtPos A tile group
     * @pre groupAtPos contains tileAtPos
     */
    private void toggleSelectWhenGroupSelected(Tile tileAtPos, TileGroup groupAtPos){
        if(_selectedTileGroup.hasTile(tileAtPos)){  // tile is part of selected group
            if(groupAtPos.getTiles().size() > 1){
                // select only tile
                deselectTileGroup(_selectedTileGroup);
                selectTile(groupAtPos, tileAtPos);
            }
        }
        else {  // tile is not part of selected group
            // select new group
            deselectTileGroup(_selectedTileGroup);
            selectTileGroup(groupAtPos);
        }
    }

    /**
     * Toggle select when there is already a tile selected
     * @param tileAtPos A tile
     * @param groupAtPos A tile group
     * @pre groupAtPos contains tileAtPos
     */
    private void toggleSelectWhenTileSelected(TileGroup groupAtPos, Tile tileAtPos) {
        if (groupAtPos.hasTile(_selectedTile)){     // tile in same group
            deselectTile(_selectedTile);
            selectTile(groupAtPos, tileAtPos);
        }
        else {
            // deselect tile
            deselectTile(_selectedTile);
            selectTileGroup(groupAtPos);
        }
    }

    /**
     * Toggle selection of a tile group or tile at position
     * @param position A position
     * @post The tile group or tile at position is selected / deselected
     */
    public void toggleSelect(Position position){
        Tile tileAtPos = getTileAtPosition(position);
        TileGroup groupAtPos = findTileGroup(tileAtPos);

        if(_selectedTileGroup == null && _selectedTile == null){    // nothing selected
            // select group
            selectTileGroup(groupAtPos);
        }
        else if (_selectedTileGroup != null && _selectedTile == null){  // group selected
            toggleSelectWhenGroupSelected(tileAtPos, groupAtPos);
        }
        else if (_selectedTileGroup == null && _selectedTile != null){  // tile selected
            toggleSelectWhenTileSelected(groupAtPos, tileAtPos);
        }
        else {  // both selected
            // deselect group and tile
            deselect();
        }
    }

    /**
     * Deselect the currently selected tile group and tile
     */
    public void deselect(){
        if(_selectedTileGroup != null){
            deselectTileGroup(_selectedTileGroup);
        }
        if(_selectedTile != null){
            deselectTile(_selectedTile);
        }
    }

    /**
     * Checks if there is no tile yet at position
     * @param position A position
     * @return True if there is no tile on position
     */
    public boolean isFree(Position position){
        for (TileGroup tileGroup : _tileGroups){
            for(Tile tile : tileGroup.getTiles()){
                if(position.equals(tile.getPosition())){
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Checks if a tile can be placed at position
     * @param position A position
     * @return True if a tile can be placed at position
     */
    public boolean canPlace(Position position){
        if (!isFree(position)){
            return false;
        }
        Tile tile = getTileAtPosition(new Position(position.x, position.y - 1));
        return tile == null || !tile.getMaterial().equals(Materials.SPAWN);
    }

    /**
     * Checks if a tile can be placed at positions
     * @param positions A list of positions
     * @return True if a tile can be placed at positions
     */
    public boolean canPlace(List<Position> positions){
        for (TileGroup tileGroup : _tileGroups){
            for(Tile tile : tileGroup.getTiles()){
                if(positions.contains(tile.getPosition())){
                    return false;
                }

                if(tile.getMaterial().equals(Materials.SPAWN))
                    if (positions.contains(new Position(tile.getPosition().x, tile.getPosition().y + 1)))
                        return false;
            }
        }

        return true;
    }

    /**
     * Handle the connections of a tile that's been added and its adjacent tiles
     * @param tile A tile
     */
    private void handleAdditionConnections(Tile tile){
        // Update connections of added tile
        HashMap<Direction, Tile> adjacentTiles = getConnections(tile);
        updateConnections(tile, adjacentTiles);

        // Update connections of surrounding tiles
        for (Direction direction : Direction.values()){
            Tile adjacentTile = adjacentTiles.get(direction);
            if (adjacentTile == null)
                continue;

            if (BehaviourDatabase.getBehaviour(tile.getMaterial()).isSolid()) {
                adjacentTile.setConnections(getOppositeDirection(direction));
                getTileGroupForTile(adjacentTile).update();
            }
        }
    }

    /**
     * Handle the connections of adjacent tiles to the tile that's been removed
     * @param tile A tile
     */
    private void handleRemovalConnections(Tile tile){
        HashMap<Direction, Tile> adjacentTiles = getConnections(tile);

        // Update connections of surrounding tiles
        for (Direction direction : Direction.values()){
            Tile adjacentTile = adjacentTiles.get(direction);
            if (adjacentTile == null)
                continue;

            if (BehaviourDatabase.getBehaviour(tile.getMaterial()).isSolid()) {
                adjacentTile.removeConnections(getOppositeDirection(direction));
                getTileGroupForTile(adjacentTile).update();
            }
        }
    }

    /**
     * Update the connections of a tile based on its adjacent tiles
     * @param tile A tile
     * @param adjacentTiles A hashmap with the connections of the tile
     */
    private void updateConnections(Tile tile, HashMap<Direction, Tile> adjacentTiles){
        for (Direction direction : Direction.values()){
            Tile adjacentTile = adjacentTiles.get(direction);
            if (adjacentTile == null) {
                tile.removeConnections(direction);
                continue;
            }

            if (!BehaviourDatabase.getBehaviour(adjacentTile.getMaterial()).isSolid())
                tile.removeConnections(direction);
            else
                tile.setConnections(direction);
        }
    }

    /**
     * Update the connections of all the tiles in a tile group
     * @param tileGroup A tile group
     */
    private void updateTileGroupConnections(TileGroup tileGroup){
        for (Tile tile : tileGroup.getTiles()){
            HashMap<Direction, Tile> adjacentTiles = getConnections(tile);
            updateConnections(tile, adjacentTiles);
        }
        tileGroup.update();
    }

    /**
     * Update the connections of all the tiles in all the tile groups
     */
    private void updateAllTileGroupConnections(){
        for (TileGroup tileGroup : _tileGroups){
            updateTileGroupConnections(tileGroup);
        }
    }

    /**
     * Get the connections of a tile
     * @param tile A tile
     * @return A hashmap with the connections of the tile
     *  | tile is null if there is no tile at the position
     */
    private HashMap<Direction, Tile> getConnections(Tile tile){
        HashMap<Direction, Tile> adjacentTiles = new HashMap<>();
        adjacentTiles.put(Direction.UP,
            getTileAtPosition(new Position(tile.getPosition().x, tile.getPosition().y + 1)));
        adjacentTiles.put(Direction.DOWN,
            getTileAtPosition(new Position(tile.getPosition().x, tile.getPosition().y - 1)));
        adjacentTiles.put(Direction.LEFT,
            getTileAtPosition(new Position(tile.getPosition().x - 1, tile.getPosition().y)));
        adjacentTiles.put(Direction.RIGHT,
            getTileAtPosition(new Position(tile.getPosition().x + 1, tile.getPosition().y)));
        return adjacentTiles;
    }

    /**
     * Get the opposite direction of a direction
     * @param direction A direction
     * @return The opposite direction of direction
     */
    public Direction getOppositeDirection(Direction direction){
        switch (direction){
            case UP:
                return Direction.DOWN;
            case DOWN:
                return Direction.UP;
            case LEFT:
                return Direction.RIGHT;
            case RIGHT:
                return Direction.LEFT;
            default:
                return null;
        }
    }

    public List<Tile> getTilesOfMaterial(Material material){
        List<Tile> tiles = new ArrayList<>();
        for (TileGroup tileGroup : _tileGroups){
            if (tileGroup.getMaterial().equals(material)){
                tiles.addAll(tileGroup.getTiles());
            }
        }
        return tiles;
    }

    public static class TileGroupManagerSerializer implements Json.Serializer<TileGroupManager> {
        @Override
        public void write(Json json, TileGroupManager object, Class knownType) {
            json.writeObjectStart();

            json.setSerializer(TileGroup.class, new TileGroup.TileGroupSerializer());
            json.writeValue("_tileGroups", object._tileGroups, ArrayList.class);

            json.writeObjectEnd();
        }

        @Override
        public TileGroupManager read(Json json, JsonValue jsonData, Class type) {
            TileGroupManager tileGroupManager = new TileGroupManager();
            json.setSerializer(TileGroup.class, new TileGroup.TileGroupSerializer());
            tileGroupManager._tileGroups = json.readValue(ArrayList.class, TileGroup.class, jsonData.get("_tileGroups"));

            tileGroupManager._tileGroups.removeIf(tileGroup -> tileGroup.getMaterial().equals(Materials.SPAWN));

            return tileGroupManager;
        }
    }
}
