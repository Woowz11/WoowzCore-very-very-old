package woowzcore;

import woowzcore.scene.level.Level;
import woowzengine.api.Config;
import woowzengine.api.WE;

public class Start {
    public static void main(String[] Args){
        try{
            Version.AddOneToVersion();

            WE.Install.Start(Config.Start()
                    .SetName  ("WoowzCore")
                    .SetID    ("WoowzCore")
                    .SetAuthor("Woowz11"  )
                    .SetDev(Config.Dev()
                            .SetShowAnyway()
                    )
            );

            Level.RegisterLevels();

            WE.Install.CreateWindow(Config.Window()
                    .SetTransparentBuffer(true)
                    .SetTitle(".o0}{=- WoowzCore -=}{0o.")
            );

            Level.GetLevelByID(1).SetThatScene();

            while (WE.Install.DoCycle()){
                WE.Install.StartCycle();
                WE.Install.EndCycle  ();
            }

            WE.Install.End(true);
        } catch (Exception e) {
            WE.Install.Crashed(e);
        }
    }
}
