package soys.plugins.jujutsuCraftEx.transport;

import soys.plugins.jujutsuCraftEx.model.JujutsuMapSnapshot;
import soys.plugins.jujutsuCraftEx.model.JujutsuPlayerSnapshot;

public interface SnapshotTransportListener {
    void onPlayerSnapshot(JujutsuPlayerSnapshot snapshot);

    void onMapSnapshot(JujutsuMapSnapshot snapshot);
}
