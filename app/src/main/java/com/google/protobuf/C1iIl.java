package com.google.protobuf;

import com.google.protobuf.WireFormat;
import com.google.protobuf.iil1;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.丨1丨iIl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C1iIl {
    private static final int KEY_FIELD_NUMBER = 1;
    private static final int VALUE_FIELD_NUMBER = 2;
    private final Object key;
    private final ILil metadata;
    private final Object value;

    private C1iIl(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        this.metadata = new ILil(fieldType, obj, fieldType2, obj2);
        this.key = obj;
        this.value = obj2;
    }

    public Map.Entry<Object, Object> parseEntry(ByteString byteString, I1L11L i1l11l) throws IOException {
        return parseEntry(byteString.newCodedInput(), this.metadata, i1l11l);
    }

    public void serializeTo(CodedOutputStream codedOutputStream, int i, Object obj, Object obj2) throws IOException {
        codedOutputStream.writeTag(i, 2);
        codedOutputStream.writeUInt32NoTag(computeSerializedSize(this.metadata, obj, obj2));
        writeTo(codedOutputStream, this.metadata, obj, obj2);
    }

    /* JADX INFO: renamed from: com.google.protobuf.丨1丨iIl$IL1Iii */
    public static /* synthetic */ class IL1Iii {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.丨1丨iIl$ILil */
    public static class ILil {
        public final Object defaultKey;
        public final Object defaultValue;
        public final WireFormat.FieldType keyType;
        public final WireFormat.FieldType valueType;

        public ILil(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
            this.keyType = fieldType;
            this.defaultKey = obj;
            this.valueType = fieldType2;
            this.defaultValue = obj2;
        }
    }

    public static <K, V> int computeSerializedSize(ILil iLil, K k, V v) {
        return iI.computeElementSize(iLil.keyType, 1, k) + iI.computeElementSize(iLil.valueType, 2, v);
    }

    public static <K, V> C1iIl newDefaultInstance(WireFormat.FieldType fieldType, K k, WireFormat.FieldType fieldType2, V v) {
        return new C1iIl(fieldType, k, fieldType2, v);
    }

    public static <K, V> Map.Entry<K, V> parseEntry(AbstractC2082ILl abstractC2082ILl, ILil iLil, I1L11L i1l11l) throws IOException {
        Object field = iLil.defaultKey;
        Object field2 = iLil.defaultValue;
        while (true) {
            int tag = abstractC2082ILl.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == WireFormat.makeTag(1, iLil.keyType.getWireType())) {
                field = parseField(abstractC2082ILl, i1l11l, iLil.keyType, field);
            } else if (tag == WireFormat.makeTag(2, iLil.valueType.getWireType())) {
                field2 = parseField(abstractC2082ILl, i1l11l, iLil.valueType, field2);
            } else if (!abstractC2082ILl.skipField(tag)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(field, field2);
    }

    public static <T> T parseField(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l, WireFormat.FieldType fieldType, T t) throws IOException {
        int i = IL1Iii.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()];
        if (i == 1) {
            iil1.IL1Iii builder = ((iil1) t).toBuilder();
            abstractC2082ILl.readMessage(builder, i1l11l);
            return (T) builder.buildPartial();
        }
        if (i == 2) {
            return (T) Integer.valueOf(abstractC2082ILl.readEnum());
        }
        if (i != 3) {
            return (T) iI.readPrimitiveField(abstractC2082ILl, fieldType, true);
        }
        throw new RuntimeException("Groups are not allowed in maps.");
    }

    public static <K, V> void writeTo(CodedOutputStream codedOutputStream, ILil iLil, K k, V v) throws IOException {
        iI.writeElement(codedOutputStream, iLil.keyType, 1, k);
        iI.writeElement(codedOutputStream, iLil.valueType, 2, v);
    }

    public Object getKey() {
        return this.key;
    }

    public ILil getMetadata() {
        return this.metadata;
    }

    public Object getValue() {
        return this.value;
    }

    public int computeMessageSize(int i, Object obj, Object obj2) {
        return CodedOutputStream.computeTagSize(i) + CodedOutputStream.computeLengthDelimitedFieldSize(computeSerializedSize(this.metadata, obj, obj2));
    }

    public void parseInto(MapFieldLite<Object, Object> mapFieldLite, AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
        int iPushLimit = abstractC2082ILl.pushLimit(abstractC2082ILl.readRawVarint32());
        ILil iLil = this.metadata;
        Object field = iLil.defaultKey;
        Object field2 = iLil.defaultValue;
        while (true) {
            int tag = abstractC2082ILl.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == WireFormat.makeTag(1, this.metadata.keyType.getWireType())) {
                field = parseField(abstractC2082ILl, i1l11l, this.metadata.keyType, field);
            } else if (tag == WireFormat.makeTag(2, this.metadata.valueType.getWireType())) {
                field2 = parseField(abstractC2082ILl, i1l11l, this.metadata.valueType, field2);
            } else if (!abstractC2082ILl.skipField(tag)) {
                break;
            }
        }
        abstractC2082ILl.checkLastTagWas(0);
        abstractC2082ILl.popLimit(iPushLimit);
        mapFieldLite.put(field, field2);
    }

    private C1iIl(ILil iLil, Object obj, Object obj2) {
        this.metadata = iLil;
        this.key = obj;
        this.value = obj2;
    }
}
