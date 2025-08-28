package woowzcore;

import woowzcore.scene.level.Level;
import woowzengine.api.Config;
import woowzengine.api.WE;

public class Start {
    public static void main(String[] Args){
        try{
            WE.Install.Awake(Config.Awake()
                    .SetName  ("WoowzCore")
                    .SetID    ("WoowzCore")
                    .SetAuthor("Woowz11"  )
                    .SetDev(Config.Dev()
                            .SetShowAnyway()
                    )
            );

            Version.AddOneToVersion();

            WE.Install.Start(Config.Start()
                   .SetVersion(String.valueOf(Version.Version))
            );

            Level.RegisterLevels();

            WE.Install.CreateWindow(Config.Window()
                    .SetTransparentBuffer(true)
                    .SetTitle("-> WoowzCore <-")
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
