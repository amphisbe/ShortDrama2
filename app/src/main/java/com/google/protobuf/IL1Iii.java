package com.google.protobuf;

import com.google.protobuf.ByteString;
import com.google.protobuf.iil1;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IL1Iii implements iil1 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.protobuf.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static abstract class AbstractC0476IL1Iii implements iil1.IL1Iii {

        /* JADX INFO: renamed from: com.google.protobuf.IL1Iii$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public static final class C0477IL1Iii extends FilterInputStream {
            private int limit;

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.limit <= 0) {
                    return -1;
                }
                int i = super.read();
                if (i >= 0) {
                    this.limit--;
                }
                return i;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j) throws IOException {
                int iSkip = (int) super.skip(Math.min(j, this.limit));
                if (iSkip >= 0) {
                    this.limit -= iSkip;
                }
                return iSkip;
            }

            public C0477IL1Iii(InputStream inputStream, int i) {
                super(inputStream);
                this.limit = i;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() throws IOException {
                return Math.min(super.available(), this.limit);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                int i3 = this.limit;
                if (i3 <= 0) {
                    return -1;
                }
                int i4 = super.read(bArr, i, Math.min(i2, i3));
                if (i4 >= 0) {
                    this.limit -= i4;
                }
                return i4;
            }
        }

        @Deprecated
        public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
            addAll((Iterable) iterable, (List) collection);
        }

        @Override // com.google.protobuf.iil1.IL1Iii
        public abstract /* synthetic */ iil1 build();

        @Override // com.google.protobuf.iil1.IL1Iii
        public abstract /* synthetic */ iil1 buildPartial();

        @Override // com.google.protobuf.iil1.IL1Iii
        public abstract /* synthetic */ iil1.IL1Iii clear();

        @Override // 
        /* JADX INFO: renamed from: clone */
        public abstract AbstractC0476IL1Iii mo6973clone();

        @Override // com.google.protobuf.iil1.IL1Iii, com.google.protobuf.iIlL1
        public abstract /* synthetic */ iil1 getDefaultInstanceForType();

        public abstract AbstractC0476IL1Iii internalMergeFrom(IL1Iii iL1Iii);

        @Override // com.google.protobuf.iil1.IL1Iii, com.google.protobuf.iIlL1
        public abstract /* synthetic */ boolean isInitialized();

        @Override // com.google.protobuf.iil1.IL1Iii
        public boolean mergeDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            int i = inputStream.read();
            if (i == -1) {
                return false;
            }
            mergeFrom((InputStream) new C0477IL1Iii(inputStream, AbstractC2082ILl.readRawVarint32(i, inputStream)), i1l11l);
            return true;
        }

        @Override // com.google.protobuf.iil1.IL1Iii
        public abstract AbstractC0476IL1Iii mergeFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException;

        public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
            l1Lll.checkNotNull(iterable);
            if (!(iterable instanceof iI1LI)) {
                if (iterable instanceof llI11I) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    addAllCheckingNulls(iterable, list);
                    return;
                }
            }
            List<?> underlyingElements = ((iI1LI) iterable).getUnderlyingElements();
            iI1LI ii1li = (iI1LI) list;
            int size = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (ii1li.size() - size) + " is null.";
                    for (int size2 = ii1li.size() - 1; size2 >= size; size2--) {
                        ii1li.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof ByteString) {
                    ii1li.add((ByteString) obj);
                } else {
                    ii1li.add((String) obj);
                }
            }
        }

        private static <T> void addAllCheckingNulls(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T t : iterable) {
                if (t == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t);
            }
        }

        private String getReadingExceptionMessage(String str) {
            return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
        }

        public static UninitializedMessageException newUninitializedMessageException(iil1 iil1Var) {
            return new UninitializedMessageException(iil1Var);
        }

        @Override // com.google.protobuf.iil1.IL1Iii
        public boolean mergeDelimitedFrom(InputStream inputStream) throws IOException {
            return mergeDelimitedFrom(inputStream, I1L11L.getEmptyRegistry());
        }

        @Override // com.google.protobuf.iil1.IL1Iii
        public AbstractC0476IL1Iii mergeFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return mergeFrom(abstractC2082ILl, I1L11L.getEmptyRegistry());
        }

        @Override // com.google.protobuf.iil1.IL1Iii
        public AbstractC0476IL1Iii mergeFrom(ByteString byteString) throws InvalidProtocolBufferException {
            try {
                AbstractC2082ILl abstractC2082ILlNewCodedInput = byteString.newCodedInput();
                mergeFrom(abstractC2082ILlNewCodedInput);
                abstractC2082ILlNewCodedInput.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e2);
            }
        }

        @Override // com.google.protobuf.iil1.IL1Iii
        public AbstractC0476IL1Iii mergeFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            try {
                AbstractC2082ILl abstractC2082ILlNewCodedInput = byteString.newCodedInput();
                mergeFrom(abstractC2082ILlNewCodedInput, i1l11l);
                abstractC2082ILlNewCodedInput.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("ByteString"), e2);
            }
        }

        @Override // com.google.protobuf.iil1.IL1Iii
        public AbstractC0476IL1Iii mergeFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return mergeFrom(bArr, 0, bArr.length);
        }

        @Override // com.google.protobuf.iil1.IL1Iii
        public AbstractC0476IL1Iii mergeFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
            try {
                AbstractC2082ILl abstractC2082ILlNewInstance = AbstractC2082ILl.newInstance(bArr, i, i2);
                mergeFrom(abstractC2082ILlNewInstance);
                abstractC2082ILlNewInstance.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e2);
            }
        }

        @Override // com.google.protobuf.iil1.IL1Iii
        public AbstractC0476IL1Iii mergeFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return mergeFrom(bArr, 0, bArr.length, i1l11l);
        }

        @Override // com.google.protobuf.iil1.IL1Iii
        public AbstractC0476IL1Iii mergeFrom(byte[] bArr, int i, int i2, I1L11L i1l11l) throws InvalidProtocolBufferException {
            try {
                AbstractC2082ILl abstractC2082ILlNewInstance = AbstractC2082ILl.newInstance(bArr, i, i2);
                mergeFrom(abstractC2082ILlNewInstance, i1l11l);
                abstractC2082ILlNewInstance.checkLastTagWas(0);
                return this;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(getReadingExceptionMessage("byte array"), e2);
            }
        }

        @Override // com.google.protobuf.iil1.IL1Iii
        public AbstractC0476IL1Iii mergeFrom(InputStream inputStream) throws IOException {
            AbstractC2082ILl abstractC2082ILlNewInstance = AbstractC2082ILl.newInstance(inputStream);
            mergeFrom(abstractC2082ILlNewInstance);
            abstractC2082ILlNewInstance.checkLastTagWas(0);
            return this;
        }

        @Override // com.google.protobuf.iil1.IL1Iii
        public AbstractC0476IL1Iii mergeFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            AbstractC2082ILl abstractC2082ILlNewInstance = AbstractC2082ILl.newInstance(inputStream);
            mergeFrom(abstractC2082ILlNewInstance, i1l11l);
            abstractC2082ILlNewInstance.checkLastTagWas(0);
            return this;
        }

        @Override // com.google.protobuf.iil1.IL1Iii
        public AbstractC0476IL1Iii mergeFrom(iil1 iil1Var) {
            if (getDefaultInstanceForType().getClass().isInstance(iil1Var)) {
                return internalMergeFrom((IL1Iii) iil1Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        AbstractC0476IL1Iii.addAll((Iterable) iterable, (List) collection);
    }

    @Override // com.google.protobuf.iil1, com.google.protobuf.iIlL1
    public abstract /* synthetic */ iil1 getDefaultInstanceForType();

    @Override // com.google.protobuf.iil1
    public abstract /* synthetic */ Li1l getParserForType();

    @Override // com.google.protobuf.iil1
    public abstract /* synthetic */ int getSerializedSize();

    public int getSerializedSize(LllI11 lllI11) {
        int memoizedSerializedSize = getMemoizedSerializedSize();
        if (memoizedSerializedSize != -1) {
            return memoizedSerializedSize;
        }
        int serializedSize = lllI11.getSerializedSize(this);
        setMemoizedSerializedSize(serializedSize);
        return serializedSize;
    }

    @Override // com.google.protobuf.iil1, com.google.protobuf.iIlL1
    public abstract /* synthetic */ boolean isInitialized();

    @Override // com.google.protobuf.iil1
    public abstract /* synthetic */ iil1.IL1Iii newBuilderForType();

    @Override // com.google.protobuf.iil1
    public abstract /* synthetic */ iil1.IL1Iii toBuilder();

    @Override // com.google.protobuf.iil1
    public abstract /* synthetic */ void writeTo(CodedOutputStream codedOutputStream) throws IOException;

    @Override // com.google.protobuf.iil1
    public void writeTo(OutputStream outputStream) throws IOException {
        CodedOutputStream codedOutputStreamNewInstance = CodedOutputStream.newInstance(outputStream, CodedOutputStream.computePreferredBufferSize(getSerializedSize()));
        writeTo(codedOutputStreamNewInstance);
        codedOutputStreamNewInstance.flush();
    }

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        AbstractC0476IL1Iii.addAll((Iterable) iterable, (List) list);
    }

    private String getSerializingExceptionMessage(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public int getMemoizedSerializedSize() {
        throw new UnsupportedOperationException();
    }

    public UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException(this);
    }

    public void setMemoizedSerializedSize(int i) {
        throw new UnsupportedOperationException();
    }

    public static void checkByteStringIsUtf8(ByteString byteString) throws IllegalArgumentException {
        if (byteString.isValidUtf8()) {
        } else {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    @Override // com.google.protobuf.iil1
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            CodedOutputStream codedOutputStreamNewInstance = CodedOutputStream.newInstance(bArr);
            writeTo(codedOutputStreamNewInstance);
            codedOutputStreamNewInstance.checkNoSpaceLeft();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("byte array"), e);
        }
    }

    @Override // com.google.protobuf.iil1
    public ByteString toByteString() {
        try {
            ByteString.L11I l11iNewCodedBuilder = ByteString.newCodedBuilder(getSerializedSize());
            writeTo(l11iNewCodedBuilder.getCodedOutput());
            return l11iNewCodedBuilder.build();
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("ByteString"), e);
        }
    }

    @Override // com.google.protobuf.iil1
    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        CodedOutputStream codedOutputStreamNewInstance = CodedOutputStream.newInstance(outputStream, CodedOutputStream.computePreferredBufferSize(CodedOutputStream.computeUInt32SizeNoTag(serializedSize) + serializedSize));
        codedOutputStreamNewInstance.writeUInt32NoTag(serializedSize);
        writeTo(codedOutputStreamNewInstance);
        codedOutputStreamNewInstance.flush();
    }
}
