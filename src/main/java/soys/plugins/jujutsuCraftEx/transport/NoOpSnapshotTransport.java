package soys.plugins.jujutsuCraftEx.transport;

import soys.plugins.jujutsuCraftEx.model.JujutsuMapSnapshot;
import soys.plugins.jujutsuCraftEx.model.JujutsuPlayerSnapshot;

public final class NoOpSnapshotTransport implements SnapshotTransport {
    @Override
    public void start(SnapshotTransportListener listener) {
        // no-op
    }

    @Override
    public void stop() {
        // no-op
    }

    @Override
    public void publishPlayer(JujutsuPlayerSnapshot snapshot) {
        // no-op
    }

    @Override
    public void publishMap(JujutsuMapSnapshot snapshot) {
        // no-op
    }

    @Override
    public String name() {
        return "none";
    }
}
