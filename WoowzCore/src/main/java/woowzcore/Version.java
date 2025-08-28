package woowzcore;

import woowzengine.api.WE;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Version {
    public static int Version = 3;

    public static void AddOneToVersion(){
        if(!WE.Project.RunningInIDE){ return; }
        
        Path VersionPath = Paths.get("src", "main", "resources", "Version");
        File VersionFile;

        if (!WE.Explorer.File.Has(VersionPath)) {
            WE.Explorer.Folder.CreateFolders(VersionPath.getParent());
            VersionFile = WE.Explorer.File.CreateWithContent(VersionPath, "0");
        }else{
            VersionFile = WE.Explorer.File.FromPath(VersionPath);
        }

        int RealVersion = Integer.parseInt(WE.Explorer.File.ReadFile(VersionFile)) + 1;
        WE.Explorer.File.WriteFile(VersionFile, String.valueOf(RealVersion));
        Version = RealVersion;
    }
}
