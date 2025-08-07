package woowzcore.scene.level;

import woowzcore.prefab.Player;
import woowzengine.api.WE;
import woowzengine.api.object.Model;
import woowzengine.api.object.world.GameObject;
import woowzengine.api.script.ScriptRenderModel;
import woowzengine.api.script.ScriptTransform;

public class Level1 extends Level {
    @Override public int GetID() { return 1; }

    @Override public String GetLevelName() { return "Столбы"; }

    @Override public String GetDesc() { return "Мир полностью состоит из повторяющихся столбов, между которыми очень глубокий обрыв, туда лучше не падать..."; }

    @Override
    public void OnLoad() {
        WE.Scene.AddGameObject(Player.Create());

        GameObject Test = new GameObject();
        Test.AddScript(new ScriptTransform()).GetGameObject().AddScript(new ScriptRenderModel(new Model()));

        WE.Scene.AddGameObject(Test);
    }
}
