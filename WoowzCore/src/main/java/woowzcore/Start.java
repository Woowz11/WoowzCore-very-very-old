package woowzcore;

import woowzcore.scene.level.Level;
import woowzengine.api.Config;
import woowzengine.api.Enum;
import woowzengine.api.WE;

public class Start {
    public static void main(String[] Args){
        try{
            WE.Install.Awake(Config.Awake()
                    .Name  ("WoowzCore")
                    .ID    ("WoowzCore")
                    .Author("Woowz11"  )
                    .Dev(Config.Dev().ShowDevWindow(Enum.ShowDevWindow.ALWAYS))
            );

            Version.AddOneToVersion();

            WE.Install.Start(Config.Start().Version(String.valueOf(Version.Version)));

            Level.RegisterLevels();

            WE.Install.CreateWindow(Config.Window()
                    .TransparentBuffer(true)
                    .Title(Title())
            );

            Level.LevelByID(1).SetThatScene();

            while (WE.Install.DoCycle()){
                WE.Install.StartCycle();

                WE.Window.SetTitle(Title());

                WE.Install.EndCycle  ();
            }

            WE.Install.End(true);
        } catch (Exception e) {
            WE.Install.Crashed(e);
        }
    }

    public static String Title(){
        String Result = "༺\uD835\uDD82\uD835\uDD94\uD835\uDD94\uD835\uDD9C\uD835\uDD9F\uD835\uDD6E\uD835\uDD94\uD835\uDD97\uD835\uDD8A༻";

        if(WE.Scene.Get() != null){
            Result += " " + WE.Scene.Get().Name;
        }

        Result += " (" + WE.Stats.GetFPS() + ")";

        Result += " {" + Version.Version + "}";

        return Result;
    }
}
