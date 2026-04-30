package com.novelah.page.myComment.fragment.paragraph;

import com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentRepository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentRepository$Companion", f = "MyParagraphCommentRepository.kt", i = {}, l = {16}, m = "updateNovelParagraphCommentZanState", n = {}, s = {})
public final class MyParagraphCommentRepository$Companion$updateNovelParagraphCommentZanState$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MyParagraphCommentRepository.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyParagraphCommentRepository$Companion$updateNovelParagraphCommentZanState$1(MyParagraphCommentRepository.Companion companion, Continuation<? super MyParagraphCommentRepository$Companion$updateNovelParagraphCommentZanState$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updateNovelParagraphCommentZanState(null, this);
    }
}
