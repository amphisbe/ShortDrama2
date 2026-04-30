package com.google.protobuf;

import com.google.protobuf.LiL1;
import com.google.protobuf.WireFormat;
import com.google.protobuf.iI;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.iI1L1丨Ll, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class iI1L1Ll implements LllI11 {
    private final iil1 defaultInstance;
    private final ILLIi extensionSchema;
    private final boolean hasExtensions;
    private final i1lL1l unknownFieldSchema;

    @Override // com.google.protobuf.LllI11
    public void mergeFrom(Object obj, Object obj2) {
        Ll1.mergeUnknownFields(this.unknownFieldSchema, obj, obj2);
        if (this.hasExtensions) {
            Ll1.mergeExtensions(this.extensionSchema, obj, obj2);
        }
    }

    public static <T> iI1L1Ll newSchema(i1lL1l i1ll1l, ILLIi iLLIi, iil1 iil1Var) {
        return new iI1L1Ll(i1ll1l, iLLIi, iil1Var);
    }

    @Override // com.google.protobuf.LllI11
    public boolean equals(Object obj, Object obj2) {
        if (!this.unknownFieldSchema.getFromMessage(obj).equals(this.unknownFieldSchema.getFromMessage(obj2))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(obj).equals(this.extensionSchema.getExtensions(obj2));
        }
        return true;
    }

    @Override // com.google.protobuf.LllI11
    public int getSerializedSize(Object obj) {
        int unknownFieldsSerializedSize = getUnknownFieldsSerializedSize(this.unknownFieldSchema, obj);
        return this.hasExtensions ? unknownFieldsSerializedSize + this.extensionSchema.getExtensions(obj).getMessageSetSerializedSize() : unknownFieldsSerializedSize;
    }

    @Override // com.google.protobuf.LllI11
    public int hashCode(Object obj) {
        int iHashCode = this.unknownFieldSchema.getFromMessage(obj).hashCode();
        return this.hasExtensions ? (iHashCode * 53) + this.extensionSchema.getExtensions(obj).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.LllI11
    public final boolean isInitialized(Object obj) {
        return this.extensionSchema.getExtensions(obj).isInitialized();
    }

    @Override // com.google.protobuf.LllI11
    public void makeImmutable(Object obj) {
        this.unknownFieldSchema.makeImmutable(obj);
        this.extensionSchema.makeImmutable(obj);
    }

    @Override // com.google.protobuf.LllI11
    public Object newInstance() {
        iil1 iil1Var = this.defaultInstance;
        return iil1Var instanceof GeneratedMessageLite ? ((GeneratedMessageLite) iil1Var).newMutableInstance() : iil1Var.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.LllI11
    public void writeTo(Object obj, Writer writer) throws IOException {
        for (Map.Entry<iI.I1I, Object> entry : this.extensionSchema.getExtensions(obj)) {
            iI.I1I key = entry.getKey();
            if (key.getLiteJavaType() != WireFormat.JavaType.MESSAGE || key.isRepeated() || key.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof LiL1.ILil) {
                writer.writeMessageSetItem(key.getNumber(), ((LiL1.ILil) entry).getField().toByteString());
            } else {
                writer.writeMessageSetItem(key.getNumber(), entry.getValue());
            }
        }
        writeUnknownFieldsHelper(this.unknownFieldSchema, obj, writer);
    }

    private iI1L1Ll(i1lL1l i1ll1l, ILLIi iLLIi, iil1 iil1Var) {
        this.unknownFieldSchema = i1ll1l;
        this.hasExtensions = iLLIi.hasExtensions(iil1Var);
        this.extensionSchema = iLLIi;
        this.defaultInstance = iil1Var;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(i1lL1l i1ll1l, Object obj) {
        return i1ll1l.getSerializedSizeAsMessageSet(i1ll1l.getFromMessage(obj));
    }

    private <UT, UB, ET extends iI.I1I> void mergeFromHelper(i1lL1l i1ll1l, ILLIi iLLIi, Object obj, lI11lLL li11lll, I1L11L i1l11l) throws Throwable {
        i1lL1l i1ll1l2;
        ILLIi iLLIi2;
        lI11lLL li11lll2;
        I1L11L i1l11l2;
        Object builderFromMessage = i1ll1l.getBuilderFromMessage(obj);
        iI mutableExtensions = iLLIi.getMutableExtensions(obj);
        while (li11lll.getFieldNumber() != Integer.MAX_VALUE) {
            try {
                i1ll1l2 = i1ll1l;
                iLLIi2 = iLLIi;
                li11lll2 = li11lll;
                i1l11l2 = i1l11l;
            } catch (Throwable th) {
                th = th;
                i1ll1l2 = i1ll1l;
            }
            try {
                if (parseMessageSetItemOrUnknownField(li11lll2, i1l11l2, iLLIi2, mutableExtensions, i1ll1l2, builderFromMessage)) {
                    li11lll = li11lll2;
                    i1l11l = i1l11l2;
                    iLLIi = iLLIi2;
                    i1ll1l = i1ll1l2;
                } else {
                    i1ll1l2.setBuilderToMessage(obj, builderFromMessage);
                    return;
                }
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                i1ll1l2.setBuilderToMessage(obj, builderFromMessage);
                throw th3;
            }
        }
        i1ll1l.setBuilderToMessage(obj, builderFromMessage);
    }

    private <UT, UB, ET extends iI.I1I> boolean parseMessageSetItemOrUnknownField(lI11lLL li11lll, I1L11L i1l11l, ILLIi iLLIi, iI iIVar, i1lL1l i1ll1l, UB ub) throws IOException {
        int tag = li11lll.getTag();
        int uInt32 = 0;
        if (tag != WireFormat.MESSAGE_SET_ITEM_TAG) {
            if (WireFormat.getTagWireType(tag) == 2) {
                Object objFindExtensionByNumber = iLLIi.findExtensionByNumber(i1l11l, this.defaultInstance, WireFormat.getTagFieldNumber(tag));
                if (objFindExtensionByNumber != null) {
                    iLLIi.parseLengthPrefixedMessageSetItem(li11lll, objFindExtensionByNumber, i1l11l, iIVar);
                    return true;
                }
                return i1ll1l.mergeOneFieldFrom(ub, li11lll, 0);
            }
            return li11lll.skipField();
        }
        Object objFindExtensionByNumber2 = null;
        ByteString bytes = null;
        while (li11lll.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = li11lll.getTag();
            if (tag2 == WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
                uInt32 = li11lll.readUInt32();
                objFindExtensionByNumber2 = iLLIi.findExtensionByNumber(i1l11l, this.defaultInstance, uInt32);
            } else if (tag2 == WireFormat.MESSAGE_SET_MESSAGE_TAG) {
                if (objFindExtensionByNumber2 != null) {
                    iLLIi.parseLengthPrefixedMessageSetItem(li11lll, objFindExtensionByNumber2, i1l11l, iIVar);
                } else {
                    bytes = li11lll.readBytes();
                }
            } else if (!li11lll.skipField()) {
                break;
            }
        }
        if (li11lll.getTag() == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
            if (bytes != null) {
                if (objFindExtensionByNumber2 != null) {
                    iLLIi.parseMessageSetItem(bytes, objFindExtensionByNumber2, i1l11l, iIVar);
                } else {
                    i1ll1l.addLengthDelimited(ub, uInt32, bytes);
                }
            }
            return true;
        }
        throw InvalidProtocolBufferException.invalidEndTag();
    }

    private <UT, UB> void writeUnknownFieldsHelper(i1lL1l i1ll1l, Object obj, Writer writer) throws IOException {
        i1ll1l.writeAsMessageSetTo(i1ll1l.getFromMessage(obj), writer);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cf A[EDGE_INSN: B:62:0x00cf->B:34:0x00cf BREAK  A[LOOP:1: B:17:0x006f->B:65:0x006f], SYNTHETIC] */
    @Override // com.google.protobuf.LllI11
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mergeFrom(java.lang.Object r11, byte[] r12, int r13, int r14, com.google.protobuf.IiL.ILil r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.iI1L1Ll.mergeFrom(java.lang.Object, byte[], int, int, com.google.protobuf.I丨iL$ILil):void");
    }

    @Override // com.google.protobuf.LllI11
    public void mergeFrom(Object obj, lI11lLL li11lll, I1L11L i1l11l) throws Throwable {
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, obj, li11lll, i1l11l);
    }
}
