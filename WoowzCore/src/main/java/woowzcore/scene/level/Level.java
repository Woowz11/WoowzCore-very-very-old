package woowzcore.scene.level;

import woowzengine.api.Logger;
import woowzengine.api.object.core.Color;
import woowzengine.api.object.world.Scene;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Level extends Scene {
    public final int ID;
    public final String LevelName;
    public final String LevelDescription;

    public Level(int ID, String LevelName, String LevelDescription){ super("Уровень [" + ID + "] \"" + LevelName + "\""); this.ID = ID; this.LevelName = LevelName; this.LevelDescription = LevelDescription; }

    @Override public Color Ambient(){ return Color.BLACK; }

    private static final List<Level> AllLevels = new ArrayList<>();
    private static final Map<Integer, Level> AllLevelsByID = new HashMap<>();
    public static Level LevelByID(int ID){ return AllLevelsByID.getOrDefault(ID, null); }

    public static void RegisterLevels(){
        AllLevels.add(new Level1());

        for(Level L : AllLevels){
            Logger.Info("Добавлен " + L.Name);
            AllLevelsByID.put(L.ID, L);
        }
    }
}
