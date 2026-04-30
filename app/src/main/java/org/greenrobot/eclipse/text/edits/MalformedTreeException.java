package org.greenrobot.eclipse.text.edits;

import p233L1.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class MalformedTreeException extends RuntimeException {
    private static final long serialVersionUID = 1;
    private lLi1LL fChild;
    private lLi1LL fParent;

    public lLi1LL getChild() {
        return this.fChild;
    }

    public lLi1LL getParent() {
        return this.fParent;
    }

    public void setParent(lLi1LL lli1ll) {
        this.fParent = lli1ll;
    }

    public MalformedTreeException(lLi1LL lli1ll, lLi1LL lli1ll2, String str) {
        super(str);
        this.fParent = lli1ll;
        this.fChild = lli1ll2;
    }
}
