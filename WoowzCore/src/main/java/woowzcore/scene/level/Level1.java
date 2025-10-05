package woowzcore.scene.level;

import woowzcore.P;
import woowzengine.api.WE;
import woowzengine.api.object.core.math.vector.Vector2i;
import woowzengine.api.object.core.math.vector.Vector3f;
import woowzengine.api.object.world.GameObject;
import woowzengine.api.script.ScriptPhysic3D;
import woowzengine.api.script.ScriptRenderModel;
import woowzengine.api.script.ScriptTransform3D;

import java.util.HashSet;
import java.util.Set;

public class Level1 extends Level {
    public Level1(){ super(
            1,
            "Столбы",
            "Мир полностью состоит из повторяющихся столбов, между которыми очень глубокий обрыв, туда лучше не падать..."); }

    @Override public void OnLoad() {
        P.StartObjects();
    }

    @Override public void OnUpdate() {
        Generation();
    }

    /* ======================================================== */

    private final Set<Vector2i> Generated = new HashSet<>();

    private final int ChunkSize = 50;
    private final int GenerateRadius = 10;

    private void Generation(){
        if(WE.Scene.Camera() == null){ return; }
        Vector3f CameraPosition = WE.Scene.Camera().OwnerGO().Script.Get(ScriptTransform3D.class).WPosition();

        Vector2i CameraChunk = new Vector2i(Math.round(CameraPosition.X / ChunkSize), Math.round(CameraPosition.Z / ChunkSize));

        for(int DX = -GenerateRadius; DX <= GenerateRadius; DX++){
            for(int DZ = -GenerateRadius; DZ <= GenerateRadius; DZ++){
                Vector2i Chunk = new Vector2i(CameraChunk.X + DX, CameraChunk.Y + DZ);
                if(!Generated.contains(Chunk)){
                    GenerateChunk(Chunk);
                    Generated.add(Chunk);
                }
            }
        }
    }

    private void GenerateChunk(Vector2i Position){
        float X = Position.X * ChunkSize;
        float Z = Position.Y * ChunkSize;

        float Size = ChunkSize - (ChunkSize / 3f);

        GameObject Pillar = new GameObject("Столб [" + Position.X + ", " + Position.Y + "]").AddToScene();
        Pillar.Script.Add(new ScriptTransform3D().Pivot(new Vector3f(0,0.5f,0)).Size(Size, 1000, Size).Position(new Vector3f(X, -100, Z)));

        Pillar.Script.Add(new ScriptRenderModel());
        Pillar.Script.Add(new ScriptPhysic3D().Static(true));
    }
}
