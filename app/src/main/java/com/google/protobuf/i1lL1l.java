package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.i丨1lL1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class i1lL1l {
    static final int DEFAULT_RECURSION_LIMIT = 100;
    private static volatile int recursionLimit = 100;

    public abstract void addFixed32(Object obj, int i, int i2);

    public abstract void addFixed64(Object obj, int i, long j);

    public abstract void addGroup(Object obj, int i, Object obj2);

    public abstract void addLengthDelimited(Object obj, int i, ByteString byteString);

    public abstract void addVarint(Object obj, int i, long j);

    public abstract Object getBuilderFromMessage(Object obj);

    public abstract Object getFromMessage(Object obj);

    public abstract int getSerializedSize(Object obj);

    public abstract int getSerializedSizeAsMessageSet(Object obj);

    public abstract void makeImmutable(Object obj);

    public abstract Object merge(Object obj, Object obj2);

    public abstract Object newBuilder();

    public abstract void setBuilderToMessage(Object obj, Object obj2);

    public abstract void setToMessage(Object obj, Object obj2);

    public abstract boolean shouldDiscardUnknownFields(lI11lLL li11lll);

    public abstract Object toImmutable(Object obj);

    public abstract void writeAsMessageSetTo(Object obj, Writer writer) throws IOException;

    public abstract void writeTo(Object obj, Writer writer) throws IOException;

    public void setRecursionLimit(int i) {
        recursionLimit = i;
    }

    private final void mergeFrom(Object obj, lI11lLL li11lll, int i) throws IOException {
        while (li11lll.getFieldNumber() != Integer.MAX_VALUE && mergeOneFieldFrom(obj, li11lll, i)) {
        }
    }

    public final boolean mergeOneFieldFrom(Object obj, lI11lLL li11lll, int i) throws IOException {
        int tag = li11lll.getTag();
        int tagFieldNumber = WireFormat.getTagFieldNumber(tag);
        int tagWireType = WireFormat.getTagWireType(tag);
        if (tagWireType != 0) {
            if (tagWireType != 1) {
                if (tagWireType != 2) {
                    if (tagWireType != 3) {
                        if (tagWireType != 4) {
                            if (tagWireType == 5) {
                                addFixed32(obj, tagFieldNumber, li11lll.readFixed32());
                                return true;
                            }
                            throw InvalidProtocolBufferException.invalidWireType();
                        }
                        return false;
                    }
                    Object objNewBuilder = newBuilder();
                    int iMakeTag = WireFormat.makeTag(tagFieldNumber, 4);
                    int i2 = i + 1;
                    if (i2 < recursionLimit) {
                        mergeFrom(objNewBuilder, li11lll, i2);
                        if (iMakeTag == li11lll.getTag()) {
                            addGroup(obj, tagFieldNumber, toImmutable(objNewBuilder));
                            return true;
                        }
                        throw InvalidProtocolBufferException.invalidEndTag();
                    }
                    throw InvalidProtocolBufferException.recursionLimitExceeded();
                }
                addLengthDelimited(obj, tagFieldNumber, li11lll.readBytes());
                return true;
            }
            addFixed64(obj, tagFieldNumber, li11lll.readFixed64());
            return true;
        }
        addVarint(obj, tagFieldNumber, li11lll.readInt64());
        return true;
    }
}
