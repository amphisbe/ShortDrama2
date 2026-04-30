package com.google.firebase.components;

import I1LilL.I1I;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class DependencyCycleException extends DependencyException {
    private final List<I1I> componentsInCycle;

    public DependencyCycleException(List<I1I> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.componentsInCycle = list;
    }

    public List<I1I> getComponentsInCycle() {
        return this.componentsInCycle;
    }
}
