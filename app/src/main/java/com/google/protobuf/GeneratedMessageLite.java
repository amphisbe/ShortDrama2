package com.google.protobuf;

import com.google.protobuf.IL1Iii;
import com.google.protobuf.IiL;
import com.google.protobuf.WireFormat;
import com.google.protobuf.iI;
import com.google.protobuf.iil1;
import com.google.protobuf.l1Lll;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class GeneratedMessageLite extends com.google.protobuf.IL1Iii {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, GeneratedMessageLite> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected C2101Lii unknownFields = C2101Lii.getDefaultInstance();

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends IL> extends GeneratedMessageLite implements lLi1LL {
        protected iI extensions = iI.emptySet();

        public class IL1Iii {
            private final Iterator<Map.Entry<iILLL1, Object>> iter;
            private final boolean messageSetWireFormat;
            private Map.Entry<iILLL1, Object> next;

            public /* synthetic */ IL1Iii(ExtendableMessage extendableMessage, boolean z, IL1Iii iL1Iii) {
                this(z);
            }

            private IL1Iii(boolean z) {
                Iterator it = ExtendableMessage.this.extensions.iterator();
                this.iter = it;
                if (it.hasNext()) {
                    this.next = (Map.Entry) it.next();
                }
                this.messageSetWireFormat = z;
            }

            public void writeUntil(int i, CodedOutputStream codedOutputStream) throws IOException {
                while (true) {
                    Map.Entry<iILLL1, Object> entry = this.next;
                    if (entry == null || entry.getKey().getNumber() >= i) {
                        return;
                    }
                    iILLL1 key = this.next.getKey();
                    if (this.messageSetWireFormat && key.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !key.isRepeated()) {
                        codedOutputStream.writeMessageSetExtension(key.getNumber(), (iil1) this.next.getValue());
                    } else {
                        iI.writeField(key, this.next.getValue(), codedOutputStream);
                    }
                    if (this.iter.hasNext()) {
                        this.next = this.iter.next();
                    } else {
                        this.next = null;
                    }
                }
            }
        }

        private void eagerlyMergeMessageSetExtension(AbstractC2082ILl abstractC2082ILl, IiL iiL, I1L11L i1l11l, int i) throws IOException {
            parseExtension(abstractC2082ILl, i1l11l, iiL, WireFormat.makeTag(i, 2), i);
        }

        private <MessageType extends iil1> void mergeMessageSetExtensionFromCodedStream(MessageType messagetype, AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            int uInt32 = 0;
            ByteString bytes = null;
            IiL iiLFindLiteExtensionByNumber = null;
            while (true) {
                int tag = abstractC2082ILl.readTag();
                if (tag == 0) {
                    break;
                }
                if (tag == WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
                    uInt32 = abstractC2082ILl.readUInt32();
                    if (uInt32 != 0) {
                        iiLFindLiteExtensionByNumber = i1l11l.findLiteExtensionByNumber(messagetype, uInt32);
                    }
                } else if (tag == WireFormat.MESSAGE_SET_MESSAGE_TAG) {
                    if (uInt32 == 0 || iiLFindLiteExtensionByNumber == null) {
                        bytes = abstractC2082ILl.readBytes();
                    } else {
                        eagerlyMergeMessageSetExtension(abstractC2082ILl, iiLFindLiteExtensionByNumber, i1l11l, uInt32);
                        bytes = null;
                    }
                } else if (!abstractC2082ILl.skipField(tag)) {
                    break;
                }
            }
            abstractC2082ILl.checkLastTagWas(WireFormat.MESSAGE_SET_ITEM_END_TAG);
            if (bytes == null || uInt32 == 0) {
                return;
            }
            if (iiLFindLiteExtensionByNumber != null) {
                mergeMessageSetExtensionFromBytes(bytes, i1l11l, iiLFindLiteExtensionByNumber);
            } else {
                mergeLengthDelimitedField(uInt32, bytes);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
        public final <Type> Type getExtension(LLL lll2) {
            IiL iiLCheckIsLite = GeneratedMessageLite.checkIsLite(lll2);
            verifyExtensionContainingType(iiLCheckIsLite);
            Object field = this.extensions.getField(iiLCheckIsLite.descriptor);
            return field == null ? (Type) iiLCheckIsLite.defaultValue : (Type) iiLCheckIsLite.fromFieldSetType(field);
        }

        private void mergeMessageSetExtensionFromBytes(ByteString byteString, I1L11L i1l11l, IiL iiL) throws IOException {
            iil1 iil1Var = (iil1) this.extensions.getField(iiL.descriptor);
            iil1.IL1Iii builder = iil1Var != null ? iil1Var.toBuilder() : null;
            if (builder == null) {
                builder = iiL.getMessageDefaultInstance().newBuilderForType();
            }
            builder.mergeFrom(byteString, i1l11l);
            ensureExtensionsAreMutable().setField(iiL.descriptor, iiL.singularToFieldSetType(builder.build()));
        }

        public iI ensureExtensionsAreMutable() {
            if (this.extensions.isImmutable()) {
                this.extensions = this.extensions.m6974clone();
            }
            return this.extensions;
        }

        public boolean extensionsAreInitialized() {
            return this.extensions.isInitialized();
        }

        public int extensionsSerializedSize() {
            return this.extensions.getSerializedSize();
        }

        public int extensionsSerializedSizeAsMessageSet() {
            return this.extensions.getMessageSetSerializedSize();
        }

        public final void mergeExtensionFields(MessageType messagetype) {
            if (this.extensions.isImmutable()) {
                this.extensions = this.extensions.m6974clone();
            }
            this.extensions.mergeFrom(messagetype.extensions);
        }

        public ExtendableMessage<MessageType, BuilderType>.IL1Iii newExtensionWriter() {
            return new IL1Iii(this, false, null);
        }

        public ExtendableMessage<MessageType, BuilderType>.IL1Iii newMessageSetExtensionWriter() {
            return new IL1Iii(this, true, null);
        }

        public <MessageType extends iil1> boolean parseUnknownFieldAsMessageSet(MessageType messagetype, AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l, int i) throws IOException {
            if (i != WireFormat.MESSAGE_SET_ITEM_TAG) {
                return WireFormat.getTagWireType(i) == 2 ? parseUnknownField(messagetype, abstractC2082ILl, i1l11l, i) : abstractC2082ILl.skipField(i);
            }
            mergeMessageSetExtensionFromCodedStream(messagetype, abstractC2082ILl, i1l11l);
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:4:0x0008  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private boolean parseExtension(com.google.protobuf.AbstractC2082ILl r6, com.google.protobuf.I1L11L r7, com.google.protobuf.GeneratedMessageLite.IiL r8, int r9, int r10) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 293
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.GeneratedMessageLite.ExtendableMessage.parseExtension(com.google.protobuf.IL丨丨l, com.google.protobuf.I1L丨11L, com.google.protobuf.GeneratedMessageLite$I丨iL, int, int):boolean");
        }

        private void verifyExtensionContainingType(IiL iiL) {
            if (iiL.getContainingTypeDefaultInstance() == getDefaultInstanceForType()) {
            } else {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.IL1Iii, com.google.protobuf.iil1, com.google.protobuf.iIlL1
        public /* bridge */ /* synthetic */ iil1 getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
        public final <Type> int getExtensionCount(LLL lll2) {
            IiL iiLCheckIsLite = GeneratedMessageLite.checkIsLite(lll2);
            verifyExtensionContainingType(iiLCheckIsLite);
            return this.extensions.getRepeatedFieldCount(iiLCheckIsLite.descriptor);
        }

        @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
        public final <Type> boolean hasExtension(LLL lll2) {
            IiL iiLCheckIsLite = GeneratedMessageLite.checkIsLite(lll2);
            verifyExtensionContainingType(iiLCheckIsLite);
            return this.extensions.hasField(iiLCheckIsLite.descriptor);
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.IL1Iii, com.google.protobuf.iil1
        public /* bridge */ /* synthetic */ iil1.IL1Iii newBuilderForType() {
            return super.newBuilderForType();
        }

        public <MessageType extends iil1> boolean parseUnknownField(MessageType messagetype, AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l, int i) throws IOException {
            int tagFieldNumber = WireFormat.getTagFieldNumber(i);
            return parseExtension(abstractC2082ILl, i1l11l, i1l11l.findLiteExtensionByNumber(messagetype, tagFieldNumber), i, tagFieldNumber);
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.IL1Iii, com.google.protobuf.iil1
        public /* bridge */ /* synthetic */ iil1.IL1Iii toBuilder() {
            return super.toBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
        public final <Type> Type getExtension(LLL lll2, int i) {
            IiL iiLCheckIsLite = GeneratedMessageLite.checkIsLite(lll2);
            verifyExtensionContainingType(iiLCheckIsLite);
            return (Type) iiLCheckIsLite.singularFromFieldSetType(this.extensions.getRepeatedField(iiLCheckIsLite.descriptor, i));
        }
    }

    public static abstract class ILil extends IL1Iii.AbstractC0476IL1Iii {
        private final GeneratedMessageLite defaultInstance;
        protected GeneratedMessageLite instance;

        private GeneratedMessageLite newMutableInstance() {
            return this.defaultInstance.newMutableInstance();
        }

        @Override // com.google.protobuf.IL1Iii.AbstractC0476IL1Iii, com.google.protobuf.iil1.IL1Iii
        public final GeneratedMessageLite build() {
            GeneratedMessageLite generatedMessageLiteBuildPartial = buildPartial();
            if (generatedMessageLiteBuildPartial.isInitialized()) {
                return generatedMessageLiteBuildPartial;
            }
            throw IL1Iii.AbstractC0476IL1Iii.newUninitializedMessageException(generatedMessageLiteBuildPartial);
        }

        @Override // com.google.protobuf.IL1Iii.AbstractC0476IL1Iii, com.google.protobuf.iil1.IL1Iii
        public GeneratedMessageLite buildPartial() {
            if (!this.instance.isMutable()) {
                return this.instance;
            }
            this.instance.makeImmutable();
            return this.instance;
        }

        @Override // com.google.protobuf.IL1Iii.AbstractC0476IL1Iii, com.google.protobuf.iil1.IL1Iii
        public final ILil clear() {
            if (this.defaultInstance.isMutable()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.instance = newMutableInstance();
            return this;
        }

        public final void copyOnWrite() {
            if (this.instance.isMutable()) {
                return;
            }
            copyOnWriteInternal();
        }

        @Override // com.google.protobuf.IL1Iii.AbstractC0476IL1Iii, com.google.protobuf.iil1.IL1Iii, com.google.protobuf.iIlL1
        public GeneratedMessageLite getDefaultInstanceForType() {
            return this.defaultInstance;
        }

        @Override // com.google.protobuf.IL1Iii.AbstractC0476IL1Iii
        public ILil internalMergeFrom(GeneratedMessageLite generatedMessageLite) {
            return mergeFrom(generatedMessageLite);
        }

        @Override // com.google.protobuf.IL1Iii.AbstractC0476IL1Iii, com.google.protobuf.iil1.IL1Iii, com.google.protobuf.iIlL1
        public final boolean isInitialized() {
            return GeneratedMessageLite.isInitialized(this.instance, false);
        }

        public ILil(GeneratedMessageLite generatedMessageLite) {
            this.defaultInstance = generatedMessageLite;
            if (!generatedMessageLite.isMutable()) {
                this.instance = newMutableInstance();
                return;
            }
            throw new IllegalArgumentException("Default instance must be immutable.");
        }

        private static <MessageType> void mergeFromInstance(MessageType messagetype, MessageType messagetype2) {
            I11IIi.getInstance().schemaFor(messagetype).mergeFrom(messagetype, messagetype2);
        }

        public void copyOnWriteInternal() {
            GeneratedMessageLite generatedMessageLiteNewMutableInstance = newMutableInstance();
            mergeFromInstance(generatedMessageLiteNewMutableInstance, this.instance);
            this.instance = generatedMessageLiteNewMutableInstance;
        }

        @Override // com.google.protobuf.IL1Iii.AbstractC0476IL1Iii
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public ILil mo6973clone() {
            ILil iLilNewBuilderForType = getDefaultInstanceForType().newBuilderForType();
            iLilNewBuilderForType.instance = buildPartial();
            return iLilNewBuilderForType;
        }

        public ILil mergeFrom(GeneratedMessageLite generatedMessageLite) {
            if (getDefaultInstanceForType().equals(generatedMessageLite)) {
                return this;
            }
            copyOnWrite();
            mergeFromInstance(this.instance, generatedMessageLite);
            return this;
        }

        @Override // com.google.protobuf.IL1Iii.AbstractC0476IL1Iii, com.google.protobuf.iil1.IL1Iii
        public ILil mergeFrom(byte[] bArr, int i, int i2, I1L11L i1l11l) throws InvalidProtocolBufferException {
            copyOnWrite();
            try {
                I11IIi.getInstance().schemaFor(this.instance).mergeFrom(this.instance, bArr, i, i + i2, new IiL.ILil(i1l11l));
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        @Override // com.google.protobuf.IL1Iii.AbstractC0476IL1Iii, com.google.protobuf.iil1.IL1Iii
        public ILil mergeFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            return mergeFrom(bArr, i, i2, I1L11L.getEmptyRegistry());
        }

        @Override // com.google.protobuf.IL1Iii.AbstractC0476IL1Iii, com.google.protobuf.iil1.IL1Iii
        public ILil mergeFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            copyOnWrite();
            try {
                I11IIi.getInstance().schemaFor(this.instance).mergeFrom(this.instance, C2083Lil.forCodedInput(abstractC2082ILl), i1l11l);
                return this;
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException) {
                    throw ((IOException) e.getCause());
                }
                throw e;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.GeneratedMessageLite$I丨L, reason: invalid class name */
    public static abstract class IL extends ILil implements lLi1LL {
        @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
        public final <Type> Type getExtension(LLL lll2) {
            return (Type) ((ExtendableMessage) this.instance).getExtension(lll2);
        }

        public final <Type> IL setExtension(LLL lll2, Type type) {
            IiL iiLCheckIsLite = GeneratedMessageLite.checkIsLite(lll2);
            verifyExtensionContainingType(iiLCheckIsLite);
            copyOnWrite();
            ensureExtensionsAreMutable().setField(iiLCheckIsLite.descriptor, iiLCheckIsLite.toFieldSetType(type));
            return this;
        }

        private iI ensureExtensionsAreMutable() {
            iI iIVar = ((ExtendableMessage) this.instance).extensions;
            if (!iIVar.isImmutable()) {
                return iIVar;
            }
            iI iIVarClone = iIVar.m6974clone();
            ((ExtendableMessage) this.instance).extensions = iIVarClone;
            return iIVarClone;
        }

        @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
        public final <Type> Type getExtension(LLL lll2, int i) {
            return (Type) ((ExtendableMessage) this.instance).getExtension(lll2, i);
        }

        @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
        public final <Type> int getExtensionCount(LLL lll2) {
            return ((ExtendableMessage) this.instance).getExtensionCount(lll2);
        }

        @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
        public final <Type> boolean hasExtension(LLL lll2) {
            return ((ExtendableMessage) this.instance).hasExtension(lll2);
        }

        public IL(ExtendableMessage<Object, Object> extendableMessage) {
            super(extendableMessage);
        }

        private void verifyExtensionContainingType(IiL iiL) {
            if (iiL.getContainingTypeDefaultInstance() == getDefaultInstanceForType()) {
            } else {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public final <Type> IL addExtension(LLL lll2, Type type) {
            IiL iiLCheckIsLite = GeneratedMessageLite.checkIsLite(lll2);
            verifyExtensionContainingType(iiLCheckIsLite);
            copyOnWrite();
            ensureExtensionsAreMutable().addRepeatedField(iiLCheckIsLite.descriptor, iiLCheckIsLite.singularToFieldSetType(type));
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageLite.ILil, com.google.protobuf.IL1Iii.AbstractC0476IL1Iii, com.google.protobuf.iil1.IL1Iii
        public final ExtendableMessage<Object, Object> buildPartial() {
            if (!((ExtendableMessage) this.instance).isMutable()) {
                return (ExtendableMessage) this.instance;
            }
            ((ExtendableMessage) this.instance).extensions.makeImmutable();
            return (ExtendableMessage) super.buildPartial();
        }

        public final IL clearExtension(LLL lll2) {
            IiL iiLCheckIsLite = GeneratedMessageLite.checkIsLite(lll2);
            verifyExtensionContainingType(iiLCheckIsLite);
            copyOnWrite();
            ensureExtensionsAreMutable().clearField(iiLCheckIsLite.descriptor);
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageLite.ILil
        public void copyOnWriteInternal() {
            super.copyOnWriteInternal();
            if (((ExtendableMessage) this.instance).extensions != iI.emptySet()) {
                GeneratedMessageLite generatedMessageLite = this.instance;
                ((ExtendableMessage) generatedMessageLite).extensions = ((ExtendableMessage) generatedMessageLite).extensions.m6974clone();
            }
        }

        public void internalSetExtensionSet(iI iIVar) {
            copyOnWrite();
            ((ExtendableMessage) this.instance).extensions = iIVar;
        }

        public final <Type> IL setExtension(LLL lll2, int i, Type type) {
            IiL iiLCheckIsLite = GeneratedMessageLite.checkIsLite(lll2);
            verifyExtensionContainingType(iiLCheckIsLite);
            copyOnWrite();
            ensureExtensionsAreMutable().setRepeatedField(iiLCheckIsLite.descriptor, i, iiLCheckIsLite.singularToFieldSetType(type));
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.GeneratedMessageLite$I丨iL, reason: invalid class name */
    public static class IiL extends LLL {
        final iil1 containingTypeDefaultInstance;
        final Object defaultValue;
        final iILLL1 descriptor;
        final iil1 messageDefaultInstance;

        public Object fromFieldSetType(Object obj) {
            if (!this.descriptor.isRepeated()) {
                return singularFromFieldSetType(obj);
            }
            if (this.descriptor.getLiteJavaType() != WireFormat.JavaType.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(singularFromFieldSetType(it.next()));
            }
            return arrayList;
        }

        public iil1 getContainingTypeDefaultInstance() {
            return this.containingTypeDefaultInstance;
        }

        @Override // com.google.protobuf.LLL
        public Object getDefaultValue() {
            return this.defaultValue;
        }

        @Override // com.google.protobuf.LLL
        public WireFormat.FieldType getLiteType() {
            return this.descriptor.getLiteType();
        }

        @Override // com.google.protobuf.LLL
        public iil1 getMessageDefaultInstance() {
            return this.messageDefaultInstance;
        }

        @Override // com.google.protobuf.LLL
        public int getNumber() {
            return this.descriptor.getNumber();
        }

        @Override // com.google.protobuf.LLL
        public boolean isRepeated() {
            return this.descriptor.isRepeated;
        }

        public Object singularFromFieldSetType(Object obj) {
            return this.descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM ? this.descriptor.enumTypeMap.findValueByNumber(((Integer) obj).intValue()) : obj;
        }

        public Object singularToFieldSetType(Object obj) {
            return this.descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM ? Integer.valueOf(((l1Lll.I1I) obj).getNumber()) : obj;
        }

        public Object toFieldSetType(Object obj) {
            if (!this.descriptor.isRepeated()) {
                return singularToFieldSetType(obj);
            }
            if (this.descriptor.getLiteJavaType() != WireFormat.JavaType.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(singularToFieldSetType(it.next()));
            }
            return arrayList;
        }

        public IiL(iil1 iil1Var, Object obj, iil1 iil1Var2, iILLL1 iilll1, Class cls) {
            if (iil1Var != null) {
                if (iilll1.getLiteType() == WireFormat.FieldType.MESSAGE && iil1Var2 == null) {
                    throw new IllegalArgumentException("Null messageDefaultInstance");
                }
                this.containingTypeDefaultInstance = iil1Var;
                this.defaultValue = obj;
                this.messageDefaultInstance = iil1Var2;
                this.descriptor = iilll1;
                return;
            }
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
    }

    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    public static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final byte[] asBytes;
        private final Class<?> messageClass;
        private final String messageClassName;

        public static SerializedForm of(iil1 iil1Var) {
            return new SerializedForm(iil1Var);
        }

        private Class<?> resolveMessageClass() throws ClassNotFoundException {
            Class<?> cls = this.messageClass;
            return cls != null ? cls : Class.forName(this.messageClassName);
        }

        public SerializedForm(iil1 iil1Var) {
            this.messageClass = iil1Var.getClass();
            this.messageClassName = iil1Var.getClass().getName();
            this.asBytes = iil1Var.toByteArray();
        }

        @Deprecated
        private Object readResolveFallback() throws ObjectStreamException {
            try {
                java.lang.reflect.Field declaredField = resolveMessageClass().getDeclaredField("defaultInstance");
                declaredField.setAccessible(true);
                return ((iil1) declaredField.get(null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
            } catch (InvalidProtocolBufferException e) {
                throw new RuntimeException("Unable to understand proto buffer", e);
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e2);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("Unable to call parsePartialFrom", e3);
            } catch (NoSuchFieldException e4) {
                throw new RuntimeException("Unable to find defaultInstance in " + this.messageClassName, e4);
            } catch (SecurityException e5) {
                throw new RuntimeException("Unable to call defaultInstance in " + this.messageClassName, e5);
            }
        }

        public Object readResolve() throws ObjectStreamException {
            try {
                java.lang.reflect.Field declaredField = resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                return ((iil1) declaredField.get(null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
            } catch (InvalidProtocolBufferException e) {
                throw new RuntimeException("Unable to understand proto buffer", e);
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e2);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("Unable to call parsePartialFrom", e3);
            } catch (NoSuchFieldException unused) {
                return readResolveFallback();
            } catch (SecurityException e4) {
                throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, e4);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.GeneratedMessageLite$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 implements iI.I1I {
        final l1Lll.IL enumTypeMap;
        final boolean isPacked;
        final boolean isRepeated;
        final int number;
        final WireFormat.FieldType type;

        @Override // java.lang.Comparable
        public int compareTo(iILLL1 iilll1) {
            return this.number - iilll1.number;
        }

        @Override // com.google.protobuf.iI.I1I
        public l1Lll.IL getEnumType() {
            return this.enumTypeMap;
        }

        @Override // com.google.protobuf.iI.I1I
        public WireFormat.JavaType getLiteJavaType() {
            return this.type.getJavaType();
        }

        @Override // com.google.protobuf.iI.I1I
        public WireFormat.FieldType getLiteType() {
            return this.type;
        }

        @Override // com.google.protobuf.iI.I1I
        public int getNumber() {
            return this.number;
        }

        @Override // com.google.protobuf.iI.I1I
        public iil1.IL1Iii internalMergeFrom(iil1.IL1Iii iL1Iii, iil1 iil1Var) {
            return ((ILil) iL1Iii).mergeFrom((GeneratedMessageLite) iil1Var);
        }

        @Override // com.google.protobuf.iI.I1I
        public boolean isPacked() {
            return this.isPacked;
        }

        @Override // com.google.protobuf.iI.I1I
        public boolean isRepeated() {
            return this.isRepeated;
        }

        public iILLL1(l1Lll.IL il2, int i, WireFormat.FieldType fieldType, boolean z, boolean z2) {
            this.enumTypeMap = il2;
            this.number = i;
            this.type = fieldType;
            this.isRepeated = z;
            this.isPacked = z2;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.GeneratedMessageLite$l丨Li1LL, reason: invalid class name */
    public interface lLi1LL extends iIlL1 {
        @Override // com.google.protobuf.iIlL1
        /* synthetic */ iil1 getDefaultInstanceForType();

        <Type> Type getExtension(LLL lll2);

        <Type> Type getExtension(LLL lll2, int i);

        <Type> int getExtensionCount(LLL lll2);

        <Type> boolean hasExtension(LLL lll2);

        @Override // com.google.protobuf.iIlL1
        /* synthetic */ boolean isInitialized();
    }

    public static l1Lll.IiL mutableCopy(l1Lll.IiL iiL) {
        int size = iiL.size();
        return iiL.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <ContainingType extends iil1, Type> IiL newRepeatedGeneratedExtension(ContainingType containingtype, iil1 iil1Var, l1Lll.IL il2, int i, WireFormat.FieldType fieldType, boolean z, Class cls) {
        return new IiL(containingtype, Collections.EMPTY_LIST, iil1Var, new iILLL1(il2, i, fieldType, true, z), cls);
    }

    public static <ContainingType extends iil1, Type> IiL newSingularGeneratedExtension(ContainingType containingtype, Type type, iil1 iil1Var, l1Lll.IL il2, int i, WireFormat.FieldType fieldType, Class cls) {
        return new IiL(containingtype, type, iil1Var, new iILLL1(il2, i, fieldType, false, false), cls);
    }

    public static <T extends GeneratedMessageLite> T parseDelimitedFrom(T t, InputStream inputStream) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t, inputStream, I1L11L.getEmptyRegistry()));
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t, ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parseFrom(t, AbstractC2082ILl.newInstance(byteBuffer), i1l11l));
    }

    public static <T extends GeneratedMessageLite> T parsePartialFrom(T t, AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws InvalidProtocolBufferException {
        T t2 = (T) t.newMutableInstance();
        try {
            LllI11 lllI11SchemaFor = I11IIi.getInstance().schemaFor(t2);
            lllI11SchemaFor.mergeFrom(t2, C2083Lil.forCodedInput(abstractC2082ILl), i1l11l);
            lllI11SchemaFor.makeImmutable(t2);
            return t2;
        } catch (InvalidProtocolBufferException e) {
            e = e;
            if (e.getThrownFromInputStream()) {
                e = new InvalidProtocolBufferException((IOException) e);
            }
            throw e.setUnfinishedMessage(t2);
        } catch (UninitializedMessageException e2) {
            throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(t2);
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(t2);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e4.getCause());
            }
            throw e4;
        }
    }

    public void clearMemoizedHashCode() {
        this.memoizedHashCode = 0;
    }

    public final <MessageType extends GeneratedMessageLite, BuilderType extends ILil> BuilderType createBuilder() {
        return (BuilderType) dynamicMethod(MethodToInvoke.NEW_BUILDER);
    }

    public Object dynamicMethod(MethodToInvoke methodToInvoke, Object obj) {
        return dynamicMethod(methodToInvoke, obj, null);
    }

    public abstract Object dynamicMethod(MethodToInvoke methodToInvoke, Object obj, Object obj2);

    @Override // com.google.protobuf.IL1Iii
    public int getSerializedSize(LllI11 lllI11) {
        if (!isMutable()) {
            if (getMemoizedSerializedSize() != Integer.MAX_VALUE) {
                return getMemoizedSerializedSize();
            }
            int iComputeSerializedSize = computeSerializedSize(lllI11);
            setMemoizedSerializedSize(iComputeSerializedSize);
            return iComputeSerializedSize;
        }
        int iComputeSerializedSize2 = computeSerializedSize(lllI11);
        if (iComputeSerializedSize2 >= 0) {
            return iComputeSerializedSize2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iComputeSerializedSize2);
    }

    @Override // com.google.protobuf.IL1Iii, com.google.protobuf.iil1, com.google.protobuf.iIlL1
    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    public static class I1I extends com.google.protobuf.ILil {
        private final GeneratedMessageLite defaultInstance;

        public I1I(GeneratedMessageLite generatedMessageLite) {
            this.defaultInstance = generatedMessageLite;
        }

        @Override // com.google.protobuf.ILil, com.google.protobuf.Li1l
        public GeneratedMessageLite parsePartialFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parsePartialFrom(this.defaultInstance, abstractC2082ILl, i1l11l);
        }

        @Override // com.google.protobuf.ILil, com.google.protobuf.Li1l
        public GeneratedMessageLite parsePartialFrom(byte[] bArr, int i, int i2, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parsePartialFrom(this.defaultInstance, bArr, i, i2, i1l11l);
        }
    }

    public static /* synthetic */ class IL1Iii {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType;

        static {
            int[] iArr = new int[WireFormat.JavaType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$JavaType = iArr;
            try {
                iArr[WireFormat.JavaType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static <T extends GeneratedMessageLite> T checkMessageInitialized(T t) throws InvalidProtocolBufferException {
        if (t == null || t.isInitialized()) {
            return t;
        }
        throw t.newUninitializedMessageException().asInvalidProtocolBufferException().setUnfinishedMessage(t);
    }

    private int computeSerializedSize(LllI11 lllI11) {
        return lllI11 == null ? I11IIi.getInstance().schemaFor(this).getSerializedSize(this) : lllI11.getSerializedSize(this);
    }

    private void ensureUnknownFieldsInitialized() {
        if (this.unknownFields == C2101Lii.getDefaultInstance()) {
            this.unknownFields = C2101Lii.newInstance();
        }
    }

    public static <T extends GeneratedMessageLite> T getDefaultInstance(Class<T> cls) {
        T t = (T) defaultInstanceMap.get(cls);
        if (t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (t != null) {
            return t;
        }
        T t2 = (T) ((GeneratedMessageLite) iiLL.allocateInstance(cls)).getDefaultInstanceForType();
        if (t2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t2);
        return t2;
    }

    public static final <T extends GeneratedMessageLite> boolean isInitialized(T t, boolean z) {
        byte bByteValue = ((Byte) t.dynamicMethod(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zIsInitialized = I11IIi.getInstance().schemaFor(t).isInitialized(t);
        if (z) {
            t.dynamicMethod(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, zIsInitialized ? t : null);
        }
        return zIsInitialized;
    }

    public static Object newMessageInfo(iil1 iil1Var, String str, Object[] objArr) {
        return new li1Ii1i(iil1Var, str, objArr);
    }

    public Object buildMessageInfo() throws Exception {
        return dynamicMethod(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    public final <MessageType extends GeneratedMessageLite, BuilderType extends ILil> BuilderType createBuilder(MessageType messagetype) {
        return (BuilderType) createBuilder().mergeFrom((GeneratedMessageLite) messagetype);
    }

    public Object dynamicMethod(MethodToInvoke methodToInvoke) {
        return dynamicMethod(methodToInvoke, null, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return I11IIi.getInstance().schemaFor(this).equals(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    @Override // com.google.protobuf.IL1Iii, com.google.protobuf.iil1, com.google.protobuf.iIlL1
    public final GeneratedMessageLite getDefaultInstanceForType() {
        return (GeneratedMessageLite) dynamicMethod(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    public int getMemoizedHashCode() {
        return this.memoizedHashCode;
    }

    @Override // com.google.protobuf.IL1Iii
    public int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // com.google.protobuf.IL1Iii, com.google.protobuf.iil1
    public final Li1l getParserForType() {
        return (Li1l) dynamicMethod(MethodToInvoke.GET_PARSER);
    }

    public boolean isMutable() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public void markImmutable() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final void mergeUnknownFields(C2101Lii c2101Lii) {
        this.unknownFields = C2101Lii.mutableCopyOf(this.unknownFields, c2101Lii);
    }

    @Override // com.google.protobuf.IL1Iii, com.google.protobuf.iil1
    public final ILil newBuilderForType() {
        return (ILil) dynamicMethod(MethodToInvoke.NEW_BUILDER);
    }

    public GeneratedMessageLite newMutableInstance() {
        return (GeneratedMessageLite) dynamicMethod(MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    public void setMemoizedHashCode(int i) {
        this.memoizedHashCode = i;
    }

    @Override // com.google.protobuf.IL1Iii
    public void setMemoizedSerializedSize(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i);
        }
    }

    @Override // com.google.protobuf.IL1Iii, com.google.protobuf.iil1
    public final ILil toBuilder() {
        return ((ILil) dynamicMethod(MethodToInvoke.NEW_BUILDER)).mergeFrom(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends IL, T> IiL checkIsLite(LLL lll2) {
        if (lll2.isLite()) {
            return (IiL) lll2;
        }
        throw new IllegalArgumentException("Expected a lite extension.");
    }

    public static l1Lll.IL1Iii emptyBooleanList() {
        return C2096il.emptyList();
    }

    public static l1Lll.ILil emptyDoubleList() {
        return C2086ill.emptyList();
    }

    public static l1Lll.iILLL1 emptyFloatList() {
        return LlLiLL.emptyList();
    }

    public static l1Lll.IiL emptyIntList() {
        return L1iI1.emptyList();
    }

    public static l1Lll.L11I emptyLongList() {
        return ILI1Ll.emptyList();
    }

    public static <E> l1Lll.InterfaceC2088il emptyProtobufList() {
        return LL.emptyList();
    }

    public static java.lang.reflect.Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e);
        }
    }

    public static Object invokeOrDie(java.lang.reflect.Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static l1Lll.L11I mutableCopy(l1Lll.L11I l11i) {
        int size = l11i.size();
        return l11i.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t, ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (T) parseFrom(t, byteBuffer, I1L11L.getEmptyRegistry());
    }

    private static <T extends GeneratedMessageLite> T parsePartialDelimitedFrom(T t, InputStream inputStream, I1L11L i1l11l) throws InvalidProtocolBufferException {
        try {
            int i = inputStream.read();
            if (i == -1) {
                return null;
            }
            AbstractC2082ILl abstractC2082ILlNewInstance = AbstractC2082ILl.newInstance(new IL1Iii.AbstractC0476IL1Iii.C0477IL1Iii(inputStream, AbstractC2082ILl.readRawVarint32(i, inputStream)));
            T t2 = (T) parsePartialFrom(t, abstractC2082ILlNewInstance, i1l11l);
            try {
                abstractC2082ILlNewInstance.checkLastTagWas(0);
                return t2;
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(t2);
            }
        } catch (InvalidProtocolBufferException e2) {
            if (e2.getThrownFromInputStream()) {
                throw new InvalidProtocolBufferException((IOException) e2);
            }
            throw e2;
        } catch (IOException e3) {
            throw new InvalidProtocolBufferException(e3);
        }
    }

    public static <T extends GeneratedMessageLite> void registerDefaultInstance(Class<T> cls, T t) {
        t.markImmutable();
        defaultInstanceMap.put(cls, t);
    }

    public void clearMemoizedSerializedSize() {
        setMemoizedSerializedSize(Integer.MAX_VALUE);
    }

    public int computeHashCode() {
        return I11IIi.getInstance().schemaFor(this).hashCode(this);
    }

    public int hashCode() {
        if (isMutable()) {
            return computeHashCode();
        }
        if (hashCodeIsNotMemoized()) {
            setMemoizedHashCode(computeHashCode());
        }
        return getMemoizedHashCode();
    }

    public boolean hashCodeIsNotMemoized() {
        if (getMemoizedHashCode() == 0) {
            return true;
        }
        return false;
    }

    public void makeImmutable() {
        I11IIi.getInstance().schemaFor(this).makeImmutable(this);
        markImmutable();
    }

    public void mergeLengthDelimitedField(int i, ByteString byteString) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.mergeLengthDelimitedField(i, byteString);
    }

    public void mergeVarintField(int i, int i2) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.mergeVarintField(i, i2);
    }

    public boolean parseUnknownField(int i, AbstractC2082ILl abstractC2082ILl) throws IOException {
        if (WireFormat.getTagWireType(i) == 4) {
            return false;
        }
        ensureUnknownFieldsInitialized();
        return this.unknownFields.mergeFieldFrom(i, abstractC2082ILl);
    }

    public String toString() {
        return C2092ILI.toString(this, super.toString());
    }

    @Override // com.google.protobuf.IL1Iii, com.google.protobuf.iil1
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        I11IIi.getInstance().schemaFor(this).writeTo(this, LlLI1.forCodedOutput(codedOutputStream));
    }

    public static <T extends GeneratedMessageLite> T parseDelimitedFrom(T t, InputStream inputStream, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t, inputStream, i1l11l));
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t, ByteString byteString) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parseFrom(t, byteString, I1L11L.getEmptyRegistry()));
    }

    public static l1Lll.iILLL1 mutableCopy(l1Lll.iILLL1 iilll1) {
        int size = iilll1.size();
        return iilll1.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t, ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t, byteString, i1l11l));
    }

    public static l1Lll.ILil mutableCopy(l1Lll.ILil iLil) {
        int size = iLil.size();
        return iLil.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t, byte[] bArr) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, I1L11L.getEmptyRegistry()));
    }

    @Override // com.google.protobuf.IL1Iii, com.google.protobuf.iil1
    public int getSerializedSize() {
        return getSerializedSize(null);
    }

    public static l1Lll.IL1Iii mutableCopy(l1Lll.IL1Iii iL1Iii) {
        int size = iL1Iii.size();
        return iL1Iii.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t, byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, i1l11l));
    }

    public static <E> l1Lll.InterfaceC2088il mutableCopy(l1Lll.InterfaceC2088il interfaceC2088il) {
        int size = interfaceC2088il.size();
        return interfaceC2088il.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t, InputStream inputStream) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t, AbstractC2082ILl.newInstance(inputStream), I1L11L.getEmptyRegistry()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends GeneratedMessageLite> T parsePartialFrom(T t, byte[] bArr, int i, int i2, I1L11L i1l11l) throws InvalidProtocolBufferException {
        T t2 = (T) t.newMutableInstance();
        try {
            LllI11 lllI11SchemaFor = I11IIi.getInstance().schemaFor(t2);
            lllI11SchemaFor.mergeFrom(t2, bArr, i, i + i2, new IiL.ILil(i1l11l));
            lllI11SchemaFor.makeImmutable(t2);
            return t2;
        } catch (InvalidProtocolBufferException e) {
            InvalidProtocolBufferException invalidProtocolBufferException = e;
            if (invalidProtocolBufferException.getThrownFromInputStream()) {
                invalidProtocolBufferException = new InvalidProtocolBufferException((IOException) invalidProtocolBufferException);
            }
            throw invalidProtocolBufferException.setUnfinishedMessage(t2);
        } catch (UninitializedMessageException e2) {
            throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(t2);
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(t2);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.truncatedMessage().setUnfinishedMessage(t2);
        }
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t, InputStream inputStream, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t, AbstractC2082ILl.newInstance(inputStream), i1l11l));
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t, AbstractC2082ILl abstractC2082ILl) throws InvalidProtocolBufferException {
        return (T) parseFrom(t, abstractC2082ILl, I1L11L.getEmptyRegistry());
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t, AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t, abstractC2082ILl, i1l11l));
    }

    public static <T extends GeneratedMessageLite> T parsePartialFrom(T t, AbstractC2082ILl abstractC2082ILl) throws InvalidProtocolBufferException {
        return (T) parsePartialFrom(t, abstractC2082ILl, I1L11L.getEmptyRegistry());
    }

    private static <T extends GeneratedMessageLite> T parsePartialFrom(T t, ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        AbstractC2082ILl abstractC2082ILlNewCodedInput = byteString.newCodedInput();
        T t2 = (T) parsePartialFrom(t, abstractC2082ILlNewCodedInput, i1l11l);
        try {
            abstractC2082ILlNewCodedInput.checkLastTagWas(0);
            return t2;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(t2);
        }
    }
}
