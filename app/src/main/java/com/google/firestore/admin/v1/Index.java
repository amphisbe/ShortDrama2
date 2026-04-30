package com.google.firestore.admin.v1;

import com.google.protobuf.AbstractC2082ILl;
import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.I1L11L;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Li1l;
import com.google.protobuf.iIlL1;
import com.google.protobuf.l1Lll;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class Index extends GeneratedMessageLite implements iIlL1 {
    private static final Index DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile Li1l PARSER = null;
    public static final int QUERY_SCOPE_FIELD_NUMBER = 2;
    public static final int STATE_FIELD_NUMBER = 4;
    private int queryScope_;
    private int state_;
    private String name_ = "";
    private l1Lll.InterfaceC2088il fields_ = GeneratedMessageLite.emptyProtobufList();

    public interface I1I extends iIlL1 {
    }

    public static final class ILil extends GeneratedMessageLite.ILil implements iIlL1 {
        public /* synthetic */ ILil(IL1Iii iL1Iii) {
            this();
        }

        public ILil() {
            super(Index.DEFAULT_INSTANCE);
        }
    }

    public static final class IndexField extends GeneratedMessageLite implements I1I {
        public static final int ARRAY_CONFIG_FIELD_NUMBER = 3;
        private static final IndexField DEFAULT_INSTANCE;
        public static final int FIELD_PATH_FIELD_NUMBER = 1;
        public static final int ORDER_FIELD_NUMBER = 2;
        private static volatile Li1l PARSER;
        private Object valueMode_;
        private int valueModeCase_ = 0;
        private String fieldPath_ = "";

        public enum ArrayConfig implements l1Lll.I1I {
            ARRAY_CONFIG_UNSPECIFIED(0),
            CONTAINS(1),
            UNRECOGNIZED(-1);

            public static final int ARRAY_CONFIG_UNSPECIFIED_VALUE = 0;
            public static final int CONTAINS_VALUE = 1;
            private static final l1Lll.IL internalValueMap = new IL1Iii();
            private final int value;

            public class IL1Iii implements l1Lll.IL {
                @Override // com.google.protobuf.l1Lll.IL
                /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
                public ArrayConfig findValueByNumber(int i) {
                    return ArrayConfig.forNumber(i);
                }
            }

            public static final class ILil implements l1Lll.lLi1LL {

                /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
                public static final l1Lll.lLi1LL f27248IL1Iii = new ILil();

                @Override // com.google.protobuf.l1Lll.lLi1LL
                public boolean isInRange(int i) {
                    if (ArrayConfig.forNumber(i) != null) {
                        return true;
                    }
                    return false;
                }
            }

            public static ArrayConfig forNumber(int i) {
                if (i == 0) {
                    return ARRAY_CONFIG_UNSPECIFIED;
                }
                if (i != 1) {
                    return null;
                }
                return CONTAINS;
            }

            public static l1Lll.IL internalGetValueMap() {
                return internalValueMap;
            }

            public static l1Lll.lLi1LL internalGetVerifier() {
                return ILil.f27248IL1Iii;
            }

            @Deprecated
            public static ArrayConfig valueOf(int i) {
                return forNumber(i);
            }

            @Override // com.google.protobuf.l1Lll.I1I
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            ArrayConfig(int i) {
                this.value = i;
            }
        }

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements I1I {
            public /* synthetic */ IL1Iii(IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(IndexField.DEFAULT_INSTANCE);
            }
        }

        public enum Order implements l1Lll.I1I {
            ORDER_UNSPECIFIED(0),
            ASCENDING(1),
            DESCENDING(2),
            UNRECOGNIZED(-1);

            public static final int ASCENDING_VALUE = 1;
            public static final int DESCENDING_VALUE = 2;
            public static final int ORDER_UNSPECIFIED_VALUE = 0;
            private static final l1Lll.IL internalValueMap = new IL1Iii();
            private final int value;

            public class IL1Iii implements l1Lll.IL {
                @Override // com.google.protobuf.l1Lll.IL
                /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
                public Order findValueByNumber(int i) {
                    return Order.forNumber(i);
                }
            }

            public static final class ILil implements l1Lll.lLi1LL {

                /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
                public static final l1Lll.lLi1LL f27249IL1Iii = new ILil();

                @Override // com.google.protobuf.l1Lll.lLi1LL
                public boolean isInRange(int i) {
                    if (Order.forNumber(i) != null) {
                        return true;
                    }
                    return false;
                }
            }

            public static Order forNumber(int i) {
                if (i == 0) {
                    return ORDER_UNSPECIFIED;
                }
                if (i == 1) {
                    return ASCENDING;
                }
                if (i != 2) {
                    return null;
                }
                return DESCENDING;
            }

            public static l1Lll.IL internalGetValueMap() {
                return internalValueMap;
            }

            public static l1Lll.lLi1LL internalGetVerifier() {
                return ILil.f27249IL1Iii;
            }

            @Deprecated
            public static Order valueOf(int i) {
                return forNumber(i);
            }

            @Override // com.google.protobuf.l1Lll.I1I
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            Order(int i) {
                this.value = i;
            }
        }

        public enum ValueModeCase {
            ORDER(2),
            ARRAY_CONFIG(3),
            VALUEMODE_NOT_SET(0);

            private final int value;

            public static ValueModeCase forNumber(int i) {
                if (i == 0) {
                    return VALUEMODE_NOT_SET;
                }
                if (i == 2) {
                    return ORDER;
                }
                if (i != 3) {
                    return null;
                }
                return ARRAY_CONFIG;
            }

            @Deprecated
            public static ValueModeCase valueOf(int i) {
                return forNumber(i);
            }

            public int getNumber() {
                return this.value;
            }

            ValueModeCase(int i) {
                this.value = i;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValueMode() {
            this.valueModeCase_ = 0;
            this.valueMode_ = null;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static IndexField parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (IndexField) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static IndexField parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (IndexField) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setArrayConfigValue(int i) {
            this.valueModeCase_ = 3;
            this.valueMode_ = Integer.valueOf(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrderValue(int i) {
            this.valueModeCase_ = 2;
            this.valueMode_ = Integer.valueOf(i);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            IL1Iii iL1Iii = null;
            switch (IL1Iii.f27247IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new IndexField();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002?\u0000\u0003?\u0000", new Object[]{"valueMode_", "valueModeCase_", "fieldPath_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (IndexField.class) {
                        try {
                            i1i = PARSER;
                            if (i1i == null) {
                                i1i = new GeneratedMessageLite.I1I(DEFAULT_INSTANCE);
                                PARSER = i1i;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return i1i;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            IndexField indexField = new IndexField();
            DEFAULT_INSTANCE = indexField;
            GeneratedMessageLite.registerDefaultInstance(IndexField.class, indexField);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearArrayConfig() {
            if (this.valueModeCase_ == 3) {
                this.valueModeCase_ = 0;
                this.valueMode_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOrder() {
            if (this.valueModeCase_ == 2) {
                this.valueModeCase_ = 0;
                this.valueMode_ = null;
            }
        }

        public static IndexField getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(IndexField indexField) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(indexField);
        }

        public static IndexField parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (IndexField) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static IndexField parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (IndexField) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public ArrayConfig getArrayConfig() {
            if (this.valueModeCase_ != 3) {
                return ArrayConfig.ARRAY_CONFIG_UNSPECIFIED;
            }
            ArrayConfig arrayConfigForNumber = ArrayConfig.forNumber(((Integer) this.valueMode_).intValue());
            return arrayConfigForNumber == null ? ArrayConfig.UNRECOGNIZED : arrayConfigForNumber;
        }

        public int getArrayConfigValue() {
            if (this.valueModeCase_ == 3) {
                return ((Integer) this.valueMode_).intValue();
            }
            return 0;
        }

        public String getFieldPath() {
            return this.fieldPath_;
        }

        public ByteString getFieldPathBytes() {
            return ByteString.copyFromUtf8(this.fieldPath_);
        }

        public Order getOrder() {
            if (this.valueModeCase_ != 2) {
                return Order.ORDER_UNSPECIFIED;
            }
            Order orderForNumber = Order.forNumber(((Integer) this.valueMode_).intValue());
            return orderForNumber == null ? Order.UNRECOGNIZED : orderForNumber;
        }

        public int getOrderValue() {
            if (this.valueModeCase_ == 2) {
                return ((Integer) this.valueMode_).intValue();
            }
            return 0;
        }

        public ValueModeCase getValueModeCase() {
            return ValueModeCase.forNumber(this.valueModeCase_);
        }

        public boolean hasArrayConfig() {
            return this.valueModeCase_ == 3;
        }

        public boolean hasOrder() {
            return this.valueModeCase_ == 2;
        }

        private IndexField() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFieldPath() {
            this.fieldPath_ = getDefaultInstance().getFieldPath();
        }

        public static IndexField parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (IndexField) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setArrayConfig(ArrayConfig arrayConfig) {
            this.valueMode_ = Integer.valueOf(arrayConfig.getNumber());
            this.valueModeCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFieldPath(String str) {
            str.getClass();
            this.fieldPath_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFieldPathBytes(ByteString byteString) {
            com.google.protobuf.IL1Iii.checkByteStringIsUtf8(byteString);
            this.fieldPath_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOrder(Order order) {
            this.valueMode_ = Integer.valueOf(order.getNumber());
            this.valueModeCase_ = 2;
        }

        public static IndexField parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (IndexField) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static IndexField parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (IndexField) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static IndexField parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (IndexField) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static IndexField parseFrom(InputStream inputStream) throws IOException {
            return (IndexField) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static IndexField parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (IndexField) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static IndexField parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (IndexField) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static IndexField parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (IndexField) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public enum QueryScope implements l1Lll.I1I {
        QUERY_SCOPE_UNSPECIFIED(0),
        COLLECTION(1),
        COLLECTION_GROUP(2),
        UNRECOGNIZED(-1);

        public static final int COLLECTION_GROUP_VALUE = 2;
        public static final int COLLECTION_VALUE = 1;
        public static final int QUERY_SCOPE_UNSPECIFIED_VALUE = 0;
        private static final l1Lll.IL internalValueMap = new IL1Iii();
        private final int value;

        public class IL1Iii implements l1Lll.IL {
            @Override // com.google.protobuf.l1Lll.IL
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public QueryScope findValueByNumber(int i) {
                return QueryScope.forNumber(i);
            }
        }

        public static final class ILil implements l1Lll.lLi1LL {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public static final l1Lll.lLi1LL f27250IL1Iii = new ILil();

            @Override // com.google.protobuf.l1Lll.lLi1LL
            public boolean isInRange(int i) {
                if (QueryScope.forNumber(i) != null) {
                    return true;
                }
                return false;
            }
        }

        public static QueryScope forNumber(int i) {
            if (i == 0) {
                return QUERY_SCOPE_UNSPECIFIED;
            }
            if (i == 1) {
                return COLLECTION;
            }
            if (i != 2) {
                return null;
            }
            return COLLECTION_GROUP;
        }

        public static l1Lll.IL internalGetValueMap() {
            return internalValueMap;
        }

        public static l1Lll.lLi1LL internalGetVerifier() {
            return ILil.f27250IL1Iii;
        }

        @Deprecated
        public static QueryScope valueOf(int i) {
            return forNumber(i);
        }

        @Override // com.google.protobuf.l1Lll.I1I
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        QueryScope(int i) {
            this.value = i;
        }
    }

    public enum State implements l1Lll.I1I {
        STATE_UNSPECIFIED(0),
        CREATING(1),
        READY(2),
        NEEDS_REPAIR(3),
        UNRECOGNIZED(-1);

        public static final int CREATING_VALUE = 1;
        public static final int NEEDS_REPAIR_VALUE = 3;
        public static final int READY_VALUE = 2;
        public static final int STATE_UNSPECIFIED_VALUE = 0;
        private static final l1Lll.IL internalValueMap = new IL1Iii();
        private final int value;

        public class IL1Iii implements l1Lll.IL {
            @Override // com.google.protobuf.l1Lll.IL
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public State findValueByNumber(int i) {
                return State.forNumber(i);
            }
        }

        public static final class ILil implements l1Lll.lLi1LL {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public static final l1Lll.lLi1LL f27251IL1Iii = new ILil();

            @Override // com.google.protobuf.l1Lll.lLi1LL
            public boolean isInRange(int i) {
                if (State.forNumber(i) != null) {
                    return true;
                }
                return false;
            }
        }

        public static State forNumber(int i) {
            if (i == 0) {
                return STATE_UNSPECIFIED;
            }
            if (i == 1) {
                return CREATING;
            }
            if (i == 2) {
                return READY;
            }
            if (i != 3) {
                return null;
            }
            return NEEDS_REPAIR;
        }

        public static l1Lll.IL internalGetValueMap() {
            return internalValueMap;
        }

        public static l1Lll.lLi1LL internalGetVerifier() {
            return ILil.f27251IL1Iii;
        }

        @Deprecated
        public static State valueOf(int i) {
            return forNumber(i);
        }

        @Override // com.google.protobuf.l1Lll.I1I
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        State(int i) {
            this.value = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFields(IndexField indexField) {
        indexField.getClass();
        ensureFieldsIsMutable();
        this.fields_.add(indexField);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearQueryScope() {
        this.queryScope_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearState() {
        this.state_ = 0;
    }

    public static ILil newBuilder() {
        return (ILil) DEFAULT_INSTANCE.createBuilder();
    }

    public static Index parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Index) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Index parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Index) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Li1l i1i;
        IL1Iii iL1Iii = null;
        switch (IL1Iii.f27247IL1Iii[methodToInvoke.ordinal()]) {
            case 1:
                return new Index();
            case 2:
                return new ILil(iL1Iii);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\f\u0003\u001b\u0004\f", new Object[]{"name_", "queryScope_", "fields_", IndexField.class, "state_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Li1l li1l = PARSER;
                if (li1l != null) {
                    return li1l;
                }
                synchronized (Index.class) {
                    try {
                        i1i = PARSER;
                        if (i1i == null) {
                            i1i = new GeneratedMessageLite.I1I(DEFAULT_INSTANCE);
                            PARSER = i1i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return i1i;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f27247IL1Iii;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f27247IL1Iii = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27247IL1Iii[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27247IL1Iii[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27247IL1Iii[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27247IL1Iii[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f27247IL1Iii[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f27247IL1Iii[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        Index index = new Index();
        DEFAULT_INSTANCE = index;
        GeneratedMessageLite.registerDefaultInstance(Index.class, index);
    }

    private void ensureFieldsIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.fields_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.fields_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    public static Index getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static ILil newBuilder(Index index) {
        return (ILil) DEFAULT_INSTANCE.createBuilder(index);
    }

    public static Index parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (Index) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static Index parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (Index) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
    }

    public static Li1l parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setQueryScopeValue(int i) {
        this.queryScope_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStateValue(int i) {
        this.state_ = i;
    }

    public IndexField getFields(int i) {
        return (IndexField) this.fields_.get(i);
    }

    public int getFieldsCount() {
        return this.fields_.size();
    }

    public List<IndexField> getFieldsList() {
        return this.fields_;
    }

    public I1I getFieldsOrBuilder(int i) {
        return (I1I) this.fields_.get(i);
    }

    public List<? extends I1I> getFieldsOrBuilderList() {
        return this.fields_;
    }

    public String getName() {
        return this.name_;
    }

    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    public QueryScope getQueryScope() {
        QueryScope queryScopeForNumber = QueryScope.forNumber(this.queryScope_);
        return queryScopeForNumber == null ? QueryScope.UNRECOGNIZED : queryScopeForNumber;
    }

    public int getQueryScopeValue() {
        return this.queryScope_;
    }

    public State getState() {
        State stateForNumber = State.forNumber(this.state_);
        return stateForNumber == null ? State.UNRECOGNIZED : stateForNumber;
    }

    public int getStateValue() {
        return this.state_;
    }

    private Index() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFields(Iterable<? extends IndexField> iterable) {
        ensureFieldsIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.fields_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFields() {
        this.fields_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    public static Index parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Index) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFields(int i) {
        ensureFieldsIsMutable();
        this.fields_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFields(int i, IndexField indexField) {
        indexField.getClass();
        ensureFieldsIsMutable();
        this.fields_.set(i, indexField);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ByteString byteString) {
        com.google.protobuf.IL1Iii.checkByteStringIsUtf8(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setQueryScope(QueryScope queryScope) {
        this.queryScope_ = queryScope.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(State state) {
        this.state_ = state.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFields(int i, IndexField indexField) {
        indexField.getClass();
        ensureFieldsIsMutable();
        this.fields_.add(i, indexField);
    }

    public static Index parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (Index) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
    }

    public static Index parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Index) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Index parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (Index) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
    }

    public static Index parseFrom(InputStream inputStream) throws IOException {
        return (Index) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Index parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (Index) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static Index parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
        return (Index) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
    }

    public static Index parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
        return (Index) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
    }
}
