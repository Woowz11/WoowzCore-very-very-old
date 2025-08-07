package woowzcore.prefab;

import woowzengine.api.object.world.GameObject;
import woowzengine.api.script.ScriptCamera;
import woowzengine.api.script.ScriptCameraMovement;
import woowzengine.api.script.ScriptTransform;

public class Player {
    public static GameObject Create(){
        GameObject Player = new GameObject("Игрок");

        Player.AddScript(new ScriptTransform());
        Player.AddScript(new ScriptCamera());
        Player.AddScript(new ScriptCameraMovement());

        return Player;
    }
}
