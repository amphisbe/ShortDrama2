package com.novelah.page.myComment.fragment.book;

import com.novelah.page.myComment.fragment.book.MyBookCommentRepository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion", f = "MyBookCommentRepository.kt", i = {}, l = {21}, m = "deleteNovelParagraphComment", n = {}, s = {})
public final class MyBookCommentRepository$Companion$deleteNovelParagraphComment$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MyBookCommentRepository.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyBookCommentRepository$Companion$deleteNovelParagraphComment$1(MyBookCommentRepository.Companion companion, Continuation<? super MyBookCommentRepository$Companion$deleteNovelParagraphComment$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteNovelParagraphComment(null, this);
    }
}
