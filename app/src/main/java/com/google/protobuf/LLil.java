package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.LLi丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class LLil implements li {
    private final int[] checkInitialized;
    private final iil1 defaultInstance;
    private final i1[] fields;
    private final boolean messageSetWireFormat;
    private final ProtoSyntax syntax;

    /* JADX INFO: renamed from: com.google.protobuf.LLi丨l$IL1Iii */
    public static final class IL1Iii {
        private int[] checkInitialized;
        private Object defaultInstance;
        private final List<i1> fields;
        private boolean messageSetWireFormat;
        private ProtoSyntax syntax;
        private boolean wasBuilt;

        public IL1Iii() {
            this.checkInitialized = null;
            this.fields = new ArrayList();
        }

        public LLil build() {
            if (this.wasBuilt) {
                throw new IllegalStateException("Builder can only build once");
            }
            if (this.syntax == null) {
                throw new IllegalStateException("Must specify a proto syntax");
            }
            this.wasBuilt = true;
            Collections.sort(this.fields);
            return new LLil(this.syntax, this.messageSetWireFormat, this.checkInitialized, (i1[]) this.fields.toArray(new i1[0]), this.defaultInstance);
        }

        public void withCheckInitialized(int[] iArr) {
            this.checkInitialized = iArr;
        }

        public void withDefaultInstance(Object obj) {
            this.defaultInstance = obj;
        }

        public void withField(i1 i1Var) {
            if (this.wasBuilt) {
                throw new IllegalStateException("Builder can only build once");
            }
            this.fields.add(i1Var);
        }

        public void withMessageSetWireFormat(boolean z) {
            this.messageSetWireFormat = z;
        }

        public void withSyntax(ProtoSyntax protoSyntax) {
            this.syntax = (ProtoSyntax) l1Lll.checkNotNull(protoSyntax, "syntax");
        }

        public IL1Iii(int i) {
            this.checkInitialized = null;
            this.fields = new ArrayList(i);
        }
    }

    public static IL1Iii newBuilder() {
        return new IL1Iii();
    }

    public static IL1Iii newBuilder(int i) {
        return new IL1Iii(i);
    }

    public int[] getCheckInitialized() {
        return this.checkInitialized;
    }

    @Override // com.google.protobuf.li
    public iil1 getDefaultInstance() {
        return this.defaultInstance;
    }

    public i1[] getFields() {
        return this.fields;
    }

    @Override // com.google.protobuf.li
    public ProtoSyntax getSyntax() {
        return this.syntax;
    }

    @Override // com.google.protobuf.li
    public boolean isMessageSetWireFormat() {
        return this.messageSetWireFormat;
    }

    public LLil(ProtoSyntax protoSyntax, boolean z, int[] iArr, i1[] i1VarArr, Object obj) {
        this.syntax = protoSyntax;
        this.messageSetWireFormat = z;
        this.checkInitialized = iArr;
        this.fields = i1VarArr;
        this.defaultInstance = (iil1) l1Lll.checkNotNull(obj, "defaultInstance");
    }
}
