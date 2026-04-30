package org.greenrobot.eclipse.jdt.core;

import java.util.EventObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class BufferChangedEvent extends EventObject {
    private static final long serialVersionUID = 655379473891745999L;
    private int length;
    private int offset;
    private String text;

    public IiL getBuffer() {
        return (IiL) ((EventObject) this).source;
    }

    public int getLength() {
        return this.length;
    }

    public int getOffset() {
        return this.offset;
    }

    public String getText() {
        return this.text;
    }

    public BufferChangedEvent(IiL iiL, int i, int i2, String str) {
        super(iiL);
        this.offset = i;
        this.length = i2;
        this.text = str;
    }
}
