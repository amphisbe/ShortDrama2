package com.google.protobuf;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.ILL丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ILLIi {
    public abstract int extensionNumber(Map.Entry<?, ?> entry);

    public abstract Object findExtensionByNumber(I1L11L i1l11l, iil1 iil1Var, int i);

    public abstract iI getExtensions(Object obj);

    public abstract iI getMutableExtensions(Object obj);

    public abstract boolean hasExtensions(iil1 iil1Var);

    public abstract void makeImmutable(Object obj);

    public abstract <UT, UB> UB parseExtension(Object obj, lI11lLL li11lll, Object obj2, I1L11L i1l11l, iI iIVar, UB ub, i1lL1l i1ll1l) throws IOException;

    public abstract void parseLengthPrefixedMessageSetItem(lI11lLL li11lll, Object obj, I1L11L i1l11l, iI iIVar) throws IOException;

    public abstract void parseMessageSetItem(ByteString byteString, Object obj, I1L11L i1l11l, iI iIVar) throws IOException;

    public abstract void serializeExtension(Writer writer, Map.Entry<?, ?> entry) throws IOException;

    public abstract void setExtensions(Object obj, iI iIVar);
}
