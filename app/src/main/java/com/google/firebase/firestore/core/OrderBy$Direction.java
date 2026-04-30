package com.google.firebase.firestore.core;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public enum OrderBy$Direction {
    ASCENDING(1),
    DESCENDING(-1);

    private final int comparisonModifier;

    public int getComparisonModifier() {
        return this.comparisonModifier;
    }

    OrderBy$Direction(int i) {
        this.comparisonModifier = i;
    }
}
