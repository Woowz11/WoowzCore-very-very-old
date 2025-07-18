package woowzcore;

import woowzengine.api.Config;
import woowzengine.api.WE;
import woowzengine.api.object.GameObject;
import woowzengine.api.object.Scene;
import woowzengine.api.object.math.Color;
import woowzengine.api.object.math.vector.Vector3f;
import woowzengine.api.object.script.CameraBaseMovementScript;
import woowzengine.api.object.script.CameraScript;
import woowzengine.api.object.script.TransformScript;

public class Start {
    public static GameObject Camera;

    public static void main(String[] Args){
        try{
            WE.Install.Start(Config.Start()
                    .SetName  ("WoowzCore")
                    .SetID    ("WoowzCore")
                    .SetAuthor("Woowz11"  )
            );

            WE.Install.CreateWindow(Config.CreateWindow()
                    .SetTransparentBuffer(true)
                    .SetDevMode(true)
                    .SetTitle("WoowzCore")
            );

            new Scene() {
                @Override public void OnLoad(){
                    Camera = new GameObject();
                    Camera.Name = "CAMERA";

                    Camera.AddScript(new TransformScript());
                    Camera.AddScript(new CameraScript());

                    Camera.AddScript(new CameraBaseMovementScript());

                    WE.Scene.AddGameObject(Camera);

                    WE.Scene.AddGameObject(CreateTrash(new Vector3f(3,0,3)));
                }

                @Override public Color GetBackgroundColor(){
                    return Color.Gradient(Color.RainbowGradient, (float) (Math.sin((double) WE.Engine.GetWorkTime() / 1000)+1)/2).A(0.125f);
                }
            }.SetThatScene();

            while (WE.Install.DoCycle()){
                WE.Install.StartCycle();
                WE.Install.EndCycle  ();
            }

            WE.Install.End(true);
        } catch (Exception e) {
            WE.Install.Crashed(e);
        }
    }

    public static GameObject CreateTrash(Vector3f Pos){
        return new GameObject(); // ау пока-что рендер говна)))))
    }
}
