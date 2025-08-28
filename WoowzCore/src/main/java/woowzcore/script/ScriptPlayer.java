package woowzcore.script;

import org.lwjgl.glfw.GLFW;
import woowzcore.P;
import woowzengine.api.Enum;
import woowzengine.api.Logger;
import woowzengine.api.WE;
import woowzengine.api.object.core.Color;
import woowzengine.api.object.core.math.Quaternion;
import woowzengine.api.object.hook.HookKeyPress;
import woowzengine.api.object.world.GameObject;
import woowzengine.api.script.Script;
import woowzengine.api.script.ScriptCameraMovement;
import woowzengine.api.script.ScriptRenderModel;
import woowzengine.api.script.ScriptTransform3D;

public class ScriptPlayer extends Script {
    boolean FreeCamera = false;

    GameObject Body;
    ScriptTransform3D BodyT;

    GameObject Skin;

    GameObject Head;
    GameObject Camera;
    ScriptCameraMovement CM;

    @Override public void OnStart() {
        Body = OwnerGO();

        BodyT = new ScriptTransform3D().Pivot(0,-1,0);
        Body.Script.Add(BodyT);

        Skin = new GameObject("Кожа", new ScriptTransform3D().Size(1,1.8f,0.4f));
        Skin.Hierarchy.Parent(Body);

        ScriptRenderModel SkinRM = new ScriptRenderModel().Mesh(WE.Resource.CR.Get("Player", Enum.ResourceType.Mesh).ToLink());
        Skin.Script.Add(SkinRM);

        SkinRM.Model.Material().CubeMap(WE.Resource.CR.Get("Sky", Enum.ResourceType.Texture).ToLink());
        SkinRM.Model.Material().CBReflectTexture(WE.Resource.GetSolidWhiteTexture().ToLink());
        SkinRM.Model.Material().Color(new Color().RED());


        Head = new GameObject("Голова", new ScriptTransform3D().Position(0,1.7f,0));
        Head.Hierarchy.Parent(Body);

        Camera = P.Camera().Hierarchy.Parent(Head);
        CM = new ScriptCameraMovement();
        Camera.Script.Add(CM);

        FreeCamera(false);
    }

    HookKeyPress HKP;

    @Override public void OnEnable(){
        HKP = new HookKeyPress((Key, Scancode, Action, Mods) -> {
            if(Action == GLFW.GLFW_PRESS){
                if(Key == GLFW.GLFW_KEY_F1){
                    Logger.Info("Свободная камера в" + (FreeCamera ? "ы" : "") + "ключена!");
                    FreeCamera(!FreeCamera);
                }
            }
        });
    }

    @Override public void OnDisable(){
        HKP.Remove();
    }

    void FreeCamera(boolean FreeCamera){
        this.FreeCamera = FreeCamera;

        if(FreeCamera){
            CM.HasPitchLimit(false);
            CM.MovingEnabled(true );
        }else{
            Camera.Script.Get(ScriptTransform3D.class).WPosition(Head.Script.Get(ScriptTransform3D.class).WPosition()).Rotation(new Quaternion());

            CM.HasPitchLimit(true );
            CM.MovingEnabled(false);
        }
    }

    @Override public void OnUpdate(){
        BodyT.Rotation(new Quaternion().SetEuler(0, Camera.Script.Get(ScriptTransform3D.class).Rotation().GetEuler()[1], 0));
    }
}
