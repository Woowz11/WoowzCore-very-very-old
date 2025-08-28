package woowzcore;

import woowzcore.script.ScriptPlayer;
import woowzengine.api.Enum;
import woowzengine.api.object.core.math.vector.Vector3f;
import woowzengine.api.object.render.Light;
import woowzengine.api.object.world.GameObject;
import woowzengine.api.script.ScriptCamera;
import woowzengine.api.script.ScriptLight;
import woowzengine.api.script.ScriptTransform3D;

public class P {
    public static GameObject Camera(){
        return new GameObject("Камера", new ScriptTransform3D(), new ScriptCamera());
    }
    public static GameObject Player(){
        return new GameObject("Игрок", new ScriptPlayer());
    }
    public static GameObject DirectionalLight(float AngleZ, float AngleY, float Intensity){
        return new GameObject("Directional свет", new ScriptTransform3D().Rotate(Vector3f.RIGHT, (float) Math.toRadians(90)).Rotate(Vector3f.FORWARD, (float) Math.toRadians(AngleZ)).Rotate(Vector3f.UP, (float) Math.toRadians(AngleY)), new ScriptLight(new Light(Enum.LightType.Directional).Intensity(Intensity)));
    }
    public static GameObject DefaultAmbient(){
        return new GameObject("Освещение").Hierarchy.Add(
                DirectionalLight( 45, 0, 0.075f),
                DirectionalLight(-45, 0, 0.075f),
                DirectionalLight( 45,90, 0.075f),
                DirectionalLight(-45,90, 0.075f)
        );
    }
    public static void StartObjects(){
        DefaultAmbient().AddToScene();
        Player().AddToScene();
    }
}
