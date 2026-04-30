package com.google.firebase.firestore.core;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public enum CompositeFilter$Operator {
    AND("and"),
    OR("or");

    private final String text;

    @Override // java.lang.Enum
    public String toString() {
        return this.text;
    }

    CompositeFilter$Operator(String str) {
        this.text = str;
    }
}
