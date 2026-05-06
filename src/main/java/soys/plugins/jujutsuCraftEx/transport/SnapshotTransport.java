package soys.plugins.jujutsuCraftEx.transport;

import soys.plugins.jujutsuCraftEx.model.JujutsuMapSnapshot;
import soys.plugins.jujutsuCraftEx.model.JujutsuPlayerSnapshot;

public interface SnapshotTransport {
    void start(SnapshotTransportListener listener) throws Exception;

    void stop();

    void publishPlayer(JujutsuPlayerSnapshot snapshot) throws Exception;

    void publishMap(JujutsuMapSnapshot snapshot) throws Exception;

    String name();
}
