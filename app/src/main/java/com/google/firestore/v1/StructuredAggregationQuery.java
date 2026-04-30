package com.google.firestore.v1;

import com.google.firestore.v1.StructuredQuery;
import com.google.protobuf.AbstractC2082ILl;
import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.I1L11L;
import com.google.protobuf.Int64Value;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Li1l;
import com.google.protobuf.iIlL1;
import com.google.protobuf.l1Lll;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class StructuredAggregationQuery extends GeneratedMessageLite implements iIlL1 {
    public static final int AGGREGATIONS_FIELD_NUMBER = 3;
    private static final StructuredAggregationQuery DEFAULT_INSTANCE;
    private static volatile Li1l PARSER = null;
    public static final int STRUCTURED_QUERY_FIELD_NUMBER = 1;
    private Object queryType_;
    private int queryTypeCase_ = 0;
    private l1Lll.InterfaceC2088il aggregations_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Aggregation extends GeneratedMessageLite implements ILil {
        public static final int ALIAS_FIELD_NUMBER = 7;
        public static final int AVG_FIELD_NUMBER = 3;
        public static final int COUNT_FIELD_NUMBER = 1;
        private static final Aggregation DEFAULT_INSTANCE;
        private static volatile Li1l PARSER = null;
        public static final int SUM_FIELD_NUMBER = 2;
        private Object operator_;
        private int operatorCase_ = 0;
        private String alias_ = "";

        public static final class Avg extends GeneratedMessageLite implements iIlL1 {
            private static final Avg DEFAULT_INSTANCE;
            public static final int FIELD_FIELD_NUMBER = 1;
            private static volatile Li1l PARSER;
            private int bitField0_;
            private StructuredQuery.FieldReference field_;

            public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
                public /* synthetic */ IL1Iii(IL1Iii iL1Iii) {
                    this();
                }

                public IL1Iii() {
                    super(Avg.DEFAULT_INSTANCE);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearField() {
                this.field_ = null;
                this.bitField0_ &= -2;
            }

            public static IL1Iii newBuilder() {
                return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
            }

            public static Avg parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Avg) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Avg parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Avg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                Li1l i1i;
                IL1Iii iL1Iii = null;
                switch (IL1Iii.f27297IL1Iii[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Avg();
                    case 2:
                        return new IL1Iii(iL1Iii);
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "field_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Li1l li1l = PARSER;
                        if (li1l != null) {
                            return li1l;
                        }
                        synchronized (Avg.class) {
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
                Avg avg = new Avg();
                DEFAULT_INSTANCE = avg;
                GeneratedMessageLite.registerDefaultInstance(Avg.class, avg);
            }

            public static Avg getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static IL1Iii newBuilder(Avg avg) {
                return (IL1Iii) DEFAULT_INSTANCE.createBuilder(avg);
            }

            public static Avg parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
                return (Avg) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
            }

            public static Avg parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
                return (Avg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
            }

            public static Li1l parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public StructuredQuery.FieldReference getField() {
                StructuredQuery.FieldReference fieldReference = this.field_;
                return fieldReference == null ? StructuredQuery.FieldReference.getDefaultInstance() : fieldReference;
            }

            public boolean hasField() {
                return (this.bitField0_ & 1) != 0;
            }

            private Avg() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeField(StructuredQuery.FieldReference fieldReference) {
                fieldReference.getClass();
                StructuredQuery.FieldReference fieldReference2 = this.field_;
                if (fieldReference2 != null && fieldReference2 != StructuredQuery.FieldReference.getDefaultInstance()) {
                    this.field_ = (StructuredQuery.FieldReference) ((StructuredQuery.FieldReference.IL1Iii) StructuredQuery.FieldReference.newBuilder(this.field_).mergeFrom((GeneratedMessageLite) fieldReference)).buildPartial();
                } else {
                    this.field_ = fieldReference;
                }
                this.bitField0_ |= 1;
            }

            public static Avg parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Avg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setField(StructuredQuery.FieldReference fieldReference) {
                fieldReference.getClass();
                this.field_ = fieldReference;
                this.bitField0_ |= 1;
            }

            public static Avg parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
                return (Avg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
            }

            public static Avg parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Avg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Avg parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
                return (Avg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
            }

            public static Avg parseFrom(InputStream inputStream) throws IOException {
                return (Avg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Avg parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
                return (Avg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
            }

            public static Avg parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
                return (Avg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
            }

            public static Avg parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
                return (Avg) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
            }
        }

        public static final class Count extends GeneratedMessageLite implements iIlL1 {
            private static final Count DEFAULT_INSTANCE;
            private static volatile Li1l PARSER = null;
            public static final int UP_TO_FIELD_NUMBER = 1;
            private int bitField0_;
            private Int64Value upTo_;

            public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
                public /* synthetic */ IL1Iii(IL1Iii iL1Iii) {
                    this();
                }

                public IL1Iii() {
                    super(Count.DEFAULT_INSTANCE);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearUpTo() {
                this.upTo_ = null;
                this.bitField0_ &= -2;
            }

            public static IL1Iii newBuilder() {
                return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
            }

            public static Count parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Count) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Count parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Count) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                Li1l i1i;
                IL1Iii iL1Iii = null;
                switch (IL1Iii.f27297IL1Iii[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Count();
                    case 2:
                        return new IL1Iii(iL1Iii);
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "upTo_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Li1l li1l = PARSER;
                        if (li1l != null) {
                            return li1l;
                        }
                        synchronized (Count.class) {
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
                Count count = new Count();
                DEFAULT_INSTANCE = count;
                GeneratedMessageLite.registerDefaultInstance(Count.class, count);
            }

            public static Count getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static IL1Iii newBuilder(Count count) {
                return (IL1Iii) DEFAULT_INSTANCE.createBuilder(count);
            }

            public static Count parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
                return (Count) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
            }

            public static Count parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
                return (Count) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
            }

            public static Li1l parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public Int64Value getUpTo() {
                Int64Value int64Value = this.upTo_;
                return int64Value == null ? Int64Value.getDefaultInstance() : int64Value;
            }

            public boolean hasUpTo() {
                return (this.bitField0_ & 1) != 0;
            }

            private Count() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeUpTo(Int64Value int64Value) {
                int64Value.getClass();
                Int64Value int64Value2 = this.upTo_;
                if (int64Value2 != null && int64Value2 != Int64Value.getDefaultInstance()) {
                    this.upTo_ = (Int64Value) ((Int64Value.ILil) Int64Value.newBuilder(this.upTo_).mergeFrom((GeneratedMessageLite) int64Value)).buildPartial();
                } else {
                    this.upTo_ = int64Value;
                }
                this.bitField0_ |= 1;
            }

            public static Count parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Count) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setUpTo(Int64Value int64Value) {
                int64Value.getClass();
                this.upTo_ = int64Value;
                this.bitField0_ |= 1;
            }

            public static Count parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
                return (Count) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
            }

            public static Count parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Count) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Count parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
                return (Count) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
            }

            public static Count parseFrom(InputStream inputStream) throws IOException {
                return (Count) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Count parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
                return (Count) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
            }

            public static Count parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
                return (Count) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
            }

            public static Count parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
                return (Count) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
            }
        }

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements ILil {
            public /* synthetic */ IL1Iii(IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(Aggregation.DEFAULT_INSTANCE);
            }
        }

        public enum OperatorCase {
            COUNT(1),
            SUM(2),
            AVG(3),
            OPERATOR_NOT_SET(0);

            private final int value;

            public static OperatorCase forNumber(int i) {
                if (i == 0) {
                    return OPERATOR_NOT_SET;
                }
                if (i == 1) {
                    return COUNT;
                }
                if (i == 2) {
                    return SUM;
                }
                if (i != 3) {
                    return null;
                }
                return AVG;
            }

            @Deprecated
            public static OperatorCase valueOf(int i) {
                return forNumber(i);
            }

            public int getNumber() {
                return this.value;
            }

            OperatorCase(int i) {
                this.value = i;
            }
        }

        public static final class Sum extends GeneratedMessageLite implements iIlL1 {
            private static final Sum DEFAULT_INSTANCE;
            public static final int FIELD_FIELD_NUMBER = 1;
            private static volatile Li1l PARSER;
            private int bitField0_;
            private StructuredQuery.FieldReference field_;

            public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
                public /* synthetic */ IL1Iii(IL1Iii iL1Iii) {
                    this();
                }

                public IL1Iii() {
                    super(Sum.DEFAULT_INSTANCE);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearField() {
                this.field_ = null;
                this.bitField0_ &= -2;
            }

            public static IL1Iii newBuilder() {
                return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
            }

            public static Sum parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Sum) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Sum parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Sum) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                Li1l i1i;
                IL1Iii iL1Iii = null;
                switch (IL1Iii.f27297IL1Iii[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Sum();
                    case 2:
                        return new IL1Iii(iL1Iii);
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "field_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Li1l li1l = PARSER;
                        if (li1l != null) {
                            return li1l;
                        }
                        synchronized (Sum.class) {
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
                Sum sum = new Sum();
                DEFAULT_INSTANCE = sum;
                GeneratedMessageLite.registerDefaultInstance(Sum.class, sum);
            }

            public static Sum getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static IL1Iii newBuilder(Sum sum) {
                return (IL1Iii) DEFAULT_INSTANCE.createBuilder(sum);
            }

            public static Sum parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
                return (Sum) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
            }

            public static Sum parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
                return (Sum) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
            }

            public static Li1l parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public StructuredQuery.FieldReference getField() {
                StructuredQuery.FieldReference fieldReference = this.field_;
                return fieldReference == null ? StructuredQuery.FieldReference.getDefaultInstance() : fieldReference;
            }

            public boolean hasField() {
                return (this.bitField0_ & 1) != 0;
            }

            private Sum() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeField(StructuredQuery.FieldReference fieldReference) {
                fieldReference.getClass();
                StructuredQuery.FieldReference fieldReference2 = this.field_;
                if (fieldReference2 != null && fieldReference2 != StructuredQuery.FieldReference.getDefaultInstance()) {
                    this.field_ = (StructuredQuery.FieldReference) ((StructuredQuery.FieldReference.IL1Iii) StructuredQuery.FieldReference.newBuilder(this.field_).mergeFrom((GeneratedMessageLite) fieldReference)).buildPartial();
                } else {
                    this.field_ = fieldReference;
                }
                this.bitField0_ |= 1;
            }

            public static Sum parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Sum) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setField(StructuredQuery.FieldReference fieldReference) {
                fieldReference.getClass();
                this.field_ = fieldReference;
                this.bitField0_ |= 1;
            }

            public static Sum parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
                return (Sum) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
            }

            public static Sum parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Sum) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Sum parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
                return (Sum) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
            }

            public static Sum parseFrom(InputStream inputStream) throws IOException {
                return (Sum) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Sum parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
                return (Sum) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
            }

            public static Sum parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
                return (Sum) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
            }

            public static Sum parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
                return (Sum) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOperator() {
            this.operatorCase_ = 0;
            this.operator_ = null;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static Aggregation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Aggregation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Aggregation parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Aggregation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            IL1Iii iL1Iii = null;
            switch (IL1Iii.f27297IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new Aggregation();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0007\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0007Ȉ", new Object[]{"operator_", "operatorCase_", Count.class, Sum.class, Avg.class, "alias_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (Aggregation.class) {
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
            Aggregation aggregation = new Aggregation();
            DEFAULT_INSTANCE = aggregation;
            GeneratedMessageLite.registerDefaultInstance(Aggregation.class, aggregation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAvg() {
            if (this.operatorCase_ == 3) {
                this.operatorCase_ = 0;
                this.operator_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCount() {
            if (this.operatorCase_ == 1) {
                this.operatorCase_ = 0;
                this.operator_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSum() {
            if (this.operatorCase_ == 2) {
                this.operatorCase_ = 0;
                this.operator_ = null;
            }
        }

        public static Aggregation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(Aggregation aggregation) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(aggregation);
        }

        public static Aggregation parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (Aggregation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static Aggregation parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Aggregation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public String getAlias() {
            return this.alias_;
        }

        public ByteString getAliasBytes() {
            return ByteString.copyFromUtf8(this.alias_);
        }

        public Avg getAvg() {
            return this.operatorCase_ == 3 ? (Avg) this.operator_ : Avg.getDefaultInstance();
        }

        public Count getCount() {
            return this.operatorCase_ == 1 ? (Count) this.operator_ : Count.getDefaultInstance();
        }

        public OperatorCase getOperatorCase() {
            return OperatorCase.forNumber(this.operatorCase_);
        }

        public Sum getSum() {
            return this.operatorCase_ == 2 ? (Sum) this.operator_ : Sum.getDefaultInstance();
        }

        public boolean hasAvg() {
            return this.operatorCase_ == 3;
        }

        public boolean hasCount() {
            return this.operatorCase_ == 1;
        }

        public boolean hasSum() {
            return this.operatorCase_ == 2;
        }

        private Aggregation() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAlias() {
            this.alias_ = getDefaultInstance().getAlias();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAvg(Avg avg) {
            avg.getClass();
            if (this.operatorCase_ == 3 && this.operator_ != Avg.getDefaultInstance()) {
                this.operator_ = ((Avg.IL1Iii) Avg.newBuilder((Avg) this.operator_).mergeFrom((GeneratedMessageLite) avg)).buildPartial();
            } else {
                this.operator_ = avg;
            }
            this.operatorCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeCount(Count count) {
            count.getClass();
            if (this.operatorCase_ == 1 && this.operator_ != Count.getDefaultInstance()) {
                this.operator_ = ((Count.IL1Iii) Count.newBuilder((Count) this.operator_).mergeFrom((GeneratedMessageLite) count)).buildPartial();
            } else {
                this.operator_ = count;
            }
            this.operatorCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSum(Sum sum) {
            sum.getClass();
            if (this.operatorCase_ == 2 && this.operator_ != Sum.getDefaultInstance()) {
                this.operator_ = ((Sum.IL1Iii) Sum.newBuilder((Sum) this.operator_).mergeFrom((GeneratedMessageLite) sum)).buildPartial();
            } else {
                this.operator_ = sum;
            }
            this.operatorCase_ = 2;
        }

        public static Aggregation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Aggregation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAlias(String str) {
            str.getClass();
            this.alias_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAliasBytes(ByteString byteString) {
            com.google.protobuf.IL1Iii.checkByteStringIsUtf8(byteString);
            this.alias_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAvg(Avg avg) {
            avg.getClass();
            this.operator_ = avg;
            this.operatorCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCount(Count count) {
            count.getClass();
            this.operator_ = count;
            this.operatorCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSum(Sum sum) {
            sum.getClass();
            this.operator_ = sum;
            this.operatorCase_ = 2;
        }

        public static Aggregation parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Aggregation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static Aggregation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Aggregation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Aggregation parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Aggregation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static Aggregation parseFrom(InputStream inputStream) throws IOException {
            return (Aggregation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Aggregation parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (Aggregation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static Aggregation parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (Aggregation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static Aggregation parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (Aggregation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class I1I extends GeneratedMessageLite.ILil implements iIlL1 {
        public /* synthetic */ I1I(IL1Iii iL1Iii) {
            this();
        }

        public I1I() {
            super(StructuredAggregationQuery.DEFAULT_INSTANCE);
        }
    }

    public interface ILil extends iIlL1 {
    }

    public enum QueryTypeCase {
        STRUCTURED_QUERY(1),
        QUERYTYPE_NOT_SET(0);

        private final int value;

        public static QueryTypeCase forNumber(int i) {
            if (i == 0) {
                return QUERYTYPE_NOT_SET;
            }
            if (i != 1) {
                return null;
            }
            return STRUCTURED_QUERY;
        }

        @Deprecated
        public static QueryTypeCase valueOf(int i) {
            return forNumber(i);
        }

        public int getNumber() {
            return this.value;
        }

        QueryTypeCase(int i) {
            this.value = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAggregations(Aggregation aggregation) {
        aggregation.getClass();
        ensureAggregationsIsMutable();
        this.aggregations_.add(aggregation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearQueryType() {
        this.queryTypeCase_ = 0;
        this.queryType_ = null;
    }

    public static I1I newBuilder() {
        return (I1I) DEFAULT_INSTANCE.createBuilder();
    }

    public static StructuredAggregationQuery parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (StructuredAggregationQuery) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StructuredAggregationQuery parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (StructuredAggregationQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Li1l i1i;
        IL1Iii iL1Iii = null;
        switch (IL1Iii.f27297IL1Iii[methodToInvoke.ordinal()]) {
            case 1:
                return new StructuredAggregationQuery();
            case 2:
                return new I1I(iL1Iii);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0003\u0002\u0000\u0001\u0000\u0001<\u0000\u0003\u001b", new Object[]{"queryType_", "queryTypeCase_", StructuredQuery.class, "aggregations_", Aggregation.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Li1l li1l = PARSER;
                if (li1l != null) {
                    return li1l;
                }
                synchronized (StructuredAggregationQuery.class) {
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
        public static final /* synthetic */ int[] f27297IL1Iii;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f27297IL1Iii = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27297IL1Iii[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27297IL1Iii[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27297IL1Iii[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27297IL1Iii[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f27297IL1Iii[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f27297IL1Iii[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        StructuredAggregationQuery structuredAggregationQuery = new StructuredAggregationQuery();
        DEFAULT_INSTANCE = structuredAggregationQuery;
        GeneratedMessageLite.registerDefaultInstance(StructuredAggregationQuery.class, structuredAggregationQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStructuredQuery() {
        if (this.queryTypeCase_ == 1) {
            this.queryTypeCase_ = 0;
            this.queryType_ = null;
        }
    }

    private void ensureAggregationsIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.aggregations_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.aggregations_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    public static StructuredAggregationQuery getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static I1I newBuilder(StructuredAggregationQuery structuredAggregationQuery) {
        return (I1I) DEFAULT_INSTANCE.createBuilder(structuredAggregationQuery);
    }

    public static StructuredAggregationQuery parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (StructuredAggregationQuery) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static StructuredAggregationQuery parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (StructuredAggregationQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
    }

    public static Li1l parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public Aggregation getAggregations(int i) {
        return (Aggregation) this.aggregations_.get(i);
    }

    public int getAggregationsCount() {
        return this.aggregations_.size();
    }

    public List<Aggregation> getAggregationsList() {
        return this.aggregations_;
    }

    public ILil getAggregationsOrBuilder(int i) {
        return (ILil) this.aggregations_.get(i);
    }

    public List<? extends ILil> getAggregationsOrBuilderList() {
        return this.aggregations_;
    }

    public QueryTypeCase getQueryTypeCase() {
        return QueryTypeCase.forNumber(this.queryTypeCase_);
    }

    public StructuredQuery getStructuredQuery() {
        return this.queryTypeCase_ == 1 ? (StructuredQuery) this.queryType_ : StructuredQuery.getDefaultInstance();
    }

    public boolean hasStructuredQuery() {
        return this.queryTypeCase_ == 1;
    }

    private StructuredAggregationQuery() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAggregations(Iterable<? extends Aggregation> iterable) {
        ensureAggregationsIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.aggregations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAggregations() {
        this.aggregations_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStructuredQuery(StructuredQuery structuredQuery) {
        structuredQuery.getClass();
        if (this.queryTypeCase_ == 1 && this.queryType_ != StructuredQuery.getDefaultInstance()) {
            this.queryType_ = ((StructuredQuery.ILil) StructuredQuery.newBuilder((StructuredQuery) this.queryType_).mergeFrom((GeneratedMessageLite) structuredQuery)).buildPartial();
        } else {
            this.queryType_ = structuredQuery;
        }
        this.queryTypeCase_ = 1;
    }

    public static StructuredAggregationQuery parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (StructuredAggregationQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAggregations(int i) {
        ensureAggregationsIsMutable();
        this.aggregations_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAggregations(int i, Aggregation aggregation) {
        aggregation.getClass();
        ensureAggregationsIsMutable();
        this.aggregations_.set(i, aggregation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStructuredQuery(StructuredQuery structuredQuery) {
        structuredQuery.getClass();
        this.queryType_ = structuredQuery;
        this.queryTypeCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAggregations(int i, Aggregation aggregation) {
        aggregation.getClass();
        ensureAggregationsIsMutable();
        this.aggregations_.add(i, aggregation);
    }

    public static StructuredAggregationQuery parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (StructuredAggregationQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
    }

    public static StructuredAggregationQuery parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (StructuredAggregationQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static StructuredAggregationQuery parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (StructuredAggregationQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
    }

    public static StructuredAggregationQuery parseFrom(InputStream inputStream) throws IOException {
        return (StructuredAggregationQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StructuredAggregationQuery parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (StructuredAggregationQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static StructuredAggregationQuery parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
        return (StructuredAggregationQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
    }

    public static StructuredAggregationQuery parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
        return (StructuredAggregationQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
    }
}
