package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.i丨丨Ll, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C2087iLl extends i1lL1l {
    @Override // com.google.protobuf.i1lL1l
    public boolean shouldDiscardUnknownFields(lI11lLL li11lll) {
        return false;
    }

    @Override // com.google.protobuf.i1lL1l
    public void addFixed32(C2101Lii c2101Lii, int i, int i2) {
        c2101Lii.storeField(WireFormat.makeTag(i, 5), Integer.valueOf(i2));
    }

    @Override // com.google.protobuf.i1lL1l
    public void addFixed64(C2101Lii c2101Lii, int i, long j) {
        c2101Lii.storeField(WireFormat.makeTag(i, 1), Long.valueOf(j));
    }

    @Override // com.google.protobuf.i1lL1l
    public void addGroup(C2101Lii c2101Lii, int i, C2101Lii c2101Lii2) {
        c2101Lii.storeField(WireFormat.makeTag(i, 3), c2101Lii2);
    }

    @Override // com.google.protobuf.i1lL1l
    public void addLengthDelimited(C2101Lii c2101Lii, int i, ByteString byteString) {
        c2101Lii.storeField(WireFormat.makeTag(i, 2), byteString);
    }

    @Override // com.google.protobuf.i1lL1l
    public void addVarint(C2101Lii c2101Lii, int i, long j) {
        c2101Lii.storeField(WireFormat.makeTag(i, 0), Long.valueOf(j));
    }

    @Override // com.google.protobuf.i1lL1l
    public C2101Lii getBuilderFromMessage(Object obj) {
        C2101Lii fromMessage = getFromMessage(obj);
        if (fromMessage != C2101Lii.getDefaultInstance()) {
            return fromMessage;
        }
        C2101Lii c2101LiiNewInstance = C2101Lii.newInstance();
        setToMessage(obj, c2101LiiNewInstance);
        return c2101LiiNewInstance;
    }

    @Override // com.google.protobuf.i1lL1l
    public C2101Lii getFromMessage(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    @Override // com.google.protobuf.i1lL1l
    public int getSerializedSize(C2101Lii c2101Lii) {
        return c2101Lii.getSerializedSize();
    }

    @Override // com.google.protobuf.i1lL1l
    public int getSerializedSizeAsMessageSet(C2101Lii c2101Lii) {
        return c2101Lii.getSerializedSizeAsMessageSet();
    }

    @Override // com.google.protobuf.i1lL1l
    public C2101Lii merge(C2101Lii c2101Lii, C2101Lii c2101Lii2) {
        return C2101Lii.getDefaultInstance().equals(c2101Lii2) ? c2101Lii : C2101Lii.getDefaultInstance().equals(c2101Lii) ? C2101Lii.mutableCopyOf(c2101Lii, c2101Lii2) : c2101Lii.mergeFrom(c2101Lii2);
    }

    @Override // com.google.protobuf.i1lL1l
    public C2101Lii newBuilder() {
        return C2101Lii.newInstance();
    }

    @Override // com.google.protobuf.i1lL1l
    public void setBuilderToMessage(Object obj, C2101Lii c2101Lii) {
        setToMessage(obj, c2101Lii);
    }

    @Override // com.google.protobuf.i1lL1l
    public void setToMessage(Object obj, C2101Lii c2101Lii) {
        ((GeneratedMessageLite) obj).unknownFields = c2101Lii;
    }

    @Override // com.google.protobuf.i1lL1l
    public C2101Lii toImmutable(C2101Lii c2101Lii) {
        c2101Lii.makeImmutable();
        return c2101Lii;
    }

    @Override // com.google.protobuf.i1lL1l
    public void writeAsMessageSetTo(C2101Lii c2101Lii, Writer writer) throws IOException {
        c2101Lii.writeAsMessageSetTo(writer);
    }

    @Override // com.google.protobuf.i1lL1l
    public void writeTo(C2101Lii c2101Lii, Writer writer) throws IOException {
        c2101Lii.writeTo(writer);
    }

    @Override // com.google.protobuf.i1lL1l
    public void makeImmutable(Object obj) {
        getFromMessage(obj).makeImmutable();
    }
}
