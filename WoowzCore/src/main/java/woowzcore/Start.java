package woowzcore;

import woowzengine.api.Config;
import woowzengine.api.WE;

public class Start {
    public static void main(String[] Args){
        try{
            WE.Install.Start(Config.Start()
                    .SetName  ("WoowzCore")
                    .SetID    ("WoowzCore")
                    .SetAuthor("Woowz11"  )
            );
            WE.Install.CreateWindow(Config.CreateWindow()
                    .SetTransparentBuffer(true)
                    .SetTitle("WoowzCore")
            );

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
