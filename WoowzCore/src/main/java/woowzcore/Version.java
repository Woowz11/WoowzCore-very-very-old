package woowzcore;

import woowzengine.api.WE;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Version {
    public static void AddOneToVersion(){
        Path VersionPath = Paths.get("src", "main", "resources", "Version");
        File VersionFile;

        if (!WE.Explorer.File.Has(VersionPath)) {
            WE.Explorer.Folder.CreateFolders(VersionPath.getParent());
            VersionFile = WE.Explorer.File.CreateWithContent(VersionPath, "0");
        }else{
            VersionFile = WE.Explorer.File.FromPath(VersionPath);
        }

        WE.Explorer.File.WriteFile(VersionFile, String.valueOf(Integer.parseInt(WE.Explorer.File.ReadFile(VersionFile)) + 1));
    }
}
