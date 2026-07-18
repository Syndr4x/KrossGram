package com.krossgram.settings;

/** Safe, local feature gates for unfinished KrossGram functionality. */
public final class KrossGramFeatureFlags {

    private static final String EXPERIMENTAL_FEATURES = "experimental_features_enabled";

    private KrossGramFeatureFlags() {
    }

    public static boolean experimentalFeaturesEnabled() {
        return KrossGramConfig.getBoolean(EXPERIMENTAL_FEATURES, false);
    }

    public static void setExperimentalFeaturesEnabled(boolean enabled) {
        KrossGramConfig.putBoolean(EXPERIMENTAL_FEATURES, enabled);
    }
}
