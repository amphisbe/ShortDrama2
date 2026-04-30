package com.google.apphosting.datastore.testing;

import com.google.apphosting.datastore.testing.DatastoreTestTrace$StatusProto;
import com.google.firestore.v1.BatchGetDocumentsRequest;
import com.google.firestore.v1.BatchGetDocumentsResponse;
import com.google.firestore.v1.BeginTransactionRequest;
import com.google.firestore.v1.BeginTransactionResponse;
import com.google.firestore.v1.CommitRequest;
import com.google.firestore.v1.CommitResponse;
import com.google.firestore.v1.CreateDocumentRequest;
import com.google.firestore.v1.DeleteDocumentRequest;
import com.google.firestore.v1.Document;
import com.google.firestore.v1.GetDocumentRequest;
import com.google.firestore.v1.ListCollectionIdsRequest;
import com.google.firestore.v1.ListCollectionIdsResponse;
import com.google.firestore.v1.ListDocumentsRequest;
import com.google.firestore.v1.ListDocumentsResponse;
import com.google.firestore.v1.ListenRequest;
import com.google.firestore.v1.ListenResponse;
import com.google.firestore.v1.RollbackRequest;
import com.google.firestore.v1.RunQueryRequest;
import com.google.firestore.v1.RunQueryResponse;
import com.google.firestore.v1.UpdateDocumentRequest;
import com.google.protobuf.AbstractC2082ILl;
import com.google.protobuf.ByteString;
import com.google.protobuf.Empty;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class DatastoreTestTrace$FirestoreV1Action extends GeneratedMessageLite implements iIlL1 {
    public static final int BATCH_GET_DOCUMENTS_FIELD_NUMBER = 10;
    public static final int BEGIN_TRANSACTION_FIELD_NUMBER = 6;
    public static final int COMMIT_FIELD_NUMBER = 7;
    public static final int CREATE_DOCUMENT_FIELD_NUMBER = 3;
    public static final int DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER = 202;
    private static final DatastoreTestTrace$FirestoreV1Action DEFAULT_INSTANCE;
    public static final int DELETE_DOCUMENT_FIELD_NUMBER = 5;
    public static final int GET_DOCUMENT_FIELD_NUMBER = 1;
    public static final int LISTEN_FIELD_NUMBER = 12;
    public static final int LIST_COLLECTION_IDS_FIELD_NUMBER = 9;
    public static final int LIST_DOCUMENTS_FIELD_NUMBER = 2;
    public static final int MATCHING_DOCUMENTS_FIELD_NUMBER = 203;
    private static volatile Li1l PARSER = null;
    public static final int REMOVE_LISTEN_FIELD_NUMBER = 13;
    public static final int ROLLBACK_FIELD_NUMBER = 8;
    public static final int RUN_QUERY_FIELD_NUMBER = 11;
    public static final int STATUS_FIELD_NUMBER = 201;
    public static final int UPDATE_DOCUMENT_FIELD_NUMBER = 4;
    private Object action_;
    private int bitField0_;
    private RunQuery databaseContentsBeforeAction_;
    private DatastoreTestTrace$StatusProto status_;
    private int actionCase_ = 0;
    private l1Lll.InterfaceC2088il matchingDocuments_ = GeneratedMessageLite.emptyProtobufList();

    public enum ActionCase {
        GET_DOCUMENT(1),
        LIST_DOCUMENTS(2),
        CREATE_DOCUMENT(3),
        UPDATE_DOCUMENT(4),
        DELETE_DOCUMENT(5),
        BEGIN_TRANSACTION(6),
        COMMIT(7),
        ROLLBACK(8),
        LIST_COLLECTION_IDS(9),
        BATCH_GET_DOCUMENTS(10),
        RUN_QUERY(11),
        LISTEN(12),
        REMOVE_LISTEN(13),
        ACTION_NOT_SET(0);

        private final int value;

        @Deprecated
        public static ActionCase valueOf(int i) {
            return forNumber(i);
        }

        public int getNumber() {
            return this.value;
        }

        ActionCase(int i) {
            this.value = i;
        }

        public static ActionCase forNumber(int i) {
            switch (i) {
                case 0:
                    return ACTION_NOT_SET;
                case 1:
                    return GET_DOCUMENT;
                case 2:
                    return LIST_DOCUMENTS;
                case 3:
                    return CREATE_DOCUMENT;
                case 4:
                    return UPDATE_DOCUMENT;
                case 5:
                    return DELETE_DOCUMENT;
                case 6:
                    return BEGIN_TRANSACTION;
                case 7:
                    return COMMIT;
                case 8:
                    return ROLLBACK;
                case 9:
                    return LIST_COLLECTION_IDS;
                case 10:
                    return BATCH_GET_DOCUMENTS;
                case 11:
                    return RUN_QUERY;
                case 12:
                    return LISTEN;
                case 13:
                    return REMOVE_LISTEN;
                default:
                    return null;
            }
        }
    }

    public static final class BatchGetDocuments extends GeneratedMessageLite implements iIlL1 {
        private static final BatchGetDocuments DEFAULT_INSTANCE;
        private static volatile Li1l PARSER = null;
        public static final int REQUEST_FIELD_NUMBER = 1;
        public static final int RESPONSE_FIELD_NUMBER = 2;
        private int bitField0_;
        private BatchGetDocumentsRequest request_;
        private l1Lll.InterfaceC2088il response_ = GeneratedMessageLite.emptyProtobufList();

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
            public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(BatchGetDocuments.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addResponse(BatchGetDocumentsResponse batchGetDocumentsResponse) {
            batchGetDocumentsResponse.getClass();
            ensureResponseIsMutable();
            this.response_.add(batchGetDocumentsResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequest() {
            this.request_ = null;
            this.bitField0_ &= -2;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static BatchGetDocuments parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (BatchGetDocuments) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static BatchGetDocuments parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (BatchGetDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            LLii1I.IL1Iii iL1Iii = null;
            switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new BatchGetDocuments();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"bitField0_", "request_", "response_", BatchGetDocumentsResponse.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (BatchGetDocuments.class) {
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
            BatchGetDocuments batchGetDocuments = new BatchGetDocuments();
            DEFAULT_INSTANCE = batchGetDocuments;
            GeneratedMessageLite.registerDefaultInstance(BatchGetDocuments.class, batchGetDocuments);
        }

        private void ensureResponseIsMutable() {
            l1Lll.InterfaceC2088il interfaceC2088il = this.response_;
            if (interfaceC2088il.isModifiable()) {
                return;
            }
            this.response_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
        }

        public static BatchGetDocuments getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(BatchGetDocuments batchGetDocuments) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(batchGetDocuments);
        }

        public static BatchGetDocuments parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (BatchGetDocuments) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static BatchGetDocuments parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (BatchGetDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public BatchGetDocumentsRequest getRequest() {
            BatchGetDocumentsRequest batchGetDocumentsRequest = this.request_;
            return batchGetDocumentsRequest == null ? BatchGetDocumentsRequest.getDefaultInstance() : batchGetDocumentsRequest;
        }

        public BatchGetDocumentsResponse getResponse(int i) {
            return (BatchGetDocumentsResponse) this.response_.get(i);
        }

        public int getResponseCount() {
            return this.response_.size();
        }

        public List<BatchGetDocumentsResponse> getResponseList() {
            return this.response_;
        }

        public com.google.firestore.v1.IL1Iii getResponseOrBuilder(int i) {
            return (com.google.firestore.v1.IL1Iii) this.response_.get(i);
        }

        public List<? extends com.google.firestore.v1.IL1Iii> getResponseOrBuilderList() {
            return this.response_;
        }

        public boolean hasRequest() {
            return (this.bitField0_ & 1) != 0;
        }

        private BatchGetDocuments() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllResponse(Iterable<? extends BatchGetDocumentsResponse> iterable) {
            ensureResponseIsMutable();
            com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.response_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResponse() {
            this.response_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRequest(BatchGetDocumentsRequest batchGetDocumentsRequest) {
            batchGetDocumentsRequest.getClass();
            BatchGetDocumentsRequest batchGetDocumentsRequest2 = this.request_;
            if (batchGetDocumentsRequest2 != null && batchGetDocumentsRequest2 != BatchGetDocumentsRequest.getDefaultInstance()) {
                this.request_ = (BatchGetDocumentsRequest) ((BatchGetDocumentsRequest.ILil) BatchGetDocumentsRequest.newBuilder(this.request_).mergeFrom((GeneratedMessageLite) batchGetDocumentsRequest)).buildPartial();
            } else {
                this.request_ = batchGetDocumentsRequest;
            }
            this.bitField0_ |= 1;
        }

        public static BatchGetDocuments parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (BatchGetDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeResponse(int i) {
            ensureResponseIsMutable();
            this.response_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequest(BatchGetDocumentsRequest batchGetDocumentsRequest) {
            batchGetDocumentsRequest.getClass();
            this.request_ = batchGetDocumentsRequest;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponse(int i, BatchGetDocumentsResponse batchGetDocumentsResponse) {
            batchGetDocumentsResponse.getClass();
            ensureResponseIsMutable();
            this.response_.set(i, batchGetDocumentsResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addResponse(int i, BatchGetDocumentsResponse batchGetDocumentsResponse) {
            batchGetDocumentsResponse.getClass();
            ensureResponseIsMutable();
            this.response_.add(i, batchGetDocumentsResponse);
        }

        public static BatchGetDocuments parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (BatchGetDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static BatchGetDocuments parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (BatchGetDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static BatchGetDocuments parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (BatchGetDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static BatchGetDocuments parseFrom(InputStream inputStream) throws IOException {
            return (BatchGetDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static BatchGetDocuments parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (BatchGetDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static BatchGetDocuments parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (BatchGetDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static BatchGetDocuments parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (BatchGetDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class BeginTransaction extends GeneratedMessageLite implements iIlL1 {
        private static final BeginTransaction DEFAULT_INSTANCE;
        private static volatile Li1l PARSER = null;
        public static final int REQUEST_FIELD_NUMBER = 1;
        public static final int RESPONSE_FIELD_NUMBER = 2;
        private int bitField0_;
        private BeginTransactionRequest request_;
        private BeginTransactionResponse response_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
            public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(BeginTransaction.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequest() {
            this.request_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResponse() {
            this.response_ = null;
            this.bitField0_ &= -3;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static BeginTransaction parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (BeginTransaction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static BeginTransaction parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (BeginTransaction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            LLii1I.IL1Iii iL1Iii = null;
            switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new BeginTransaction();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (BeginTransaction.class) {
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
            BeginTransaction beginTransaction = new BeginTransaction();
            DEFAULT_INSTANCE = beginTransaction;
            GeneratedMessageLite.registerDefaultInstance(BeginTransaction.class, beginTransaction);
        }

        public static BeginTransaction getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(BeginTransaction beginTransaction) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(beginTransaction);
        }

        public static BeginTransaction parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (BeginTransaction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static BeginTransaction parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (BeginTransaction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public BeginTransactionRequest getRequest() {
            BeginTransactionRequest beginTransactionRequest = this.request_;
            return beginTransactionRequest == null ? BeginTransactionRequest.getDefaultInstance() : beginTransactionRequest;
        }

        public BeginTransactionResponse getResponse() {
            BeginTransactionResponse beginTransactionResponse = this.response_;
            return beginTransactionResponse == null ? BeginTransactionResponse.getDefaultInstance() : beginTransactionResponse;
        }

        public boolean hasRequest() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean hasResponse() {
            return (this.bitField0_ & 2) != 0;
        }

        private BeginTransaction() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRequest(BeginTransactionRequest beginTransactionRequest) {
            beginTransactionRequest.getClass();
            BeginTransactionRequest beginTransactionRequest2 = this.request_;
            if (beginTransactionRequest2 != null && beginTransactionRequest2 != BeginTransactionRequest.getDefaultInstance()) {
                this.request_ = (BeginTransactionRequest) ((BeginTransactionRequest.ILil) BeginTransactionRequest.newBuilder(this.request_).mergeFrom((GeneratedMessageLite) beginTransactionRequest)).buildPartial();
            } else {
                this.request_ = beginTransactionRequest;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeResponse(BeginTransactionResponse beginTransactionResponse) {
            beginTransactionResponse.getClass();
            BeginTransactionResponse beginTransactionResponse2 = this.response_;
            if (beginTransactionResponse2 != null && beginTransactionResponse2 != BeginTransactionResponse.getDefaultInstance()) {
                this.response_ = (BeginTransactionResponse) ((BeginTransactionResponse.ILil) BeginTransactionResponse.newBuilder(this.response_).mergeFrom((GeneratedMessageLite) beginTransactionResponse)).buildPartial();
            } else {
                this.response_ = beginTransactionResponse;
            }
            this.bitField0_ |= 2;
        }

        public static BeginTransaction parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (BeginTransaction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequest(BeginTransactionRequest beginTransactionRequest) {
            beginTransactionRequest.getClass();
            this.request_ = beginTransactionRequest;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponse(BeginTransactionResponse beginTransactionResponse) {
            beginTransactionResponse.getClass();
            this.response_ = beginTransactionResponse;
            this.bitField0_ |= 2;
        }

        public static BeginTransaction parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (BeginTransaction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static BeginTransaction parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (BeginTransaction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static BeginTransaction parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (BeginTransaction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static BeginTransaction parseFrom(InputStream inputStream) throws IOException {
            return (BeginTransaction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static BeginTransaction parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (BeginTransaction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static BeginTransaction parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (BeginTransaction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static BeginTransaction parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (BeginTransaction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class Commit extends GeneratedMessageLite implements iIlL1 {
        private static final Commit DEFAULT_INSTANCE;
        private static volatile Li1l PARSER = null;
        public static final int REQUEST_FIELD_NUMBER = 1;
        public static final int RESPONSE_FIELD_NUMBER = 2;
        private int bitField0_;
        private CommitRequest request_;
        private CommitResponse response_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
            public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(Commit.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequest() {
            this.request_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResponse() {
            this.response_ = null;
            this.bitField0_ &= -3;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static Commit parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Commit) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Commit parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Commit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            LLii1I.IL1Iii iL1Iii = null;
            switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new Commit();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (Commit.class) {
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
            Commit commit = new Commit();
            DEFAULT_INSTANCE = commit;
            GeneratedMessageLite.registerDefaultInstance(Commit.class, commit);
        }

        public static Commit getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(Commit commit) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(commit);
        }

        public static Commit parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (Commit) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static Commit parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Commit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public CommitRequest getRequest() {
            CommitRequest commitRequest = this.request_;
            return commitRequest == null ? CommitRequest.getDefaultInstance() : commitRequest;
        }

        public CommitResponse getResponse() {
            CommitResponse commitResponse = this.response_;
            return commitResponse == null ? CommitResponse.getDefaultInstance() : commitResponse;
        }

        public boolean hasRequest() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean hasResponse() {
            return (this.bitField0_ & 2) != 0;
        }

        private Commit() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRequest(CommitRequest commitRequest) {
            commitRequest.getClass();
            CommitRequest commitRequest2 = this.request_;
            if (commitRequest2 != null && commitRequest2 != CommitRequest.getDefaultInstance()) {
                this.request_ = (CommitRequest) ((CommitRequest.ILil) CommitRequest.newBuilder(this.request_).mergeFrom((GeneratedMessageLite) commitRequest)).buildPartial();
            } else {
                this.request_ = commitRequest;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeResponse(CommitResponse commitResponse) {
            commitResponse.getClass();
            CommitResponse commitResponse2 = this.response_;
            if (commitResponse2 != null && commitResponse2 != CommitResponse.getDefaultInstance()) {
                this.response_ = (CommitResponse) ((CommitResponse.ILil) CommitResponse.newBuilder(this.response_).mergeFrom((GeneratedMessageLite) commitResponse)).buildPartial();
            } else {
                this.response_ = commitResponse;
            }
            this.bitField0_ |= 2;
        }

        public static Commit parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Commit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequest(CommitRequest commitRequest) {
            commitRequest.getClass();
            this.request_ = commitRequest;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponse(CommitResponse commitResponse) {
            commitResponse.getClass();
            this.response_ = commitResponse;
            this.bitField0_ |= 2;
        }

        public static Commit parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Commit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static Commit parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Commit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Commit parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Commit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static Commit parseFrom(InputStream inputStream) throws IOException {
            return (Commit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Commit parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (Commit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static Commit parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (Commit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static Commit parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (Commit) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class CreateDocument extends GeneratedMessageLite implements iIlL1 {
        private static final CreateDocument DEFAULT_INSTANCE;
        private static volatile Li1l PARSER = null;
        public static final int REQUEST_FIELD_NUMBER = 1;
        public static final int RESPONSE_FIELD_NUMBER = 2;
        private int bitField0_;
        private CreateDocumentRequest request_;
        private Document response_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
            public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(CreateDocument.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequest() {
            this.request_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResponse() {
            this.response_ = null;
            this.bitField0_ &= -3;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static CreateDocument parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CreateDocument) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CreateDocument parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CreateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            LLii1I.IL1Iii iL1Iii = null;
            switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new CreateDocument();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (CreateDocument.class) {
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
            CreateDocument createDocument = new CreateDocument();
            DEFAULT_INSTANCE = createDocument;
            GeneratedMessageLite.registerDefaultInstance(CreateDocument.class, createDocument);
        }

        public static CreateDocument getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(CreateDocument createDocument) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(createDocument);
        }

        public static CreateDocument parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (CreateDocument) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static CreateDocument parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (CreateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public CreateDocumentRequest getRequest() {
            CreateDocumentRequest createDocumentRequest = this.request_;
            return createDocumentRequest == null ? CreateDocumentRequest.getDefaultInstance() : createDocumentRequest;
        }

        public Document getResponse() {
            Document document = this.response_;
            return document == null ? Document.getDefaultInstance() : document;
        }

        public boolean hasRequest() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean hasResponse() {
            return (this.bitField0_ & 2) != 0;
        }

        private CreateDocument() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRequest(CreateDocumentRequest createDocumentRequest) {
            createDocumentRequest.getClass();
            CreateDocumentRequest createDocumentRequest2 = this.request_;
            if (createDocumentRequest2 != null && createDocumentRequest2 != CreateDocumentRequest.getDefaultInstance()) {
                this.request_ = (CreateDocumentRequest) ((CreateDocumentRequest.ILil) CreateDocumentRequest.newBuilder(this.request_).mergeFrom((GeneratedMessageLite) createDocumentRequest)).buildPartial();
            } else {
                this.request_ = createDocumentRequest;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeResponse(Document document) {
            document.getClass();
            Document document2 = this.response_;
            if (document2 != null && document2 != Document.getDefaultInstance()) {
                this.response_ = (Document) ((Document.ILil) Document.newBuilder(this.response_).mergeFrom((GeneratedMessageLite) document)).buildPartial();
            } else {
                this.response_ = document;
            }
            this.bitField0_ |= 2;
        }

        public static CreateDocument parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CreateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequest(CreateDocumentRequest createDocumentRequest) {
            createDocumentRequest.getClass();
            this.request_ = createDocumentRequest;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponse(Document document) {
            document.getClass();
            this.response_ = document;
            this.bitField0_ |= 2;
        }

        public static CreateDocument parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (CreateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static CreateDocument parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CreateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CreateDocument parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (CreateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static CreateDocument parseFrom(InputStream inputStream) throws IOException {
            return (CreateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CreateDocument parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (CreateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static CreateDocument parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (CreateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static CreateDocument parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (CreateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class DeleteDocument extends GeneratedMessageLite implements iIlL1 {
        private static final DeleteDocument DEFAULT_INSTANCE;
        private static volatile Li1l PARSER = null;
        public static final int REQUEST_FIELD_NUMBER = 1;
        public static final int RESPONSE_FIELD_NUMBER = 2;
        private int bitField0_;
        private DeleteDocumentRequest request_;
        private Empty response_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
            public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(DeleteDocument.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequest() {
            this.request_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResponse() {
            this.response_ = null;
            this.bitField0_ &= -3;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static DeleteDocument parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DeleteDocument) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DeleteDocument parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DeleteDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            LLii1I.IL1Iii iL1Iii = null;
            switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new DeleteDocument();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (DeleteDocument.class) {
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
            DeleteDocument deleteDocument = new DeleteDocument();
            DEFAULT_INSTANCE = deleteDocument;
            GeneratedMessageLite.registerDefaultInstance(DeleteDocument.class, deleteDocument);
        }

        public static DeleteDocument getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(DeleteDocument deleteDocument) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(deleteDocument);
        }

        public static DeleteDocument parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (DeleteDocument) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static DeleteDocument parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (DeleteDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public DeleteDocumentRequest getRequest() {
            DeleteDocumentRequest deleteDocumentRequest = this.request_;
            return deleteDocumentRequest == null ? DeleteDocumentRequest.getDefaultInstance() : deleteDocumentRequest;
        }

        public Empty getResponse() {
            Empty empty = this.response_;
            return empty == null ? Empty.getDefaultInstance() : empty;
        }

        public boolean hasRequest() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean hasResponse() {
            return (this.bitField0_ & 2) != 0;
        }

        private DeleteDocument() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRequest(DeleteDocumentRequest deleteDocumentRequest) {
            deleteDocumentRequest.getClass();
            DeleteDocumentRequest deleteDocumentRequest2 = this.request_;
            if (deleteDocumentRequest2 != null && deleteDocumentRequest2 != DeleteDocumentRequest.getDefaultInstance()) {
                this.request_ = (DeleteDocumentRequest) ((DeleteDocumentRequest.ILil) DeleteDocumentRequest.newBuilder(this.request_).mergeFrom((GeneratedMessageLite) deleteDocumentRequest)).buildPartial();
            } else {
                this.request_ = deleteDocumentRequest;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeResponse(Empty empty) {
            empty.getClass();
            Empty empty2 = this.response_;
            if (empty2 != null && empty2 != Empty.getDefaultInstance()) {
                this.response_ = (Empty) ((Empty.ILil) Empty.newBuilder(this.response_).mergeFrom((GeneratedMessageLite) empty)).buildPartial();
            } else {
                this.response_ = empty;
            }
            this.bitField0_ |= 2;
        }

        public static DeleteDocument parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DeleteDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequest(DeleteDocumentRequest deleteDocumentRequest) {
            deleteDocumentRequest.getClass();
            this.request_ = deleteDocumentRequest;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponse(Empty empty) {
            empty.getClass();
            this.response_ = empty;
            this.bitField0_ |= 2;
        }

        public static DeleteDocument parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (DeleteDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static DeleteDocument parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DeleteDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DeleteDocument parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (DeleteDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static DeleteDocument parseFrom(InputStream inputStream) throws IOException {
            return (DeleteDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DeleteDocument parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (DeleteDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static DeleteDocument parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (DeleteDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static DeleteDocument parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (DeleteDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class GetDocument extends GeneratedMessageLite implements iIlL1 {
        private static final GetDocument DEFAULT_INSTANCE;
        private static volatile Li1l PARSER = null;
        public static final int REQUEST_FIELD_NUMBER = 1;
        public static final int RESPONSE_FIELD_NUMBER = 2;
        private int bitField0_;
        private GetDocumentRequest request_;
        private Document response_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
            public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(GetDocument.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequest() {
            this.request_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResponse() {
            this.response_ = null;
            this.bitField0_ &= -3;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static GetDocument parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GetDocument) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GetDocument parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GetDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            LLii1I.IL1Iii iL1Iii = null;
            switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new GetDocument();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (GetDocument.class) {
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
            GetDocument getDocument = new GetDocument();
            DEFAULT_INSTANCE = getDocument;
            GeneratedMessageLite.registerDefaultInstance(GetDocument.class, getDocument);
        }

        public static GetDocument getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(GetDocument getDocument) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(getDocument);
        }

        public static GetDocument parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (GetDocument) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static GetDocument parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (GetDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public GetDocumentRequest getRequest() {
            GetDocumentRequest getDocumentRequest = this.request_;
            return getDocumentRequest == null ? GetDocumentRequest.getDefaultInstance() : getDocumentRequest;
        }

        public Document getResponse() {
            Document document = this.response_;
            return document == null ? Document.getDefaultInstance() : document;
        }

        public boolean hasRequest() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean hasResponse() {
            return (this.bitField0_ & 2) != 0;
        }

        private GetDocument() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRequest(GetDocumentRequest getDocumentRequest) {
            getDocumentRequest.getClass();
            GetDocumentRequest getDocumentRequest2 = this.request_;
            if (getDocumentRequest2 != null && getDocumentRequest2 != GetDocumentRequest.getDefaultInstance()) {
                this.request_ = (GetDocumentRequest) ((GetDocumentRequest.ILil) GetDocumentRequest.newBuilder(this.request_).mergeFrom((GeneratedMessageLite) getDocumentRequest)).buildPartial();
            } else {
                this.request_ = getDocumentRequest;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeResponse(Document document) {
            document.getClass();
            Document document2 = this.response_;
            if (document2 != null && document2 != Document.getDefaultInstance()) {
                this.response_ = (Document) ((Document.ILil) Document.newBuilder(this.response_).mergeFrom((GeneratedMessageLite) document)).buildPartial();
            } else {
                this.response_ = document;
            }
            this.bitField0_ |= 2;
        }

        public static GetDocument parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GetDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequest(GetDocumentRequest getDocumentRequest) {
            getDocumentRequest.getClass();
            this.request_ = getDocumentRequest;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponse(Document document) {
            document.getClass();
            this.response_ = document;
            this.bitField0_ |= 2;
        }

        public static GetDocument parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (GetDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static GetDocument parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GetDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GetDocument parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (GetDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static GetDocument parseFrom(InputStream inputStream) throws IOException {
            return (GetDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GetDocument parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (GetDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static GetDocument parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (GetDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static GetDocument parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (GetDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
        public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
            this();
        }

        public IL1Iii() {
            super(DatastoreTestTrace$FirestoreV1Action.DEFAULT_INSTANCE);
        }
    }

    public interface ILil extends iIlL1 {
    }

    public static final class ListCollectionIds extends GeneratedMessageLite implements iIlL1 {
        private static final ListCollectionIds DEFAULT_INSTANCE;
        private static volatile Li1l PARSER = null;
        public static final int REQUEST_FIELD_NUMBER = 1;
        public static final int RESPONSE_FIELD_NUMBER = 2;
        private int bitField0_;
        private ListCollectionIdsRequest request_;
        private ListCollectionIdsResponse response_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
            public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(ListCollectionIds.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequest() {
            this.request_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResponse() {
            this.response_ = null;
            this.bitField0_ &= -3;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static ListCollectionIds parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ListCollectionIds) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListCollectionIds parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ListCollectionIds) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            LLii1I.IL1Iii iL1Iii = null;
            switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new ListCollectionIds();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (ListCollectionIds.class) {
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
            ListCollectionIds listCollectionIds = new ListCollectionIds();
            DEFAULT_INSTANCE = listCollectionIds;
            GeneratedMessageLite.registerDefaultInstance(ListCollectionIds.class, listCollectionIds);
        }

        public static ListCollectionIds getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(ListCollectionIds listCollectionIds) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(listCollectionIds);
        }

        public static ListCollectionIds parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (ListCollectionIds) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static ListCollectionIds parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (ListCollectionIds) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public ListCollectionIdsRequest getRequest() {
            ListCollectionIdsRequest listCollectionIdsRequest = this.request_;
            return listCollectionIdsRequest == null ? ListCollectionIdsRequest.getDefaultInstance() : listCollectionIdsRequest;
        }

        public ListCollectionIdsResponse getResponse() {
            ListCollectionIdsResponse listCollectionIdsResponse = this.response_;
            return listCollectionIdsResponse == null ? ListCollectionIdsResponse.getDefaultInstance() : listCollectionIdsResponse;
        }

        public boolean hasRequest() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean hasResponse() {
            return (this.bitField0_ & 2) != 0;
        }

        private ListCollectionIds() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRequest(ListCollectionIdsRequest listCollectionIdsRequest) {
            listCollectionIdsRequest.getClass();
            ListCollectionIdsRequest listCollectionIdsRequest2 = this.request_;
            if (listCollectionIdsRequest2 != null && listCollectionIdsRequest2 != ListCollectionIdsRequest.getDefaultInstance()) {
                this.request_ = (ListCollectionIdsRequest) ((ListCollectionIdsRequest.ILil) ListCollectionIdsRequest.newBuilder(this.request_).mergeFrom((GeneratedMessageLite) listCollectionIdsRequest)).buildPartial();
            } else {
                this.request_ = listCollectionIdsRequest;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeResponse(ListCollectionIdsResponse listCollectionIdsResponse) {
            listCollectionIdsResponse.getClass();
            ListCollectionIdsResponse listCollectionIdsResponse2 = this.response_;
            if (listCollectionIdsResponse2 != null && listCollectionIdsResponse2 != ListCollectionIdsResponse.getDefaultInstance()) {
                this.response_ = (ListCollectionIdsResponse) ((ListCollectionIdsResponse.ILil) ListCollectionIdsResponse.newBuilder(this.response_).mergeFrom((GeneratedMessageLite) listCollectionIdsResponse)).buildPartial();
            } else {
                this.response_ = listCollectionIdsResponse;
            }
            this.bitField0_ |= 2;
        }

        public static ListCollectionIds parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ListCollectionIds) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequest(ListCollectionIdsRequest listCollectionIdsRequest) {
            listCollectionIdsRequest.getClass();
            this.request_ = listCollectionIdsRequest;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponse(ListCollectionIdsResponse listCollectionIdsResponse) {
            listCollectionIdsResponse.getClass();
            this.response_ = listCollectionIdsResponse;
            this.bitField0_ |= 2;
        }

        public static ListCollectionIds parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (ListCollectionIds) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static ListCollectionIds parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ListCollectionIds) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ListCollectionIds parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (ListCollectionIds) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static ListCollectionIds parseFrom(InputStream inputStream) throws IOException {
            return (ListCollectionIds) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListCollectionIds parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (ListCollectionIds) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static ListCollectionIds parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (ListCollectionIds) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static ListCollectionIds parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (ListCollectionIds) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class ListDocuments extends GeneratedMessageLite implements iIlL1 {
        private static final ListDocuments DEFAULT_INSTANCE;
        private static volatile Li1l PARSER = null;
        public static final int REQUEST_FIELD_NUMBER = 1;
        public static final int RESPONSE_FIELD_NUMBER = 2;
        private int bitField0_;
        private ListDocumentsRequest request_;
        private ListDocumentsResponse response_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
            public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(ListDocuments.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequest() {
            this.request_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResponse() {
            this.response_ = null;
            this.bitField0_ &= -3;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static ListDocuments parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ListDocuments) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListDocuments parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ListDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            LLii1I.IL1Iii iL1Iii = null;
            switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new ListDocuments();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (ListDocuments.class) {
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
            ListDocuments listDocuments = new ListDocuments();
            DEFAULT_INSTANCE = listDocuments;
            GeneratedMessageLite.registerDefaultInstance(ListDocuments.class, listDocuments);
        }

        public static ListDocuments getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(ListDocuments listDocuments) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(listDocuments);
        }

        public static ListDocuments parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (ListDocuments) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static ListDocuments parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (ListDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public ListDocumentsRequest getRequest() {
            ListDocumentsRequest listDocumentsRequest = this.request_;
            return listDocumentsRequest == null ? ListDocumentsRequest.getDefaultInstance() : listDocumentsRequest;
        }

        public ListDocumentsResponse getResponse() {
            ListDocumentsResponse listDocumentsResponse = this.response_;
            return listDocumentsResponse == null ? ListDocumentsResponse.getDefaultInstance() : listDocumentsResponse;
        }

        public boolean hasRequest() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean hasResponse() {
            return (this.bitField0_ & 2) != 0;
        }

        private ListDocuments() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRequest(ListDocumentsRequest listDocumentsRequest) {
            listDocumentsRequest.getClass();
            ListDocumentsRequest listDocumentsRequest2 = this.request_;
            if (listDocumentsRequest2 != null && listDocumentsRequest2 != ListDocumentsRequest.getDefaultInstance()) {
                this.request_ = (ListDocumentsRequest) ((ListDocumentsRequest.ILil) ListDocumentsRequest.newBuilder(this.request_).mergeFrom((GeneratedMessageLite) listDocumentsRequest)).buildPartial();
            } else {
                this.request_ = listDocumentsRequest;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeResponse(ListDocumentsResponse listDocumentsResponse) {
            listDocumentsResponse.getClass();
            ListDocumentsResponse listDocumentsResponse2 = this.response_;
            if (listDocumentsResponse2 != null && listDocumentsResponse2 != ListDocumentsResponse.getDefaultInstance()) {
                this.response_ = (ListDocumentsResponse) ((ListDocumentsResponse.ILil) ListDocumentsResponse.newBuilder(this.response_).mergeFrom((GeneratedMessageLite) listDocumentsResponse)).buildPartial();
            } else {
                this.response_ = listDocumentsResponse;
            }
            this.bitField0_ |= 2;
        }

        public static ListDocuments parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ListDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequest(ListDocumentsRequest listDocumentsRequest) {
            listDocumentsRequest.getClass();
            this.request_ = listDocumentsRequest;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponse(ListDocumentsResponse listDocumentsResponse) {
            listDocumentsResponse.getClass();
            this.response_ = listDocumentsResponse;
            this.bitField0_ |= 2;
        }

        public static ListDocuments parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (ListDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static ListDocuments parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ListDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ListDocuments parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (ListDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static ListDocuments parseFrom(InputStream inputStream) throws IOException {
            return (ListDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ListDocuments parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (ListDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static ListDocuments parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (ListDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static ListDocuments parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (ListDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class Listen extends GeneratedMessageLite implements iIlL1 {
        private static final Listen DEFAULT_INSTANCE;
        private static volatile Li1l PARSER = null;
        public static final int REQUEST_FIELD_NUMBER = 1;
        public static final int RESPONSE_FIELD_NUMBER = 2;
        private int bitField0_;
        private ListenRequest request_;
        private ListenResponse response_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
            public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(Listen.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequest() {
            this.request_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResponse() {
            this.response_ = null;
            this.bitField0_ &= -3;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static Listen parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Listen) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Listen parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Listen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            LLii1I.IL1Iii iL1Iii = null;
            switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new Listen();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (Listen.class) {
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
            Listen listen = new Listen();
            DEFAULT_INSTANCE = listen;
            GeneratedMessageLite.registerDefaultInstance(Listen.class, listen);
        }

        public static Listen getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(Listen listen) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(listen);
        }

        public static Listen parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (Listen) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static Listen parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Listen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public ListenRequest getRequest() {
            ListenRequest listenRequest = this.request_;
            return listenRequest == null ? ListenRequest.getDefaultInstance() : listenRequest;
        }

        public ListenResponse getResponse() {
            ListenResponse listenResponse = this.response_;
            return listenResponse == null ? ListenResponse.getDefaultInstance() : listenResponse;
        }

        public boolean hasRequest() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean hasResponse() {
            return (this.bitField0_ & 2) != 0;
        }

        private Listen() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRequest(ListenRequest listenRequest) {
            listenRequest.getClass();
            ListenRequest listenRequest2 = this.request_;
            if (listenRequest2 != null && listenRequest2 != ListenRequest.getDefaultInstance()) {
                this.request_ = (ListenRequest) ((ListenRequest.ILil) ListenRequest.newBuilder(this.request_).mergeFrom((GeneratedMessageLite) listenRequest)).buildPartial();
            } else {
                this.request_ = listenRequest;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeResponse(ListenResponse listenResponse) {
            listenResponse.getClass();
            ListenResponse listenResponse2 = this.response_;
            if (listenResponse2 != null && listenResponse2 != ListenResponse.getDefaultInstance()) {
                this.response_ = (ListenResponse) ((ListenResponse.ILil) ListenResponse.newBuilder(this.response_).mergeFrom((GeneratedMessageLite) listenResponse)).buildPartial();
            } else {
                this.response_ = listenResponse;
            }
            this.bitField0_ |= 2;
        }

        public static Listen parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Listen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequest(ListenRequest listenRequest) {
            listenRequest.getClass();
            this.request_ = listenRequest;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponse(ListenResponse listenResponse) {
            listenResponse.getClass();
            this.response_ = listenResponse;
            this.bitField0_ |= 2;
        }

        public static Listen parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Listen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static Listen parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Listen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Listen parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Listen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static Listen parseFrom(InputStream inputStream) throws IOException {
            return (Listen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Listen parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (Listen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static Listen parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (Listen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static Listen parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (Listen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class MatchingDocuments extends GeneratedMessageLite implements ILil {
        private static final MatchingDocuments DEFAULT_INSTANCE;
        public static final int LISTEN_RESPONSE_FIELD_NUMBER = 1;
        public static final int MATCHING_DOCUMENTS_FIELD_NUMBER = 2;
        private static volatile Li1l PARSER;
        private int bitField0_;
        private ListenResponse listenResponse_;
        private RunQueryResponse matchingDocuments_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements ILil {
            public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(MatchingDocuments.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearListenResponse() {
            this.listenResponse_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMatchingDocuments() {
            this.matchingDocuments_ = null;
            this.bitField0_ &= -3;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static MatchingDocuments parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MatchingDocuments) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MatchingDocuments parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MatchingDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            LLii1I.IL1Iii iL1Iii = null;
            switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new MatchingDocuments();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "listenResponse_", "matchingDocuments_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (MatchingDocuments.class) {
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
            MatchingDocuments matchingDocuments = new MatchingDocuments();
            DEFAULT_INSTANCE = matchingDocuments;
            GeneratedMessageLite.registerDefaultInstance(MatchingDocuments.class, matchingDocuments);
        }

        public static MatchingDocuments getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(MatchingDocuments matchingDocuments) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(matchingDocuments);
        }

        public static MatchingDocuments parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (MatchingDocuments) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static MatchingDocuments parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (MatchingDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public ListenResponse getListenResponse() {
            ListenResponse listenResponse = this.listenResponse_;
            return listenResponse == null ? ListenResponse.getDefaultInstance() : listenResponse;
        }

        public RunQueryResponse getMatchingDocuments() {
            RunQueryResponse runQueryResponse = this.matchingDocuments_;
            return runQueryResponse == null ? RunQueryResponse.getDefaultInstance() : runQueryResponse;
        }

        public boolean hasListenResponse() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean hasMatchingDocuments() {
            return (this.bitField0_ & 2) != 0;
        }

        private MatchingDocuments() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeListenResponse(ListenResponse listenResponse) {
            listenResponse.getClass();
            ListenResponse listenResponse2 = this.listenResponse_;
            if (listenResponse2 != null && listenResponse2 != ListenResponse.getDefaultInstance()) {
                this.listenResponse_ = (ListenResponse) ((ListenResponse.ILil) ListenResponse.newBuilder(this.listenResponse_).mergeFrom((GeneratedMessageLite) listenResponse)).buildPartial();
            } else {
                this.listenResponse_ = listenResponse;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeMatchingDocuments(RunQueryResponse runQueryResponse) {
            runQueryResponse.getClass();
            RunQueryResponse runQueryResponse2 = this.matchingDocuments_;
            if (runQueryResponse2 != null && runQueryResponse2 != RunQueryResponse.getDefaultInstance()) {
                this.matchingDocuments_ = (RunQueryResponse) ((RunQueryResponse.ILil) RunQueryResponse.newBuilder(this.matchingDocuments_).mergeFrom((GeneratedMessageLite) runQueryResponse)).buildPartial();
            } else {
                this.matchingDocuments_ = runQueryResponse;
            }
            this.bitField0_ |= 2;
        }

        public static MatchingDocuments parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MatchingDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setListenResponse(ListenResponse listenResponse) {
            listenResponse.getClass();
            this.listenResponse_ = listenResponse;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMatchingDocuments(RunQueryResponse runQueryResponse) {
            runQueryResponse.getClass();
            this.matchingDocuments_ = runQueryResponse;
            this.bitField0_ |= 2;
        }

        public static MatchingDocuments parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (MatchingDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static MatchingDocuments parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MatchingDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MatchingDocuments parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (MatchingDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static MatchingDocuments parseFrom(InputStream inputStream) throws IOException {
            return (MatchingDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MatchingDocuments parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (MatchingDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static MatchingDocuments parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (MatchingDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static MatchingDocuments parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (MatchingDocuments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class RemoveListen extends GeneratedMessageLite implements iIlL1 {
        private static final RemoveListen DEFAULT_INSTANCE;
        private static volatile Li1l PARSER = null;
        public static final int TARGET_ID_FIELD_NUMBER = 1;
        private int targetId_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
            public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(RemoveListen.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTargetId() {
            this.targetId_ = 0;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static RemoveListen parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RemoveListen) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RemoveListen parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RemoveListen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            LLii1I.IL1Iii iL1Iii = null;
            switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new RemoveListen();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"targetId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (RemoveListen.class) {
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
            RemoveListen removeListen = new RemoveListen();
            DEFAULT_INSTANCE = removeListen;
            GeneratedMessageLite.registerDefaultInstance(RemoveListen.class, removeListen);
        }

        public static RemoveListen getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(RemoveListen removeListen) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(removeListen);
        }

        public static RemoveListen parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (RemoveListen) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static RemoveListen parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (RemoveListen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTargetId(int i) {
            this.targetId_ = i;
        }

        public int getTargetId() {
            return this.targetId_;
        }

        private RemoveListen() {
        }

        public static RemoveListen parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RemoveListen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static RemoveListen parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (RemoveListen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static RemoveListen parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RemoveListen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RemoveListen parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (RemoveListen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static RemoveListen parseFrom(InputStream inputStream) throws IOException {
            return (RemoveListen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RemoveListen parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (RemoveListen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static RemoveListen parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (RemoveListen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static RemoveListen parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (RemoveListen) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class Rollback extends GeneratedMessageLite implements iIlL1 {
        private static final Rollback DEFAULT_INSTANCE;
        private static volatile Li1l PARSER = null;
        public static final int REQUEST_FIELD_NUMBER = 1;
        public static final int RESPONSE_FIELD_NUMBER = 2;
        private int bitField0_;
        private RollbackRequest request_;
        private Empty response_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
            public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(Rollback.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequest() {
            this.request_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResponse() {
            this.response_ = null;
            this.bitField0_ &= -3;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static Rollback parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Rollback) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Rollback parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Rollback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            LLii1I.IL1Iii iL1Iii = null;
            switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new Rollback();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (Rollback.class) {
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
            Rollback rollback = new Rollback();
            DEFAULT_INSTANCE = rollback;
            GeneratedMessageLite.registerDefaultInstance(Rollback.class, rollback);
        }

        public static Rollback getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(Rollback rollback) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(rollback);
        }

        public static Rollback parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (Rollback) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static Rollback parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Rollback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public RollbackRequest getRequest() {
            RollbackRequest rollbackRequest = this.request_;
            return rollbackRequest == null ? RollbackRequest.getDefaultInstance() : rollbackRequest;
        }

        public Empty getResponse() {
            Empty empty = this.response_;
            return empty == null ? Empty.getDefaultInstance() : empty;
        }

        public boolean hasRequest() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean hasResponse() {
            return (this.bitField0_ & 2) != 0;
        }

        private Rollback() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRequest(RollbackRequest rollbackRequest) {
            rollbackRequest.getClass();
            RollbackRequest rollbackRequest2 = this.request_;
            if (rollbackRequest2 != null && rollbackRequest2 != RollbackRequest.getDefaultInstance()) {
                this.request_ = (RollbackRequest) ((RollbackRequest.ILil) RollbackRequest.newBuilder(this.request_).mergeFrom((GeneratedMessageLite) rollbackRequest)).buildPartial();
            } else {
                this.request_ = rollbackRequest;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeResponse(Empty empty) {
            empty.getClass();
            Empty empty2 = this.response_;
            if (empty2 != null && empty2 != Empty.getDefaultInstance()) {
                this.response_ = (Empty) ((Empty.ILil) Empty.newBuilder(this.response_).mergeFrom((GeneratedMessageLite) empty)).buildPartial();
            } else {
                this.response_ = empty;
            }
            this.bitField0_ |= 2;
        }

        public static Rollback parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Rollback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequest(RollbackRequest rollbackRequest) {
            rollbackRequest.getClass();
            this.request_ = rollbackRequest;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponse(Empty empty) {
            empty.getClass();
            this.response_ = empty;
            this.bitField0_ |= 2;
        }

        public static Rollback parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Rollback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static Rollback parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Rollback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Rollback parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (Rollback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static Rollback parseFrom(InputStream inputStream) throws IOException {
            return (Rollback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Rollback parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (Rollback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static Rollback parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (Rollback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static Rollback parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (Rollback) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class RunQuery extends GeneratedMessageLite implements iIlL1 {
        private static final RunQuery DEFAULT_INSTANCE;
        private static volatile Li1l PARSER = null;
        public static final int REQUEST_FIELD_NUMBER = 1;
        public static final int RESPONSE_FIELD_NUMBER = 2;
        private int bitField0_;
        private RunQueryRequest request_;
        private l1Lll.InterfaceC2088il response_ = GeneratedMessageLite.emptyProtobufList();

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
            public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(RunQuery.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addResponse(RunQueryResponse runQueryResponse) {
            runQueryResponse.getClass();
            ensureResponseIsMutable();
            this.response_.add(runQueryResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequest() {
            this.request_ = null;
            this.bitField0_ &= -2;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static RunQuery parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RunQuery) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RunQuery parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RunQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            LLii1I.IL1Iii iL1Iii = null;
            switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new RunQuery();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"bitField0_", "request_", "response_", RunQueryResponse.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (RunQuery.class) {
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
            RunQuery runQuery = new RunQuery();
            DEFAULT_INSTANCE = runQuery;
            GeneratedMessageLite.registerDefaultInstance(RunQuery.class, runQuery);
        }

        private void ensureResponseIsMutable() {
            l1Lll.InterfaceC2088il interfaceC2088il = this.response_;
            if (interfaceC2088il.isModifiable()) {
                return;
            }
            this.response_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
        }

        public static RunQuery getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(RunQuery runQuery) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(runQuery);
        }

        public static RunQuery parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (RunQuery) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static RunQuery parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (RunQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public RunQueryRequest getRequest() {
            RunQueryRequest runQueryRequest = this.request_;
            return runQueryRequest == null ? RunQueryRequest.getDefaultInstance() : runQueryRequest;
        }

        public RunQueryResponse getResponse(int i) {
            return (RunQueryResponse) this.response_.get(i);
        }

        public int getResponseCount() {
            return this.response_.size();
        }

        public List<RunQueryResponse> getResponseList() {
            return this.response_;
        }

        public p071L.ILil getResponseOrBuilder(int i) {
            return (p071L.ILil) this.response_.get(i);
        }

        public List<? extends p071L.ILil> getResponseOrBuilderList() {
            return this.response_;
        }

        public boolean hasRequest() {
            return (this.bitField0_ & 1) != 0;
        }

        private RunQuery() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllResponse(Iterable<? extends RunQueryResponse> iterable) {
            ensureResponseIsMutable();
            com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.response_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResponse() {
            this.response_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRequest(RunQueryRequest runQueryRequest) {
            runQueryRequest.getClass();
            RunQueryRequest runQueryRequest2 = this.request_;
            if (runQueryRequest2 != null && runQueryRequest2 != RunQueryRequest.getDefaultInstance()) {
                this.request_ = (RunQueryRequest) ((RunQueryRequest.ILil) RunQueryRequest.newBuilder(this.request_).mergeFrom((GeneratedMessageLite) runQueryRequest)).buildPartial();
            } else {
                this.request_ = runQueryRequest;
            }
            this.bitField0_ |= 1;
        }

        public static RunQuery parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RunQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeResponse(int i) {
            ensureResponseIsMutable();
            this.response_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequest(RunQueryRequest runQueryRequest) {
            runQueryRequest.getClass();
            this.request_ = runQueryRequest;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponse(int i, RunQueryResponse runQueryResponse) {
            runQueryResponse.getClass();
            ensureResponseIsMutable();
            this.response_.set(i, runQueryResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addResponse(int i, RunQueryResponse runQueryResponse) {
            runQueryResponse.getClass();
            ensureResponseIsMutable();
            this.response_.add(i, runQueryResponse);
        }

        public static RunQuery parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (RunQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static RunQuery parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RunQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RunQuery parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (RunQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static RunQuery parseFrom(InputStream inputStream) throws IOException {
            return (RunQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RunQuery parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (RunQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static RunQuery parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (RunQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static RunQuery parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (RunQuery) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class UpdateDocument extends GeneratedMessageLite implements iIlL1 {
        private static final UpdateDocument DEFAULT_INSTANCE;
        private static volatile Li1l PARSER = null;
        public static final int REQUEST_FIELD_NUMBER = 1;
        public static final int RESPONSE_FIELD_NUMBER = 2;
        private int bitField0_;
        private UpdateDocumentRequest request_;
        private Document response_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
            public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
                this();
            }

            public IL1Iii() {
                super(UpdateDocument.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequest() {
            this.request_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResponse() {
            this.response_ = null;
            this.bitField0_ &= -3;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static UpdateDocument parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (UpdateDocument) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static UpdateDocument parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (UpdateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            LLii1I.IL1Iii iL1Iii = null;
            switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
                case 1:
                    return new UpdateDocument();
                case 2:
                    return new IL1Iii(iL1Iii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "request_", "response_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (UpdateDocument.class) {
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
            UpdateDocument updateDocument = new UpdateDocument();
            DEFAULT_INSTANCE = updateDocument;
            GeneratedMessageLite.registerDefaultInstance(UpdateDocument.class, updateDocument);
        }

        public static UpdateDocument getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(UpdateDocument updateDocument) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(updateDocument);
        }

        public static UpdateDocument parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (UpdateDocument) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static UpdateDocument parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (UpdateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public UpdateDocumentRequest getRequest() {
            UpdateDocumentRequest updateDocumentRequest = this.request_;
            return updateDocumentRequest == null ? UpdateDocumentRequest.getDefaultInstance() : updateDocumentRequest;
        }

        public Document getResponse() {
            Document document = this.response_;
            return document == null ? Document.getDefaultInstance() : document;
        }

        public boolean hasRequest() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean hasResponse() {
            return (this.bitField0_ & 2) != 0;
        }

        private UpdateDocument() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeRequest(UpdateDocumentRequest updateDocumentRequest) {
            updateDocumentRequest.getClass();
            UpdateDocumentRequest updateDocumentRequest2 = this.request_;
            if (updateDocumentRequest2 != null && updateDocumentRequest2 != UpdateDocumentRequest.getDefaultInstance()) {
                this.request_ = (UpdateDocumentRequest) ((UpdateDocumentRequest.ILil) UpdateDocumentRequest.newBuilder(this.request_).mergeFrom((GeneratedMessageLite) updateDocumentRequest)).buildPartial();
            } else {
                this.request_ = updateDocumentRequest;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeResponse(Document document) {
            document.getClass();
            Document document2 = this.response_;
            if (document2 != null && document2 != Document.getDefaultInstance()) {
                this.response_ = (Document) ((Document.ILil) Document.newBuilder(this.response_).mergeFrom((GeneratedMessageLite) document)).buildPartial();
            } else {
                this.response_ = document;
            }
            this.bitField0_ |= 2;
        }

        public static UpdateDocument parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (UpdateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequest(UpdateDocumentRequest updateDocumentRequest) {
            updateDocumentRequest.getClass();
            this.request_ = updateDocumentRequest;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResponse(Document document) {
            document.getClass();
            this.response_ = document;
            this.bitField0_ |= 2;
        }

        public static UpdateDocument parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (UpdateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static UpdateDocument parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (UpdateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static UpdateDocument parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (UpdateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static UpdateDocument parseFrom(InputStream inputStream) throws IOException {
            return (UpdateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static UpdateDocument parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (UpdateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static UpdateDocument parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (UpdateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static UpdateDocument parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (UpdateDocument) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMatchingDocuments(MatchingDocuments matchingDocuments) {
        matchingDocuments.getClass();
        ensureMatchingDocumentsIsMutable();
        this.matchingDocuments_.add(matchingDocuments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAction() {
        this.actionCase_ = 0;
        this.action_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDatabaseContentsBeforeAction() {
        this.databaseContentsBeforeAction_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStatus() {
        this.status_ = null;
        this.bitField0_ &= -2;
    }

    public static IL1Iii newBuilder() {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
    }

    public static DatastoreTestTrace$FirestoreV1Action parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DatastoreTestTrace$FirestoreV1Action) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DatastoreTestTrace$FirestoreV1Action parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DatastoreTestTrace$FirestoreV1Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Li1l i1i;
        LLii1I.IL1Iii iL1Iii = null;
        switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
            case 1:
                return new DatastoreTestTrace$FirestoreV1Action();
            case 2:
                return new IL1Iii(iL1Iii);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0010\u0001\u0001\u0001Ë\u0010\u0000\u0001\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b<\u0000\f<\u0000\r<\u0000Éဉ\u0000Êဉ\u0001Ë\u001b", new Object[]{"action_", "actionCase_", "bitField0_", GetDocument.class, ListDocuments.class, CreateDocument.class, UpdateDocument.class, DeleteDocument.class, BeginTransaction.class, Commit.class, Rollback.class, ListCollectionIds.class, BatchGetDocuments.class, RunQuery.class, Listen.class, RemoveListen.class, "status_", "databaseContentsBeforeAction_", "matchingDocuments_", MatchingDocuments.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Li1l li1l = PARSER;
                if (li1l != null) {
                    return li1l;
                }
                synchronized (DatastoreTestTrace$FirestoreV1Action.class) {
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
        DatastoreTestTrace$FirestoreV1Action datastoreTestTrace$FirestoreV1Action = new DatastoreTestTrace$FirestoreV1Action();
        DEFAULT_INSTANCE = datastoreTestTrace$FirestoreV1Action;
        GeneratedMessageLite.registerDefaultInstance(DatastoreTestTrace$FirestoreV1Action.class, datastoreTestTrace$FirestoreV1Action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBatchGetDocuments() {
        if (this.actionCase_ == 10) {
            this.actionCase_ = 0;
            this.action_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBeginTransaction() {
        if (this.actionCase_ == 6) {
            this.actionCase_ = 0;
            this.action_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCommit() {
        if (this.actionCase_ == 7) {
            this.actionCase_ = 0;
            this.action_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCreateDocument() {
        if (this.actionCase_ == 3) {
            this.actionCase_ = 0;
            this.action_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeleteDocument() {
        if (this.actionCase_ == 5) {
            this.actionCase_ = 0;
            this.action_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGetDocument() {
        if (this.actionCase_ == 1) {
            this.actionCase_ = 0;
            this.action_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearListCollectionIds() {
        if (this.actionCase_ == 9) {
            this.actionCase_ = 0;
            this.action_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearListDocuments() {
        if (this.actionCase_ == 2) {
            this.actionCase_ = 0;
            this.action_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearListen() {
        if (this.actionCase_ == 12) {
            this.actionCase_ = 0;
            this.action_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRemoveListen() {
        if (this.actionCase_ == 13) {
            this.actionCase_ = 0;
            this.action_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRollback() {
        if (this.actionCase_ == 8) {
            this.actionCase_ = 0;
            this.action_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRunQuery() {
        if (this.actionCase_ == 11) {
            this.actionCase_ = 0;
            this.action_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUpdateDocument() {
        if (this.actionCase_ == 4) {
            this.actionCase_ = 0;
            this.action_ = null;
        }
    }

    private void ensureMatchingDocumentsIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.matchingDocuments_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.matchingDocuments_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    public static DatastoreTestTrace$FirestoreV1Action getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IL1Iii newBuilder(DatastoreTestTrace$FirestoreV1Action datastoreTestTrace$FirestoreV1Action) {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder(datastoreTestTrace$FirestoreV1Action);
    }

    public static DatastoreTestTrace$FirestoreV1Action parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DatastoreTestTrace$FirestoreV1Action) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DatastoreTestTrace$FirestoreV1Action parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DatastoreTestTrace$FirestoreV1Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
    }

    public static Li1l parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public ActionCase getActionCase() {
        return ActionCase.forNumber(this.actionCase_);
    }

    public BatchGetDocuments getBatchGetDocuments() {
        return this.actionCase_ == 10 ? (BatchGetDocuments) this.action_ : BatchGetDocuments.getDefaultInstance();
    }

    public BeginTransaction getBeginTransaction() {
        return this.actionCase_ == 6 ? (BeginTransaction) this.action_ : BeginTransaction.getDefaultInstance();
    }

    public Commit getCommit() {
        return this.actionCase_ == 7 ? (Commit) this.action_ : Commit.getDefaultInstance();
    }

    public CreateDocument getCreateDocument() {
        return this.actionCase_ == 3 ? (CreateDocument) this.action_ : CreateDocument.getDefaultInstance();
    }

    public RunQuery getDatabaseContentsBeforeAction() {
        RunQuery runQuery = this.databaseContentsBeforeAction_;
        return runQuery == null ? RunQuery.getDefaultInstance() : runQuery;
    }

    public DeleteDocument getDeleteDocument() {
        return this.actionCase_ == 5 ? (DeleteDocument) this.action_ : DeleteDocument.getDefaultInstance();
    }

    public GetDocument getGetDocument() {
        return this.actionCase_ == 1 ? (GetDocument) this.action_ : GetDocument.getDefaultInstance();
    }

    public ListCollectionIds getListCollectionIds() {
        return this.actionCase_ == 9 ? (ListCollectionIds) this.action_ : ListCollectionIds.getDefaultInstance();
    }

    public ListDocuments getListDocuments() {
        return this.actionCase_ == 2 ? (ListDocuments) this.action_ : ListDocuments.getDefaultInstance();
    }

    public Listen getListen() {
        return this.actionCase_ == 12 ? (Listen) this.action_ : Listen.getDefaultInstance();
    }

    public MatchingDocuments getMatchingDocuments(int i) {
        return (MatchingDocuments) this.matchingDocuments_.get(i);
    }

    public int getMatchingDocumentsCount() {
        return this.matchingDocuments_.size();
    }

    public List<MatchingDocuments> getMatchingDocumentsList() {
        return this.matchingDocuments_;
    }

    public ILil getMatchingDocumentsOrBuilder(int i) {
        return (ILil) this.matchingDocuments_.get(i);
    }

    public List<? extends ILil> getMatchingDocumentsOrBuilderList() {
        return this.matchingDocuments_;
    }

    public RemoveListen getRemoveListen() {
        return this.actionCase_ == 13 ? (RemoveListen) this.action_ : RemoveListen.getDefaultInstance();
    }

    public Rollback getRollback() {
        return this.actionCase_ == 8 ? (Rollback) this.action_ : Rollback.getDefaultInstance();
    }

    public RunQuery getRunQuery() {
        return this.actionCase_ == 11 ? (RunQuery) this.action_ : RunQuery.getDefaultInstance();
    }

    public DatastoreTestTrace$StatusProto getStatus() {
        DatastoreTestTrace$StatusProto datastoreTestTrace$StatusProto = this.status_;
        return datastoreTestTrace$StatusProto == null ? DatastoreTestTrace$StatusProto.getDefaultInstance() : datastoreTestTrace$StatusProto;
    }

    public UpdateDocument getUpdateDocument() {
        return this.actionCase_ == 4 ? (UpdateDocument) this.action_ : UpdateDocument.getDefaultInstance();
    }

    public boolean hasBatchGetDocuments() {
        return this.actionCase_ == 10;
    }

    public boolean hasBeginTransaction() {
        return this.actionCase_ == 6;
    }

    public boolean hasCommit() {
        return this.actionCase_ == 7;
    }

    public boolean hasCreateDocument() {
        return this.actionCase_ == 3;
    }

    public boolean hasDatabaseContentsBeforeAction() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean hasDeleteDocument() {
        return this.actionCase_ == 5;
    }

    public boolean hasGetDocument() {
        return this.actionCase_ == 1;
    }

    public boolean hasListCollectionIds() {
        return this.actionCase_ == 9;
    }

    public boolean hasListDocuments() {
        return this.actionCase_ == 2;
    }

    public boolean hasListen() {
        return this.actionCase_ == 12;
    }

    public boolean hasRemoveListen() {
        return this.actionCase_ == 13;
    }

    public boolean hasRollback() {
        return this.actionCase_ == 8;
    }

    public boolean hasRunQuery() {
        return this.actionCase_ == 11;
    }

    public boolean hasStatus() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean hasUpdateDocument() {
        return this.actionCase_ == 4;
    }

    private DatastoreTestTrace$FirestoreV1Action() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMatchingDocuments(Iterable<? extends MatchingDocuments> iterable) {
        ensureMatchingDocumentsIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.matchingDocuments_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMatchingDocuments() {
        this.matchingDocuments_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeBatchGetDocuments(BatchGetDocuments batchGetDocuments) {
        batchGetDocuments.getClass();
        if (this.actionCase_ == 10 && this.action_ != BatchGetDocuments.getDefaultInstance()) {
            this.action_ = ((BatchGetDocuments.IL1Iii) BatchGetDocuments.newBuilder((BatchGetDocuments) this.action_).mergeFrom((GeneratedMessageLite) batchGetDocuments)).buildPartial();
        } else {
            this.action_ = batchGetDocuments;
        }
        this.actionCase_ = 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeBeginTransaction(BeginTransaction beginTransaction) {
        beginTransaction.getClass();
        if (this.actionCase_ == 6 && this.action_ != BeginTransaction.getDefaultInstance()) {
            this.action_ = ((BeginTransaction.IL1Iii) BeginTransaction.newBuilder((BeginTransaction) this.action_).mergeFrom((GeneratedMessageLite) beginTransaction)).buildPartial();
        } else {
            this.action_ = beginTransaction;
        }
        this.actionCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCommit(Commit commit) {
        commit.getClass();
        if (this.actionCase_ == 7 && this.action_ != Commit.getDefaultInstance()) {
            this.action_ = ((Commit.IL1Iii) Commit.newBuilder((Commit) this.action_).mergeFrom((GeneratedMessageLite) commit)).buildPartial();
        } else {
            this.action_ = commit;
        }
        this.actionCase_ = 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCreateDocument(CreateDocument createDocument) {
        createDocument.getClass();
        if (this.actionCase_ == 3 && this.action_ != CreateDocument.getDefaultInstance()) {
            this.action_ = ((CreateDocument.IL1Iii) CreateDocument.newBuilder((CreateDocument) this.action_).mergeFrom((GeneratedMessageLite) createDocument)).buildPartial();
        } else {
            this.action_ = createDocument;
        }
        this.actionCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDatabaseContentsBeforeAction(RunQuery runQuery) {
        runQuery.getClass();
        RunQuery runQuery2 = this.databaseContentsBeforeAction_;
        if (runQuery2 != null && runQuery2 != RunQuery.getDefaultInstance()) {
            this.databaseContentsBeforeAction_ = (RunQuery) ((RunQuery.IL1Iii) RunQuery.newBuilder(this.databaseContentsBeforeAction_).mergeFrom((GeneratedMessageLite) runQuery)).buildPartial();
        } else {
            this.databaseContentsBeforeAction_ = runQuery;
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDeleteDocument(DeleteDocument deleteDocument) {
        deleteDocument.getClass();
        if (this.actionCase_ == 5 && this.action_ != DeleteDocument.getDefaultInstance()) {
            this.action_ = ((DeleteDocument.IL1Iii) DeleteDocument.newBuilder((DeleteDocument) this.action_).mergeFrom((GeneratedMessageLite) deleteDocument)).buildPartial();
        } else {
            this.action_ = deleteDocument;
        }
        this.actionCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeGetDocument(GetDocument getDocument) {
        getDocument.getClass();
        if (this.actionCase_ == 1 && this.action_ != GetDocument.getDefaultInstance()) {
            this.action_ = ((GetDocument.IL1Iii) GetDocument.newBuilder((GetDocument) this.action_).mergeFrom((GeneratedMessageLite) getDocument)).buildPartial();
        } else {
            this.action_ = getDocument;
        }
        this.actionCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeListCollectionIds(ListCollectionIds listCollectionIds) {
        listCollectionIds.getClass();
        if (this.actionCase_ == 9 && this.action_ != ListCollectionIds.getDefaultInstance()) {
            this.action_ = ((ListCollectionIds.IL1Iii) ListCollectionIds.newBuilder((ListCollectionIds) this.action_).mergeFrom((GeneratedMessageLite) listCollectionIds)).buildPartial();
        } else {
            this.action_ = listCollectionIds;
        }
        this.actionCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeListDocuments(ListDocuments listDocuments) {
        listDocuments.getClass();
        if (this.actionCase_ == 2 && this.action_ != ListDocuments.getDefaultInstance()) {
            this.action_ = ((ListDocuments.IL1Iii) ListDocuments.newBuilder((ListDocuments) this.action_).mergeFrom((GeneratedMessageLite) listDocuments)).buildPartial();
        } else {
            this.action_ = listDocuments;
        }
        this.actionCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeListen(Listen listen) {
        listen.getClass();
        if (this.actionCase_ == 12 && this.action_ != Listen.getDefaultInstance()) {
            this.action_ = ((Listen.IL1Iii) Listen.newBuilder((Listen) this.action_).mergeFrom((GeneratedMessageLite) listen)).buildPartial();
        } else {
            this.action_ = listen;
        }
        this.actionCase_ = 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRemoveListen(RemoveListen removeListen) {
        removeListen.getClass();
        if (this.actionCase_ == 13 && this.action_ != RemoveListen.getDefaultInstance()) {
            this.action_ = ((RemoveListen.IL1Iii) RemoveListen.newBuilder((RemoveListen) this.action_).mergeFrom((GeneratedMessageLite) removeListen)).buildPartial();
        } else {
            this.action_ = removeListen;
        }
        this.actionCase_ = 13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRollback(Rollback rollback) {
        rollback.getClass();
        if (this.actionCase_ == 8 && this.action_ != Rollback.getDefaultInstance()) {
            this.action_ = ((Rollback.IL1Iii) Rollback.newBuilder((Rollback) this.action_).mergeFrom((GeneratedMessageLite) rollback)).buildPartial();
        } else {
            this.action_ = rollback;
        }
        this.actionCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRunQuery(RunQuery runQuery) {
        runQuery.getClass();
        if (this.actionCase_ == 11 && this.action_ != RunQuery.getDefaultInstance()) {
            this.action_ = ((RunQuery.IL1Iii) RunQuery.newBuilder((RunQuery) this.action_).mergeFrom((GeneratedMessageLite) runQuery)).buildPartial();
        } else {
            this.action_ = runQuery;
        }
        this.actionCase_ = 11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStatus(DatastoreTestTrace$StatusProto datastoreTestTrace$StatusProto) {
        datastoreTestTrace$StatusProto.getClass();
        DatastoreTestTrace$StatusProto datastoreTestTrace$StatusProto2 = this.status_;
        if (datastoreTestTrace$StatusProto2 != null && datastoreTestTrace$StatusProto2 != DatastoreTestTrace$StatusProto.getDefaultInstance()) {
            this.status_ = (DatastoreTestTrace$StatusProto) ((DatastoreTestTrace$StatusProto.IL1Iii) DatastoreTestTrace$StatusProto.newBuilder(this.status_).mergeFrom((GeneratedMessageLite) datastoreTestTrace$StatusProto)).buildPartial();
        } else {
            this.status_ = datastoreTestTrace$StatusProto;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeUpdateDocument(UpdateDocument updateDocument) {
        updateDocument.getClass();
        if (this.actionCase_ == 4 && this.action_ != UpdateDocument.getDefaultInstance()) {
            this.action_ = ((UpdateDocument.IL1Iii) UpdateDocument.newBuilder((UpdateDocument) this.action_).mergeFrom((GeneratedMessageLite) updateDocument)).buildPartial();
        } else {
            this.action_ = updateDocument;
        }
        this.actionCase_ = 4;
    }

    public static DatastoreTestTrace$FirestoreV1Action parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DatastoreTestTrace$FirestoreV1Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMatchingDocuments(int i) {
        ensureMatchingDocumentsIsMutable();
        this.matchingDocuments_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBatchGetDocuments(BatchGetDocuments batchGetDocuments) {
        batchGetDocuments.getClass();
        this.action_ = batchGetDocuments;
        this.actionCase_ = 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBeginTransaction(BeginTransaction beginTransaction) {
        beginTransaction.getClass();
        this.action_ = beginTransaction;
        this.actionCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCommit(Commit commit) {
        commit.getClass();
        this.action_ = commit;
        this.actionCase_ = 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCreateDocument(CreateDocument createDocument) {
        createDocument.getClass();
        this.action_ = createDocument;
        this.actionCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDatabaseContentsBeforeAction(RunQuery runQuery) {
        runQuery.getClass();
        this.databaseContentsBeforeAction_ = runQuery;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeleteDocument(DeleteDocument deleteDocument) {
        deleteDocument.getClass();
        this.action_ = deleteDocument;
        this.actionCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGetDocument(GetDocument getDocument) {
        getDocument.getClass();
        this.action_ = getDocument;
        this.actionCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListCollectionIds(ListCollectionIds listCollectionIds) {
        listCollectionIds.getClass();
        this.action_ = listCollectionIds;
        this.actionCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListDocuments(ListDocuments listDocuments) {
        listDocuments.getClass();
        this.action_ = listDocuments;
        this.actionCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListen(Listen listen) {
        listen.getClass();
        this.action_ = listen;
        this.actionCase_ = 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMatchingDocuments(int i, MatchingDocuments matchingDocuments) {
        matchingDocuments.getClass();
        ensureMatchingDocumentsIsMutable();
        this.matchingDocuments_.set(i, matchingDocuments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRemoveListen(RemoveListen removeListen) {
        removeListen.getClass();
        this.action_ = removeListen;
        this.actionCase_ = 13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRollback(Rollback rollback) {
        rollback.getClass();
        this.action_ = rollback;
        this.actionCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRunQuery(RunQuery runQuery) {
        runQuery.getClass();
        this.action_ = runQuery;
        this.actionCase_ = 11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatus(DatastoreTestTrace$StatusProto datastoreTestTrace$StatusProto) {
        datastoreTestTrace$StatusProto.getClass();
        this.status_ = datastoreTestTrace$StatusProto;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpdateDocument(UpdateDocument updateDocument) {
        updateDocument.getClass();
        this.action_ = updateDocument;
        this.actionCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMatchingDocuments(int i, MatchingDocuments matchingDocuments) {
        matchingDocuments.getClass();
        ensureMatchingDocumentsIsMutable();
        this.matchingDocuments_.add(i, matchingDocuments);
    }

    public static DatastoreTestTrace$FirestoreV1Action parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DatastoreTestTrace$FirestoreV1Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
    }

    public static DatastoreTestTrace$FirestoreV1Action parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DatastoreTestTrace$FirestoreV1Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DatastoreTestTrace$FirestoreV1Action parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DatastoreTestTrace$FirestoreV1Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
    }

    public static DatastoreTestTrace$FirestoreV1Action parseFrom(InputStream inputStream) throws IOException {
        return (DatastoreTestTrace$FirestoreV1Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DatastoreTestTrace$FirestoreV1Action parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DatastoreTestTrace$FirestoreV1Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DatastoreTestTrace$FirestoreV1Action parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
        return (DatastoreTestTrace$FirestoreV1Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
    }

    public static DatastoreTestTrace$FirestoreV1Action parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
        return (DatastoreTestTrace$FirestoreV1Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
    }
}
