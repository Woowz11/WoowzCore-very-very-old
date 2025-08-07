package woowzcore.scene.level;

import woowzengine.api.Logger;
import woowzengine.api.object.world.Scene;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class Level extends Scene {
    public abstract int GetID();
    public abstract String GetLevelName(); /* Уровень "GetName()" */
    public abstract String GetDesc();

    @Override public String GetName(){ return "Уровень [" + GetID() + "] \"" + GetLevelName() + "\""; }

    private static final List<Level> AllLevels = new ArrayList<>();
    private static final Map<Integer, Level> AllLevelsByID = new HashMap<>();
    public static final Level GetLevelByID(int ID){ return AllLevelsByID.getOrDefault(ID, null); }

    public static final void RegisterLevels(){
        List<Level> Levels = new ArrayList<>();

        Levels.add(new Level1());

        AllLevels.addAll(Levels);
        for(Level L : Levels){
            Logger.Info("Добавлен " + L.GetName());
            AllLevelsByID.put(L.GetID(), L);
        }
    }
}
