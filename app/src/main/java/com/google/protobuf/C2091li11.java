package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.iil1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.l丨丨i11, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class C2091li11 extends ILLIi {

    /* JADX INFO: renamed from: com.google.protobuf.l丨丨i11$IL1Iii */
    public static /* synthetic */ class IL1Iii {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.protobuf.ILLIi
    public iI getExtensions(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
    }

    @Override // com.google.protobuf.ILLIi
    public iI getMutableExtensions(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).ensureExtensionsAreMutable();
    }

    @Override // com.google.protobuf.ILLIi
    public boolean hasExtensions(iil1 iil1Var) {
        return iil1Var instanceof GeneratedMessageLite.ExtendableMessage;
    }

    @Override // com.google.protobuf.ILLIi
    public <UT, UB> UB parseExtension(Object obj, lI11lLL li11lll, Object obj2, I1L11L i1l11l, iI iIVar, UB ub, i1lL1l i1ll1l) throws IOException {
        Object objValueOf;
        Object field;
        ArrayList arrayList;
        GeneratedMessageLite.IiL iiL = (GeneratedMessageLite.IiL) obj2;
        int number = iiL.getNumber();
        if (iiL.descriptor.isRepeated() && iiL.descriptor.isPacked()) {
            switch (IL1Iii.$SwitchMap$com$google$protobuf$WireFormat$FieldType[iiL.getLiteType().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    li11lll.readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    li11lll.readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    li11lll.readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    li11lll.readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    li11lll.readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    li11lll.readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    li11lll.readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    li11lll.readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    li11lll.readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    li11lll.readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    li11lll.readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    li11lll.readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    li11lll.readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    li11lll.readEnumList(arrayList);
                    ub = (UB) Ll1.filterUnknownEnumList(obj, number, arrayList, iiL.descriptor.getEnumType(), ub, i1ll1l);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + iiL.descriptor.getLiteType());
            }
            iIVar.setField(iiL.descriptor, arrayList);
            return ub;
        }
        if (iiL.getLiteType() != WireFormat.FieldType.ENUM) {
            switch (IL1Iii.$SwitchMap$com$google$protobuf$WireFormat$FieldType[iiL.getLiteType().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(li11lll.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(li11lll.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(li11lll.readInt64());
                    break;
                case 4:
                    objValueOf = Long.valueOf(li11lll.readUInt64());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(li11lll.readInt32());
                    break;
                case 6:
                    objValueOf = Long.valueOf(li11lll.readFixed64());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(li11lll.readFixed32());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(li11lll.readBool());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(li11lll.readUInt32());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(li11lll.readSFixed32());
                    break;
                case 11:
                    objValueOf = Long.valueOf(li11lll.readSFixed64());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(li11lll.readSInt32());
                    break;
                case 13:
                    objValueOf = Long.valueOf(li11lll.readSInt64());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = li11lll.readBytes();
                    break;
                case 16:
                    objValueOf = li11lll.readString();
                    break;
                case 17:
                    if (!iiL.isRepeated()) {
                        Object field2 = iIVar.getField(iiL.descriptor);
                        if (field2 instanceof GeneratedMessageLite) {
                            LllI11 lllI11SchemaFor = I11IIi.getInstance().schemaFor(field2);
                            if (!((GeneratedMessageLite) field2).isMutable()) {
                                Object objNewInstance = lllI11SchemaFor.newInstance();
                                lllI11SchemaFor.mergeFrom(objNewInstance, field2);
                                iIVar.setField(iiL.descriptor, objNewInstance);
                                field2 = objNewInstance;
                            }
                            li11lll.mergeGroupField(field2, lllI11SchemaFor, i1l11l);
                            return ub;
                        }
                    }
                    objValueOf = li11lll.readGroup(iiL.getMessageDefaultInstance().getClass(), i1l11l);
                    break;
                case 18:
                    if (!iiL.isRepeated()) {
                        Object field3 = iIVar.getField(iiL.descriptor);
                        if (field3 instanceof GeneratedMessageLite) {
                            LllI11 lllI11SchemaFor2 = I11IIi.getInstance().schemaFor(field3);
                            if (!((GeneratedMessageLite) field3).isMutable()) {
                                Object objNewInstance2 = lllI11SchemaFor2.newInstance();
                                lllI11SchemaFor2.mergeFrom(objNewInstance2, field3);
                                iIVar.setField(iiL.descriptor, objNewInstance2);
                                field3 = objNewInstance2;
                            }
                            li11lll.mergeMessageField(field3, lllI11SchemaFor2, i1l11l);
                            return ub;
                        }
                    }
                    objValueOf = li11lll.readMessage(iiL.getMessageDefaultInstance().getClass(), i1l11l);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int int32 = li11lll.readInt32();
            if (iiL.descriptor.getEnumType().findValueByNumber(int32) == null) {
                return (UB) Ll1.storeUnknownEnum(obj, number, int32, ub, i1ll1l);
            }
            objValueOf = Integer.valueOf(int32);
        }
        if (iiL.isRepeated()) {
            iIVar.addRepeatedField(iiL.descriptor, objValueOf);
            return ub;
        }
        int i = IL1Iii.$SwitchMap$com$google$protobuf$WireFormat$FieldType[iiL.getLiteType().ordinal()];
        if ((i == 17 || i == 18) && (field = iIVar.getField(iiL.descriptor)) != null) {
            objValueOf = l1Lll.mergeMessage(field, objValueOf);
        }
        iIVar.setField(iiL.descriptor, objValueOf);
        return ub;
    }

    @Override // com.google.protobuf.ILLIi
    public void parseLengthPrefixedMessageSetItem(lI11lLL li11lll, Object obj, I1L11L i1l11l, iI iIVar) throws IOException {
        GeneratedMessageLite.IiL iiL = (GeneratedMessageLite.IiL) obj;
        iIVar.setField(iiL.descriptor, li11lll.readMessage(iiL.getMessageDefaultInstance().getClass(), i1l11l));
    }

    @Override // com.google.protobuf.ILLIi
    public void parseMessageSetItem(ByteString byteString, Object obj, I1L11L i1l11l, iI iIVar) throws IOException {
        GeneratedMessageLite.IiL iiL = (GeneratedMessageLite.IiL) obj;
        iil1.IL1Iii iL1IiiNewBuilderForType = iiL.getMessageDefaultInstance().newBuilderForType();
        AbstractC2082ILl abstractC2082ILlNewCodedInput = byteString.newCodedInput();
        iL1IiiNewBuilderForType.mergeFrom(abstractC2082ILlNewCodedInput, i1l11l);
        iIVar.setField(iiL.descriptor, iL1IiiNewBuilderForType.buildPartial());
        abstractC2082ILlNewCodedInput.checkLastTagWas(0);
    }

    @Override // com.google.protobuf.ILLIi
    public void setExtensions(Object obj, iI iIVar) {
        ((GeneratedMessageLite.ExtendableMessage) obj).extensions = iIVar;
    }

    @Override // com.google.protobuf.ILLIi
    public int extensionNumber(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.iILLL1) entry.getKey()).getNumber();
    }

    @Override // com.google.protobuf.ILLIi
    public Object findExtensionByNumber(I1L11L i1l11l, iil1 iil1Var, int i) {
        return i1l11l.findLiteExtensionByNumber(iil1Var, i);
    }

    @Override // com.google.protobuf.ILLIi
    public void makeImmutable(Object obj) {
        getExtensions(obj).makeImmutable();
    }

    @Override // com.google.protobuf.ILLIi
    public void serializeExtension(Writer writer, Map.Entry<?, ?> entry) throws IOException {
        GeneratedMessageLite.iILLL1 iilll1 = (GeneratedMessageLite.iILLL1) entry.getKey();
        if (iilll1.isRepeated()) {
            switch (IL1Iii.$SwitchMap$com$google$protobuf$WireFormat$FieldType[iilll1.getLiteType().ordinal()]) {
                case 1:
                    Ll1.writeDoubleList(iilll1.getNumber(), (List) entry.getValue(), writer, iilll1.isPacked());
                    break;
                case 2:
                    Ll1.writeFloatList(iilll1.getNumber(), (List) entry.getValue(), writer, iilll1.isPacked());
                    break;
                case 3:
                    Ll1.writeInt64List(iilll1.getNumber(), (List) entry.getValue(), writer, iilll1.isPacked());
                    break;
                case 4:
                    Ll1.writeUInt64List(iilll1.getNumber(), (List) entry.getValue(), writer, iilll1.isPacked());
                    break;
                case 5:
                    Ll1.writeInt32List(iilll1.getNumber(), (List) entry.getValue(), writer, iilll1.isPacked());
                    break;
                case 6:
                    Ll1.writeFixed64List(iilll1.getNumber(), (List) entry.getValue(), writer, iilll1.isPacked());
                    break;
                case 7:
                    Ll1.writeFixed32List(iilll1.getNumber(), (List) entry.getValue(), writer, iilll1.isPacked());
                    break;
                case 8:
                    Ll1.writeBoolList(iilll1.getNumber(), (List) entry.getValue(), writer, iilll1.isPacked());
                    break;
                case 9:
                    Ll1.writeUInt32List(iilll1.getNumber(), (List) entry.getValue(), writer, iilll1.isPacked());
                    break;
                case 10:
                    Ll1.writeSFixed32List(iilll1.getNumber(), (List) entry.getValue(), writer, iilll1.isPacked());
                    break;
                case 11:
                    Ll1.writeSFixed64List(iilll1.getNumber(), (List) entry.getValue(), writer, iilll1.isPacked());
                    break;
                case 12:
                    Ll1.writeSInt32List(iilll1.getNumber(), (List) entry.getValue(), writer, iilll1.isPacked());
                    break;
                case 13:
                    Ll1.writeSInt64List(iilll1.getNumber(), (List) entry.getValue(), writer, iilll1.isPacked());
                    break;
                case 14:
                    Ll1.writeInt32List(iilll1.getNumber(), (List) entry.getValue(), writer, iilll1.isPacked());
                    break;
                case 15:
                    Ll1.writeBytesList(iilll1.getNumber(), (List) entry.getValue(), writer);
                    break;
                case 16:
                    Ll1.writeStringList(iilll1.getNumber(), (List) entry.getValue(), writer);
                    break;
                case 17:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        Ll1.writeGroupList(iilll1.getNumber(), (List) entry.getValue(), writer, I11IIi.getInstance().schemaFor((Class) list.get(0).getClass()));
                        break;
                    }
                    break;
                case 18:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        Ll1.writeMessageList(iilll1.getNumber(), (List) entry.getValue(), writer, I11IIi.getInstance().schemaFor((Class) list2.get(0).getClass()));
                        break;
                    }
                    break;
            }
        }
        switch (IL1Iii.$SwitchMap$com$google$protobuf$WireFormat$FieldType[iilll1.getLiteType().ordinal()]) {
            case 1:
                writer.writeDouble(iilll1.getNumber(), ((Double) entry.getValue()).doubleValue());
                break;
            case 2:
                writer.writeFloat(iilll1.getNumber(), ((Float) entry.getValue()).floatValue());
                break;
            case 3:
                writer.writeInt64(iilll1.getNumber(), ((Long) entry.getValue()).longValue());
                break;
            case 4:
                writer.writeUInt64(iilll1.getNumber(), ((Long) entry.getValue()).longValue());
                break;
            case 5:
                writer.writeInt32(iilll1.getNumber(), ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                writer.writeFixed64(iilll1.getNumber(), ((Long) entry.getValue()).longValue());
                break;
            case 7:
                writer.writeFixed32(iilll1.getNumber(), ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                writer.writeBool(iilll1.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                writer.writeUInt32(iilll1.getNumber(), ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                writer.writeSFixed32(iilll1.getNumber(), ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                writer.writeSFixed64(iilll1.getNumber(), ((Long) entry.getValue()).longValue());
                break;
            case 12:
                writer.writeSInt32(iilll1.getNumber(), ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                writer.writeSInt64(iilll1.getNumber(), ((Long) entry.getValue()).longValue());
                break;
            case 14:
                writer.writeInt32(iilll1.getNumber(), ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                writer.writeBytes(iilll1.getNumber(), (ByteString) entry.getValue());
                break;
            case 16:
                writer.writeString(iilll1.getNumber(), (String) entry.getValue());
                break;
            case 17:
                writer.writeGroup(iilll1.getNumber(), entry.getValue(), I11IIi.getInstance().schemaFor((Class) entry.getValue().getClass()));
                break;
            case 18:
                writer.writeMessage(iilll1.getNumber(), entry.getValue(), I11IIi.getInstance().schemaFor((Class) entry.getValue().getClass()));
                break;
        }
    }
}
