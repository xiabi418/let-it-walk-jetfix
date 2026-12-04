package xiabi.jetfix;

import net.neoforged.fml.common.Mod;

/**
 * Standalone NeoForge 1.21.1 addon for the mod "let_it_walk".
 *
 * <p>It does not touch the original jar: two Mixins intercept the jet
 * foot / jet mount effects and replace them with cheap vanilla torch
 * particles, dropping the Veil deferred point light and the custom
 * translucent flame mesh that tanked the FPS on mobile.</p>
 */
@Mod("jetfix")
public final class JetFixMod {
    public JetFixMod() {
    }
}
