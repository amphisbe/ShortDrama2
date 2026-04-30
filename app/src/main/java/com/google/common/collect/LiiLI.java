package com.google.common.collect;

import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public interface LiiLI {
    Set<Range<Comparable>> asRanges();

    LiiLI complement();

    boolean encloses(Range<Comparable> range);

    boolean isEmpty();

    void removeAll(LiiLI liiLI);
}
